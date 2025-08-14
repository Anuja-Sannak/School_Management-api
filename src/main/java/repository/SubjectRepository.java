package repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import entity.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {

	Optional<Subject> findByName(String subjectName);
	
} 