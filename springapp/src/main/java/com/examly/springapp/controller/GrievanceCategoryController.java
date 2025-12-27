package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {
//////////
    @Autowired
    private GrievanceCategoryService grievanceCategoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addGrievanceCategory(@RequestBody GrievanceCategory grievanceCategory) {
        GrievanceCategory savedCategory = grievanceCategoryService.saveGrievanceCategory(grievanceCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        List<GrievanceCategory> categories = grievanceCategoryService.findAllGrievanceCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getGrievanceCategoryById(@PathVariable Long id) {
        Optional<GrievanceCategory> category = grievanceCategoryService.findGrievanceCategoryById(id);
        return category.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategory(@PathVariable Long id, @RequestBody GrievanceCategory categoryDetails) {
        GrievanceCategory updatedCategory = grievanceCategoryService.updateGrievanceCategory(id, categoryDetails);
        if (updatedCategory != null) {
            return ResponseEntity.ok(updatedCategory);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategories(@PathVariable String keyword) {
        List<GrievanceCategory> categories = grievanceCategoryService.searchGrievanceCategories(keyword);
        return ResponseEntity.ok(categories);
    }
}