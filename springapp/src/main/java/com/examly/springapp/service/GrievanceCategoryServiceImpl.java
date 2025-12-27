package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;

    @Override
    public GrievanceCategory saveGrievanceCategory(GrievanceCategory grievanceCategory) {
        return grievanceCategoryRepository.save(grievanceCategory);
    }

    @Override
    public List<GrievanceCategory> findAllGrievanceCategories() {
        return grievanceCategoryRepository.findAll();
    }

    @Override
    public Optional<GrievanceCategory> findGrievanceCategoryById(Long id) {
        return grievanceCategoryRepository.findById(id);
    }

    @Override
    public GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory categoryDetails) {
        Optional<GrievanceCategory> optionalCategory = grievanceCategoryRepository.findById(id);
        if (optionalCategory.isPresent()) {
            GrievanceCategory category = optionalCategory.get();
            category.setCategoryName(categoryDetails.getCategoryName());
            category.setDescription(categoryDetails.getDescription());
            return grievanceCategoryRepository.save(category);
        }
        return null;
    }

    @Override
    public void deleteGrievanceCategory(Long id) {
        grievanceCategoryRepository.deleteById(id);
    }

    @Override
    public List<GrievanceCategory> searchGrievanceCategories(String keyword) {
        return grievanceCategoryRepository.findAll().stream()
                .filter(category -> category.getCategoryName().toLowerCase().contains(keyword.toLowerCase()) ||
                                  category.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
