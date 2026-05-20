package com.it211_ss06_kt.controller;

import com.it211_ss06_kt.model.dto.ApiDataResponse;
import com.it211_ss06_kt.model.entity.Student;
import com.it211_ss06_kt.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Student>>> getStudents() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sinh viên thành công",
                studentService.getStudents(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Student>> insertStudent(@RequestBody Student student) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới sinh viên công",
                studentService.insertStudent(student),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Student>> updateStudent(@RequestBody Student student, @PathVariable Long stuId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sinh viên " + stuId + " thành công",
                studentService.updateStudent(stuId, student),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Boolean>> deleteStudent(@PathVariable Long stuId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xóa sinh viên " + stuId + " thành công",
                studentService.deleteStudent(stuId),
                HttpStatus.NO_CONTENT
        ), HttpStatus.NO_CONTENT);
    }

    @GetMapping("/students-by-name/{fullName}")
    public ResponseEntity<ApiDataResponse<List<Student>>> getStudentsByName(@PathVariable String fullName) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy sinh viên theo tên " + fullName + " thành công!",
                studentService.getStudentsByName(fullName),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Student>> getStudentById(@PathVariable Long stuId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy thông tin sinh viên " + stuId + " thành công",
                studentService.getStudentById(stuId),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @PatchMapping("/{stuId}")
    public ResponseEntity<ApiDataResponse<Student>> updatePartialProduct(@RequestBody Student product, @PathVariable("stuId") Long proId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sinh viên " + proId + " thành công",
                studentService.updatePartialProduct(proId, product),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}