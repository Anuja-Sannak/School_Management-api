package service;

import java.util.List;

import org.springframework.stereotype.Service;
import entity.Student;
import entity.Teacher;
import entity.Subject;
import repository.*;


@Service
public class StudentService {

	    private final StudentRepository studentRepository;
	    private final TeacherRepository teacherRepository;
	    private final SubjectRepository subjectRepository;

	    public StudentService(StudentRepository studentRepository, TeacherRepository teacherRepository, SubjectRepository subjectRepository) {
	        this.studentRepository = studentRepository;
	        this.teacherRepository = teacherRepository;
	        this.subjectRepository = subjectRepository;
	    }
	    public List<Student> getAllStudents(){
	    	return studentRepository.findAll();
	    }
	    
	    
	    public Student getStudentById(int id) {
	    	Student student =studentRepository.findById(id).orElse(null);
	    	if(student == null) {
	    		throw new RuntimeException("Student not found");
	    	}
	    	return student;
	    }

	    public Student createStudent(Student student) {
	        return studentRepository.save(student);
	    }

	    public void deleteStudent(int id) {
	        studentRepository.deleteById(id);
	    }
	    
	    public Student updateStudent(int id, Student updatedStudent) {
	    	Student existingStudent =studentRepository.findById(id).orElse(null);
	    	if(existingStudent == null) {
	    		throw new RuntimeException("Student not found");
	    	}
	    	existingStudent.setName(updatedStudent.getName());
	    	existingStudent.setAddress(updatedStudent.getAddress());
	    	
	    	return studentRepository.save(existingStudent);
	    }
 
	    public Student assignTeacherToStudent(int studentId, int teacherId) {
	        
	        Student student = studentRepository.findById(studentId).orElse(null);
	        if (student == null) {
	            throw new RuntimeException("Student not found");
	        }
	        Teacher teacher = teacherRepository.findById(teacherId).orElse(null);
	        if (teacher == null) {
	            throw new RuntimeException("Teacher not found");
	        }
	        student.getTeacher().add(teacher);

	        return studentRepository.save(student);
	    }
    
	    public Student assignSubjectToStudent(int studentId, int subjectId) {
	    	Student student = studentRepository.findById(studentId).orElse(null);
	    	if(student == null) {
	    		throw new RuntimeException("Student not found");
	    	}
	    	
	    	Subject subject = subjectRepository.findById(subjectId).orElse(null);
	    	if(subject == null) {
	    		throw new RuntimeException("Subject not found");
	    	}
	    	student.getSubjects().add(subject);
	    	return studentRepository.save(student);
	    }

	    public Student addSubjectsToStudent(int studentId, List<String> subjectName) {
	    	Student student = studentRepository.findById(studentId).orElse(null);
	    	if(student == null) {
	    		throw new RuntimeException("Student not found");
	    	}
	    	for(String subjectId : subjectName) {
	    		Subject subject = subjectRepository.findByName(subjectId).orElse(null);
		    	if(subject == null) {
		    		throw new RuntimeException("Subject not found");
		    	}
		    	student.getSubjects().add(subject);
	    	}
	    	return studentRepository.save(student);
	    }

	
	
}