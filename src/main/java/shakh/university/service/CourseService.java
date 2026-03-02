package shakh.university.service;

import shakh.university.dto.CreateCourseRequest;
import shakh.university.dto.CreateLessonRequest;
import shakh.university.entity.Course;
import shakh.university.entity.Lesson;
import shakh.university.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Create course
    public Course createCourse(CreateCourseRequest req) {
        Course c = new Course();
        c.setTitle(req.title);
        c.setCredits(req.credits);
        return courseRepository.save(c);
    }

    public Course getCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found: " + id));
    }

    // 3) Add Lesson to Course (через cascade сохранятся lesson)
    @Transactional
    public Course addLessonToCourse(Long courseId, CreateLessonRequest req) {
        Course course = getCourse(courseId);

        Lesson lesson = new Lesson();
        lesson.setTopic(req.topic);
        lesson.setDuration(req.duration);

        course.addLesson(lesson); // helper выставит lesson.course = course

        return courseRepository.save(course);
    }
}