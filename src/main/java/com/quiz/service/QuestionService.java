package com.quiz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quiz.entity.Question;
import com.quiz.repository.QuestionRepo;

@Service
public class QuestionService {
	
	@Autowired
	private QuestionRepo qrepo;
	 
	public ResponseEntity<List<Question>> getAllQuestions() { 
	  return new ResponseEntity<>(qrepo.findAll(),HttpStatus.OK);
	} 
	
	public ResponseEntity<List<Question>> getQuestionByCategory(String category){
		return new ResponseEntity <>  ( qrepo.findByCategory(category),HttpStatus.OK);
	}

	public ResponseEntity<String> addQuestions(Question question) {
		qrepo.save(question);
		 return new ResponseEntity<>("Success",HttpStatus.CREATED);
	}
}
