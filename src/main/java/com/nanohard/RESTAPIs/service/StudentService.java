package com.nanohard.RESTAPIs.service;

import com.nanohard.RESTAPIs.dto.AddNewStudentRequestDTO;
import com.nanohard.RESTAPIs.dto.StudentDTO;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(Long id);
    StudentDTO addNewStudent(AddNewStudentRequestDTO addNewStudentRequestDTO);
    String deleteStudentById(Long id);
    StudentDTO updateStudent(Long id, AddNewStudentRequestDTO addNewStudentRequestDTO);
    StudentDTO partialUpdateStudent(Long id, Map<String, Object> updates);
}
