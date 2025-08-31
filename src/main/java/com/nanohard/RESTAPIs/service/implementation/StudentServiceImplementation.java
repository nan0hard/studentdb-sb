package com.nanohard.RESTAPIs.service.implementation;

import com.nanohard.RESTAPIs.dto.AddNewStudentRequestDTO;
import com.nanohard.RESTAPIs.dto.StudentDTO;
import com.nanohard.RESTAPIs.entity.StudentEntity;
import com.nanohard.RESTAPIs.repository.StudentRepository;
import com.nanohard.RESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImplementation implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudents() {
        List<StudentEntity> students = studentRepository.findAll();

//        return students
//                .stream()
//                .map(student -> new StudentDTO(
//                        student.getId(), student.getName(), student.getEmail(), student.getStandard(), student.getSection()
//                        )
//                ).toList();

//        or

        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDTO.class)).toList();
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        StudentEntity student = studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID: " + id + " does not exist"));

//        return new StudentDTO(student.getId(), student.getName(), student.getEmail(), student.getStandard(), student.getSection());
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO addNewStudent(AddNewStudentRequestDTO addNewStudentRequestDTO) {
        StudentEntity newStudent = modelMapper.map(addNewStudentRequestDTO, StudentEntity.class);
        StudentEntity student = studentRepository.save(newStudent);

        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public String deleteStudentById(Long id) {
        StudentEntity student = studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID: " + id + " does not exist."));

        studentRepository.deleteById(id);
        return "Student Name: " + student.getName() + " and ID: " + id + " has been successfully deleted.";
    }

    @Override
    public StudentDTO updateStudent(Long id, AddNewStudentRequestDTO addNewStudentRequestDTO) {
        StudentEntity student = studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID: " + id + " does not exist."));

        modelMapper.map(addNewStudentRequestDTO, student);
        student = studentRepository.save(student);

        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO partialUpdateStudent(Long id, Map<String, Object> updates) {
        StudentEntity student = studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID: " + id + " does not exist."));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                case "standard":
                    student.setStandard(Integer.parseInt((String) value));
                    break;
                case "section":
                    student.setSection(((String) value).charAt(0));
                    break;

                default:
                    throw new IllegalArgumentException("Field not available");
            }
        });

        StudentEntity modifiedStudent = studentRepository.save(student);
        return modelMapper.map(modifiedStudent, StudentDTO.class);
    }


}
