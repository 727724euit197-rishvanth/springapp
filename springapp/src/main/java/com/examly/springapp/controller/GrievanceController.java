package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {
    
    @Autowired
    private GrievanceService grievanceService;
    
    @PostMapping
    public ResponseEntity<Grievance> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        Grievance savedGrievance = grievanceService.saveGrievance(grievance);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedGrievance);
    }
    
    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> grievances = grievanceService.findAllGrievances();
        if (grievances.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(grievances);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        Optional<Grievance> grievance = grievanceService.findGrievanceById(id);
        if (grievance.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Grievance not found");
        }
        return ResponseEntity.ok("Grievance found");
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id, @RequestBody Grievance grievanceDetails) {
        Grievance updatedGrievance = grievanceService.updateGrievance(id, grievanceDetails);
        if (updatedGrievance != null) {
            return ResponseEntity.ok(updatedGrievance);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGrievance(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.ok().build();
    }
}