package com.thinkConstructive.service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.thinkConstructive.model.cloudVendor;

/**
 * Simple in-memory service to back your controller.
 * Methods: save, findById, findAll, deleteById, exists, patch
 */
@Service
public class CloudVendorService {

    // thread-safe store for demo purposes
    private final Map<String, cloudVendor> store = new ConcurrentHashMap<>();

    public CloudVendorService() {
        // optional: seed a sample vendor
        cloudVendor sample = new cloudVendor("c1", "TATA", "Pune", "98XXXXXXXX");

        cloudVendor sample1 = new cloudVendor("c2", "TATAMotors", "Pune", "98XXXXXXXX");
        store.put(sample.getVendorId(), sample);
    }

    // create or update
    public cloudVendor save(cloudVendor vendor) {
        if (vendor == null) throw new IllegalArgumentException("vendor cannot be null");
        if (vendor.getVendorId() == null || vendor.getVendorId().isBlank()) {
            // generate new id
            vendor.setVendorId(UUID.randomUUID().toString());
        }
        store.put(vendor.getVendorId(), vendor);
        return vendor;
    }

    // find by id
    public Optional<cloudVendor> findById(String id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(store.get(id));
    }

    // list all
    public List<cloudVendor> findAll() {
        return new ArrayList<>(store.values());
    }

    // delete
    public void deleteById(String id) {
        if (id != null) store.remove(id);
    }

    // exists check
    public boolean exists(String id) {
        if (id == null) return false;
        return store.containsKey(id);
    }

    // patch (partial update) - apply only fields present in the map
    public cloudVendor patch(String id, Map<String, Object> changes) {
        cloudVendor existing = store.get(id);
        if (existing == null) return null;

        if (changes.containsKey("vendorName")) {
            Object v = changes.get("vendorName");
            if (v != null) existing.setVendorName(v.toString());
        }
        if (changes.containsKey("location")) {
            Object v = changes.get("location");
            if (v != null) existing.setLocation(v.toString());
        }
        if (changes.containsKey("contactNumber")) {
            Object v = changes.get("contactNumber");
            if (v != null) existing.setContactNumber(v.toString());
        }
        // put back (not needed for same object but kept for clarity)
        store.put(id, existing);
        return existing;
    }
}
