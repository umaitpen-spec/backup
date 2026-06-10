package com.schoolerp.service;

import java.util.List;

import com.schoolerp.dto.StudentRequest;
import com.schoolerp.dto.StudentResponse;
import com.schoolerp.exception.DuplicateResourceException;
import com.schoolerp.exception.ResourceNotFoundException;
import com.schoolerp.model.Student;
import com.schoolerp.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return toResponse(getStudent(id));
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByAdmissionNumber(request.admissionNumber())) {
            throw new DuplicateResourceException("Admission number already exists");
        }

        Student student = Student.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .grade(request.grade())
                .admissionNumber(request.admissionNumber())
                .guardianPhone(request.guardianPhone())
                .build();

        return toResponse(studentRepository.save(student));
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = getStudent(id);
        studentRepository.findByAdmissionNumber(request.admissionNumber())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("Admission number already exists");
                });

        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setGrade(request.grade());
        student.setAdmissionNumber(request.admissionNumber());
        student.setGuardianPhone(request.guardianPhone());

        return toResponse(student);
    }

    @Transactional
    public void delete(Long id) {
        Student student = getStudent(id);
        studentRepository.delete(student);
    }

    private Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getGrade(),
                student.getAdmissionNumber(),
                student.getGuardianPhone()
        );
    }
}
