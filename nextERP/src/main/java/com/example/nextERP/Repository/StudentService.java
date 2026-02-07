package com.example.nextERP.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // CREATE / UPDATE
    public StudentEntityDTO saveStudent(StudentEntityDTO student) {
        return studentRepository.save(student);
    }
    public List<StudentEntityDTO> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<StudentEntityDTO> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
}
