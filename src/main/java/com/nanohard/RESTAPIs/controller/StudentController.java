package com.nanohard.RESTAPIs.controller;

import com.nanohard.RESTAPIs.dto.AddNewStudentRequestDTO;
import com.nanohard.RESTAPIs.dto.StudentDTO;
import com.nanohard.RESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<List<StudentDTO>>getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public StudentDTO getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping("/add")
    public ResponseEntity<StudentDTO> addNewStudent(@RequestBody @Valid AddNewStudentRequestDTO addNewStudentRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addNewStudent(addNewStudentRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.deleteStudentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @RequestBody AddNewStudentRequestDTO addNewStudentRequestDTO) {
        return ResponseEntity.ok(studentService.updateStudent(id, addNewStudentRequestDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> partialUpdateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.partialUpdateStudent(id, updates));
    }

}
