package controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import entity.Teacher;
import service.*;

@RestController
@RequestMapping("/teacher")
public class TeacherController{
	

		    private final TeacherService teacherService;

		    public TeacherController(TeacherService teacherService) {
		        this.teacherService = teacherService;
		    }

		    @GetMapping
		    public List<Teacher> getAllTeachers() {
		        return teacherService.getAllTeachers();
		    }

		    @GetMapping("/{id}")
		    public Teacher getTeacherById(@PathVariable int id) {
		        return teacherService.getTeacherById(id);
		    }

		    @PostMapping
		    public Teacher createTeacher(@RequestBody Teacher teacher) {
		        return teacherService.createTeacher(teacher);
		    }

		    @PutMapping("/{id}")
		    public Teacher updateTeacher(@PathVariable int id, @RequestBody Teacher teacher) {
		        return teacherService.updateTeacher(id, teacher);
		    }

		    @DeleteMapping("/{id}")
		    public void deleteTeacher(@PathVariable int id) {
		        teacherService.deleteTeacher(id);
		    }

		    @PostMapping("/{teacherId}/assign-subject/{subjectId}")
		    public Teacher assignSubject(@PathVariable int teacherId, @PathVariable int subjectId) {
		        return teacherService.assignSubjectToTeacher(teacherId, subjectId);
		    }
		
		    @PutMapping("/{teacherId}/update-subject/{subjectId}")
		    public Teacher updateTeacherSubjects(@PathVariable int teacherId, @PathVariable int subjectId) {
		        return teacherService.updateTeacherSubjects(teacherId, subjectId);
		    }
		    
		    @PutMapping("/{teacherId}/replace-subject")
		    public Teacher replaceSubject(@PathVariable int teacherId, @RequestParam int oldSubjectId,@RequestParam int newSubjectId) {

		        return teacherService.replaceSubjectForTeacher(teacherId, oldSubjectId, newSubjectId);
		    }

}