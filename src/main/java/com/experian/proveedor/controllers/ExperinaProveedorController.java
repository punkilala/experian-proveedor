package com.experian.proveedor.controllers;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.experian.proveedor.dto.ExperianProvResponse;
import com.experian.proveedor.dto.ExperianSolicitudProvRequest;

@RestController
@RequestMapping("/experian")
public class ExperinaProveedorController {

	@PostMapping("/physical-person-query")
	public ResponseEntity<ExperianProvResponse> SolicitudPF(@RequestBody ExperianSolicitudProvRequest request){
		ExperianProvResponse response = new ExperianProvResponse();
		response.setQueryId(UUID.randomUUID().toString());
		response.setRequestReference(request.getRequestReference());
		response.setStatus("Created");
		response.setSubstatus("created");
		response.setConsentUrl("http://consentUrl");
		response.setConsentUrlBoxed("http://consentUrlBoxed");
		
		return ResponseEntity.ok(response);
		
	}
	
	@PostMapping("/legal-person-query")
	public ResponseEntity<ExperianProvResponse> SolicitudPJ(@RequestBody ExperianSolicitudProvRequest request){
		ExperianProvResponse response = new ExperianProvResponse();
		response.setQueryId(UUID.randomUUID().toString());
		response.setRequestReference(request.getRequestReference());
		response.setStatus("Created");
		response.setSubstatus("created");
		response.setConsentUrl("http://consentUrl");
		response.setConsentUrlBoxed("http://consentUrlBoxed");
		
		return ResponseEntity.ok(response);
		
	}
}
