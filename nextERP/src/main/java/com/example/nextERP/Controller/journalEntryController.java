package com.example.nextERP.Controller;

import com.example.nextERP.Repository.StudentEntityDTO;
import com.example.nextERP.Repository.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/employees")  // also Base URL for all endpoints
//public class journalEntryController {
//
//    @Autowired
//    private EmployeeRepository repository;
//
//    @GetMapping
//    public List<Employee> getAll() {
//        return repository.findAll();
//    }
//    @ExceptionHandler(NullPointerException.class)
//    public ResponseEntity<String> handleNullPointer(NullPointerException ex) {
//        return ResponseEntity.status(500).body("Null Pointer Exception occurred!");
//    }
//
//    @PostMapping
//    public Employee create(@RequestBody Employee emp) {
//        return repository.save(emp);
//    }
//}

//other example
//
import java.util.*;

@RestController
@RequestMapping("/api/students")   // Base URL for all endpoints
public class journalEntryController {

    @Autowired
    private StudentService studentService;
    private Map<Integer, String> students = new HashMap<>();


    // CREATE
    @PostMapping("/add")
    public StudentEntityDTO addStudent(@RequestBody StudentEntityDTO student) {
        System.out.println("Employee saved successfully");
        return studentService.saveStudent(student);
    }

    @GetMapping("/list")
    public List<StudentEntityDTO> getAllStudent(){
        return studentService.getAllStudents();
    }

    // GET STUDENT BY ID
    @GetMapping("/id")
    public StudentEntityDTO getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

//    // POST → Add a new student
//    @PostMapping
//    public String addStudent(@RequestParam int id, @RequestParam String name) {
//        students.put(id, name);
//        return "Student added successfully!";
//    }
//
    // GET → Fetch all students
//    @GetMapping
//    public Map<Integer, String> getAllStudents() {
//        return students;
//    }
////
//    // GET → Fetch student by ID
//    @GetMapping("/{id}")
//    public String getStudentById(@PathVariable int id) {
//        return students.get(id);
//    }


//    // PUT → Update student
//    @PutMapping("/{id}")
//    public String updateStudent(@PathVariable int id, @RequestParam String name) {
//        students.put(id, name);
//        return "Student updated successfully!";
//    }
//
//    // DELETE → Delete student
//    @DeleteMapping("/{id}")
//    public String deleteStudent(@PathVariable int id) {
//        students.remove(id);
//        return "Student deleted successfully!";
//    }
}
