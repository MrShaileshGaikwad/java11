package com.thinkConstructive.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thinkConstructive.Model.cloudVendor;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorApiService {

	@GetMapping("{vendorId}")
	public cloudVendor getCloudVendorDetails(String vendorId) {
		return new cloudVendor("c1","shailesh","address1 ","987392011");
		
	}
	
}
