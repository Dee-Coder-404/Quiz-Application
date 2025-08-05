package com.quiz.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quiz.entity.Question;
import com.quiz.entity.QuestionWrapper;
import com.quiz.entity.Quiz;
import com.quiz.entity.Response;
import com.quiz.repository.QuizRepository;

@Service
public class QuizService {
	
	@Autowired
	private QuizRepository quizrepo;
	
	public ResponseEntity<String> createQuiz(String category,int numQ,String title) {
		List<Question> list=quizrepo.findRandomQuestionByCategory(category,numQ);
		
		Quiz q=new Quiz();
		q.setTitle(title);
		q.setQuestion(list);
		quizrepo.save(q);
		return new ResponseEntity<>("Success",HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuestions(Integer id) {
		
		Quiz quizz=quizrepo.findById(id).orElseThrow(()->new RuntimeException("ID not Found" ));
		List<Question> list=quizz.getQuestion();
		List<QuestionWrapper> questionforuser=new ArrayList<>();
		
		for(Question q:list) {
			QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
			questionforuser.add(qw);
		}
		
		return new ResponseEntity<>(questionforuser,HttpStatus.OK);
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response) {
		Quiz quiz=quizrepo.findById(id).get();
		List<Question> question=quiz.getQuestion();
		int right=0;
		int i=0;
		for(Response resp:response) {
			if(resp.getResponse().equals(question.get(i).getCorrectanswer()))
				right++;
				i++;
		}
		return new ResponseEntity<>(right, HttpStatus.OK);
	}
}
