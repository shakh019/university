package shakh.university.controller;

import shakh.university.dto.CreateCourseRequest;
import shakh.university.dto.CreateLessonRequest;
import shakh.university.entity.Course;
import shakh.university.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // POST /courses
    @PostMapping
    public Course createCourse(@RequestBody CreateCourseRequest req) {
        return courseService.createCourse(req);
    }

    // GET /courses/{id}
    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseService.getCourse(id);
    }

    // POST /courses/{courseId}/lessons
    @PostMapping("/{courseId}/lessons")
    public Course addLesson(@PathVariable Long courseId, @RequestBody CreateLessonRequest req) {
        return courseService.addLessonToCourse(courseId, req);
    }
}