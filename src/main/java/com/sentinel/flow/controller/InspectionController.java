package com.sentinel.flow.controller;

import com.sentinel.flow.model.InspectionArtifact;
import com.sentinel.flow.service.QualityGateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inspections")
public class InspectionController {

    @Autowired
    private QualityGateService qualityGateService;

    @PostMapping("/trigger")
    public ResponseEntity<InspectionArtifact> triggerTestInspection(@RequestParam String service) {
        InspectionArtifact result = qualityGateService.conductInspection(service);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        // This simulates 'Production Support' monitoring
        return ResponseEntity.ok("SYSTEM_HEALTHY_PROD_READY");
    }
}