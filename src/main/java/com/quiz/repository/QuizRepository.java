package com.quiz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.quiz.entity.Question;
import com.quiz.entity.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Integer> {
	
	@Query(value= "SELECT * FROM Question where q.category=:category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
	List<Question> findRandomQuestionByCategory(String category, int numQ);
	
}
