package cl.duoc.assignments_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.assignments_service.model.Assignment;
import cl.duoc.assignments_service.repository.AssignmentRepository;

@Service
public class AssignmentService {
      private final AssignmentRepository assignmentRepository;

    public AssignmentService(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    public List<Assignment> findAll() {
        return assignmentRepository.findAll();
    }

    public Assignment save(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    public Assignment findById(Long id) {
    return assignmentRepository.findById(id).orElse(null);
    }
}
