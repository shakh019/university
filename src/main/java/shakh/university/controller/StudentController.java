package shakh.university.controller;

import shakh.university.dto.CreateStudentRequest;
import shakh.university.entity.Student;
import shakh.university.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST /students
    @PostMapping
    public Student createStudent(@RequestBody CreateStudentRequest req) {
        return studentService.createStudent(req);
    }

    // GET /students/{id}
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudent(id);
    }

    // POST /students/{studentId}/courses/{courseId}
    @PostMapping("/{studentId}/courses/{courseId}")
    public Student assignCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        return studentService.assignStudentToCourse(studentId, courseId);
    }

    // DELETE /students/{id}
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Deleted student " + id;
    }
}