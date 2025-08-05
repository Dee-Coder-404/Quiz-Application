package com.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.entity.QuestionWrapper;
import com.quiz.entity.Response;
import com.quiz.service.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {
	
	@Autowired
	private QuizService quizservice;
	
	@PostMapping("/create")
	public ResponseEntity<String> createQuery(@RequestParam String category,@RequestParam int numQ,@RequestParam String title){
		return quizservice.createQuiz(category,numQ,title);
		}
	 
	@GetMapping("get/{id}")
	public ResponseEntity< List<QuestionWrapper>> getQuestions(@PathVariable Integer id){ 
		
		return quizservice.getQuestions(id);
	} 
	
	@PostMapping("/submit/{id}")
	public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> response  ){
		
		return quizservice.calculateResult(id,response);
		
	}
}
