package com.example.tracker.controller;

import com.example.tracker.entity.Assignment;
import com.example.tracker.repository.AssignmentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {
    private final AssignmentRepository repository;

    public AssignmentController(AssignmentRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Assignment create(@Valid @RequestBody Assignment assignment) {
        assignment.setId(null);
        assignment.setStatus("PENDING");
        return repository.save(assignment);
    }

    @GetMapping
    public List<Assignment> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Assignment getById(@PathVariable Long id) {
        return findAssignment(id);
    }

    @PutMapping("/{id}")
    public Assignment update(@PathVariable Long id,
                             @Valid @RequestBody Assignment details) {
        Assignment assignment = findAssignment(id);
        assignment.setTitle(details.getTitle());
        assignment.setSubject(details.getSubject());
        assignment.setDueDate(details.getDueDate());
        return repository.save(assignment);
    }

    // Selected user story US04: mark an assignment as completed.
    @PutMapping("/{id}/complete")
    public Assignment complete(@PathVariable Long id) {
        Assignment assignment = findAssignment(id);
        assignment.setStatus("COMPLETED");
        return repository.save(assignment);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        Assignment assignment = findAssignment(id);
        repository.delete(assignment);
    }

    private Assignment findAssignment(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Assignment not found: " + id));
    }
}
