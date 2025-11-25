package com.thinkConstructive.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Keep the class name same as your controller import: `cloudVendor`
 * (Ideally class names are UpperCamelCase, but keeping this to match your imports.)
 */
public class cloudVendor {

    private String vendorId;

    @NotBlank(message = "vendorName is required")
    @Size(max = 100, message = "vendorName max length is 100")
    private String vendorName;

    @NotBlank(message = "location is required")
    private String location;

    @Pattern(regexp = "^[0-9Xx]{8,15}$", message = "contact must be digits or X placeholders (8-15 chars)")
    private String contactNumber;

    public cloudVendor() {}

    public cloudVendor(String vendorId, String vendorName, String location, String contactNumber) {
        this.vendorId = vendorId;
        this.vendorName = vendorName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    // getters & setters
    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }
    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}
