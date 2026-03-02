package shakh.university.service;

import shakh.university.dto.CreateStudentRequest;
import shakh.university.entity.Course;
import shakh.university.entity.Student;
import shakh.university.entity.StudentProfile;
import shakh.university.repository.CourseRepository;
import shakh.university.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // 1) Create Student + Profile (profile сохранится через cascade)
    public Student createStudent(CreateStudentRequest req) {
        Student s = new Student();
        s.setFirstName(req.firstName);
        s.setLastName(req.lastName);
        s.setEmail(req.email);

        StudentProfile p = new StudentProfile();
        p.setAddress(req.address);
        p.setPhone(req.phone);
        p.setBirthDate(req.birthDate);

        s.setProfile(p); // важно: связываем обе стороны (bidirectional)

        return studentRepository.save(s);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    // 2) Assign Student to Course (Many-to-Many)
    @Transactional
    public Student assignStudentToCourse(Long studentId, Long courseId) {
        Student student = getStudent(studentId);

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));

        student.addCourse(course); // наш helper метод поддерживает обе стороны

        // можно и без save из-за @Transactional, но так понятнее:
        return studentRepository.save(student);
    }

    // 4) Delete Student -> Profile удалится автоматически (orphanRemoval = true)
    public void deleteStudent(Long id) {
        Student student = getStudent(id);
        studentRepository.delete(student);
    }
}