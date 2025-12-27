package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance saveGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> findAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Optional<Grievance> findGrievanceById(Long id) {
        return grievanceRepository.findById(id);
    }

    @Override
    public Grievance updateGrievance(Long id, Grievance grievanceDetails) {
        Optional<Grievance> optionalGrievance = grievanceRepository.findById(id);
        if (optionalGrievance.isPresent()) {
            Grievance grievance = optionalGrievance.get();
            grievance.setTitle(grievanceDetails.getTitle());
            grievance.setDescription(grievanceDetails.getDescription());
            grievance.setPriority(grievanceDetails.getPriority());
            return grievanceRepository.save(grievance);
        }
        return null;
    }

    @Override
    public void deleteGrievance(Long id) {
        grievanceRepository.deleteById(id);
    }
}
