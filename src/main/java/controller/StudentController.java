package controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.Student;
import service.*;


@RestController
@RequestMapping("/student")
public class StudentController{
	

		    private final StudentService studentService;

		    public StudentController(StudentService studentService) {
		        this.studentService = studentService;
		    }

		    @GetMapping
		    public List<Student> getAllStudents() {
		        return studentService.getAllStudents();
		    }

		    @GetMapping("/{id}")
		    public Student getStudentById(@PathVariable int id) {
		        return studentService.getStudentById(id);
		    }

		    @PostMapping
		    public Student createStudent(@RequestBody Student student) {
		        return studentService.createStudent(student);
		    }

		    @PutMapping("/{id}")
		    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
		        return studentService.updateStudent(id, student);
		    }

		    @DeleteMapping("/{id}")
		    public void deleteStudent(@PathVariable int id) {
		        studentService.deleteStudent(id);
		    }

		    @PostMapping("/{studentId}/assign-teacher/{teacherId}")
		    public Student assignTeacher(@PathVariable int studentId, @PathVariable int teacherId) {
		        return studentService.assignTeacherToStudent(studentId, teacherId);
		    }

		    @PostMapping("/{studentId}/assign-subject/{subjectId}")
		    public Student assignSubject(@PathVariable int studentId, @PathVariable int subjectId) {
		        return studentService.assignSubjectToStudent(studentId, subjectId);
		    }
		    
		    @PutMapping("/{studentId}/subjects-by-name")
		    public Student addSubjectsToStudentByName( @PathVariable int studentId, @RequestBody List<String> subjectNames) {
		        return studentService.addSubjectsToStudent(studentId, subjectNames);
		    }

		

}