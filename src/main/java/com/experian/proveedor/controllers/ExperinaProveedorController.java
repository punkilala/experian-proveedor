package com.experian.proveedor.controllers;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
	
	 @GetMapping(value = "/descargaPdf", produces = MediaType.APPLICATION_PDF_VALUE)
	    public ResponseEntity<Resource> pdf() throws IOException {
	        // Para POC: siempre devolvemos el mismo PDF
	        Resource resource = new ClassPathResource("mockdocs/test.pdf");
	        InputStreamResource inputStream =   new InputStreamResource(resource.getInputStream());

	        return ResponseEntity.ok()
	                .contentType(MediaType.APPLICATION_PDF)
	                .contentLength(resource.contentLength())
	                .body(inputStream);
	    }

	    @GetMapping(value = "/descargaJson", produces = MediaType.APPLICATION_JSON_VALUE)
	    public ResponseEntity<Map<String, Object>> json() {
	        Map<String, Object> body = new LinkedHashMap<>();
	        body.put("queryId", UUID.randomUUID().toString());
	        body.put("documentCode", "documento cualquiera");
	        body.put("timestamp", OffsetDateTime.now().toString());
	        body.put("origen", "MOCK_LOCAL");
	        body.put("importe", 1234.56);
	        return ResponseEntity.ok(body);
	    }
}
