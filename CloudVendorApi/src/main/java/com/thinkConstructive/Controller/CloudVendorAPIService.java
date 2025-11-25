package com.thinkConstructive.Controller;

import java.net.URI;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.thinkConstructive.model.cloudVendor;
import com.thinkConstructive.service.CloudVendorService;

/**
 * Controller exposes RESTful endpoints for CloudVendor resource.
 *
 * Key improvements over original:
 * - Proper path variable binding: @PathVariable
 * - Validation: @Valid + jakarta.validation annotations in model
 * - ResponseEntity for status + headers
 * - Separate service layer
 * - Support for GET all, GET by id, POST(create), PUT(replace), PATCH(partial), DELETE
 * - Example of idempotency header usage (commented)
 */
@RestController
@RequestMapping("/cloudvendor")
@Validated
public class CloudVendorAPIService {

    private final CloudVendorService service;

    public CloudVendorAPIService(CloudVendorService service) {
        this.service = service;
        // Seed sample data (optional)
        cloudVendor sample = new cloudVendor("c1", "TATA", "Pune", "98XXXXXXXX");

        cloudVendor sample1 = new cloudVendor("c2", "TATAMotors", "Pune", "98XXXXXXXX");
        service.save(sample1);
    }

    // GET /cloudvendor  -> list vendors (paginations can be added)
    @GetMapping
    public ResponseEntity<List<cloudVendor>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET /cloudvendor/{vendorId}
    // Use @PathVariable to extract value from path. Parameter name must match or specify name.
    @GetMapping("/{vendorId}")
    public ResponseEntity<cloudVendor> getCloudvendorDetails(@PathVariable("vendorId") String vendorID) {
        return service.findById(vendorID)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // POST /cloudvendor
    // Create a new vendor. Use @Valid to trigger validation on incoming body.
    // Return 201 Created and Location header per REST best practices.
    @PostMapping
    public ResponseEntity<cloudVendor> createVendor(
            @Valid @RequestBody cloudVendor vendor,
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey
            ) {

        // Example: if Idempotency-Key is present, we would check a storage to avoid duplicate creation.
        // For simplicity, we skip persistent idempotency storage here.
        cloudVendor created = service.save(vendor);
        URI location = URI.create("/cloudvendor/" + created.getVendorId());
        return ResponseEntity.created(location).body(created);
    }

    // PUT /cloudvendor/{vendorId}
    // Full replacement. Client should send entire resource. Idempotent.
    @PutMapping("/{vendorId}")
    public ResponseEntity<cloudVendor> replaceVendor(
            @PathVariable String vendorId,
            @Valid @RequestBody cloudVendor vendor) {

        if (!service.exists(vendorId)) {
            // Return 404 or create new based on your policy. Here we create new and return 201.
            vendor.setVendorId(vendorId);
            cloudVendor created = service.save(vendor);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        }
        // Ensure id consistency (server trusts path variable)
        vendor.setVendorId(vendorId);
        cloudVendor updated = service.save(vendor);
        return ResponseEntity.ok(updated);
    }

    // PATCH /cloudvendor/{vendorId}
    // Partial update — only provided fields will be updated
    @PatchMapping("/{vendorId}")
    public ResponseEntity<cloudVendor> patchVendor(
            @PathVariable String vendorId,
            @RequestBody Map<String, Object> changes) {

        if (!service.exists(vendorId)) {
            return ResponseEntity.notFound().build();
        }
        // Validate or sanitize 'changes' as needed before applying
        cloudVendor patched = service.patch(vendorId, changes);
        return ResponseEntity.ok(patched);
    }

    // DELETE /cloudvendor/{vendorId}
    @DeleteMapping("/{vendorId}")
    public ResponseEntity<Void> deleteVendor(@PathVariable String vendorId) {
        if (!service.exists(vendorId)) {
            return ResponseEntity.notFound().build();
        }
        service.deleteById(vendorId);
        // 204 No Content is common for successful delete
        return ResponseEntity.noContent().build();
    }

    // Example additional endpoint: HEAD to check existence (idempotent, no body)
    @RequestMapping(value = "/{vendorId}", method = RequestMethod.HEAD)
    public ResponseEntity<Void> headVendor(@PathVariable String vendorId) {
        if (!service.exists(vendorId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }
//    
//    Explanations & why we added things (quick summary)
//
//    @PathVariable vs method param — original method signature used raw String vendorID no annotation: Spring cannot bind it. Use @PathVariable for values coming from the URL path.
//
//    @RequestBody + @Valid — binds JSON body to Java object and triggers validation annotations. Prevents invalid data reaching business layer.
//
//    ResponseEntity — gives control over HTTP status codes and headers (e.g., 201 Created with Location header).
//
//    Service layer — separates HTTP concerns from business logic; easier to test and maintain.
//
//    PATCH implementation — partial update; we accept a Map and apply only provided fields. Validate/sanitize fields before applying in production.
//
//    Idempotency header — shown in createVendor signature; useful for POST operations that must be safe against retries (payments, order creation). Production systems persist idempotency keys.
//
//    Validation & GlobalExceptionHandler — centralizes error responses and returns structured messages (useful for clients).
//
//    HEAD endpoint — quickly check existence without transferring full body.
//
//    In-memory store — quick to run and test; replace with JPA repository when adding DB.
}
