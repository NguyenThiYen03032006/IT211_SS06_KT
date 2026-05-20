package com.it211_ss06_kt.service;

import com.it211_ss06_kt.model.entity.Student;
import com.it211_ss06_kt.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long stuId) {
        return studentRepository.findById(stuId).orElseThrow(()-> new NoSuchElementException("Không tồn tại sinh viên "+stuId));
    }

    @Override
    public Student insertStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long stuId, Student student) {
        studentRepository.findById(stuId).orElseThrow(()-> new NoSuchElementException("Không tồn tại sinh viên "+stuId));
        student.setId(stuId);
        return studentRepository.save(student);
    }

    @Override
    public boolean deleteStudent(Long stuId) {
        studentRepository.findById(stuId).orElseThrow(()-> new NoSuchElementException("Không tồn tại sinh viên "+stuId));
        studentRepository.deleteById(stuId);
        return true;
    }

    @Override
    public List<Student> getStudentsByName(String fullName) {
        return studentRepository.getStudentsByFullNameContaining(fullName);
    }
    @Override
    public Student updatePartialProduct(Long proId, Student student) {
        Student studenUpdate = studentRepository.findById(proId).orElseThrow(() -> new NoSuchElementException("Không thấy sinh viên có mã: " + student));
        if(student.getFullName()!=null&&student.getFullName().isEmpty()){
            studenUpdate.setFullName(student.getFullName());
        }
        if(student.getEmail()!=null&&student.getEmail().isEmpty()){
            studenUpdate.setEmail(student.getEmail());
        }
        if(student.getGpa()!=null){
            studenUpdate.setGpa(student.getGpa());
        }

        return studentRepository.save(studenUpdate);
    }
}