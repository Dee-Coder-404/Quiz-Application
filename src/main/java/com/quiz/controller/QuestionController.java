package com.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.entity.Question;
import com.quiz.service.QuestionService;


@RestController
@RequestMapping("/questions")
public class QuestionController {
	
	@Autowired
	private QuestionService qservice;
	
	@GetMapping("/allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		return qservice.getAllQuestions();
	}
	
	@GetMapping("/category/{cat}")
	public ResponseEntity< List<Question> >getQuestionByCategory(@PathVariable String cat){
		
		return qservice.getQuestionByCategory(cat);
	}
	
	@PostMapping("/add")
	public ResponseEntity< String> addquestion(@RequestBody Question question) {
		 return qservice.addQuestions(question);
		 
	}
}
