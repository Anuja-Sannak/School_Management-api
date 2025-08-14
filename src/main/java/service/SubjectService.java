package service;

import java.util.List;

import org.springframework.stereotype.Service;
import entity.Subject;
import repository.*;


@Service
public class SubjectService {

	    private final SubjectRepository subjectRepository;

	    public SubjectService(SubjectRepository subjectRepository) {
	        
	        this.subjectRepository = subjectRepository;
	    }
	    
	    public List<Subject> getAllSubjects(){
	    	return subjectRepository.findAll();
	    }
	   
	    
	    public Subject getSubjectById(int id) {
	    	Subject subject =subjectRepository.findById(id).orElse(null);
	    	if(subject == null) {
	    		throw new RuntimeException("Subject not found");
	    	}
	    	return subject;
	    }

	    public Subject createSubject(Subject subject) {
	        return subjectRepository.save(subject);
	    }

	    public void deleteSubject(int id) {
	        subjectRepository.deleteById(id);
	    }
	    
	    public Subject updateSubject(int id, Subject updatedSubject) {
	    	Subject existingSubject =subjectRepository.findById(id).orElse(null);
	    	if(existingSubject == null) {
	    		throw new RuntimeException("Subject not found");
	    	}
	    	existingSubject.setName(updatedSubject.getName());
	    	
	    	return subjectRepository.save(existingSubject);
	    }
 
	  
}