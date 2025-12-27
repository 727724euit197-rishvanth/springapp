package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import java.util.List;
import java.util.Optional;

public interface GrievanceService {
    Grievance saveGrievance(Grievance grievance);
    List<Grievance> findAllGrievances();
    Optional<Grievance> findGrievanceById(Long id);
    Grievance updateGrievance(Long id, Grievance grievanceDetails);
    void deleteGrievance(Long id);
}
