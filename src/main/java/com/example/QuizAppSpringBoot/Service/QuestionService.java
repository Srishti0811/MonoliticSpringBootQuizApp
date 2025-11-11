package com.example.QuizAppSpringBoot.Service;

import com.example.QuizAppSpringBoot.Model.Question;
import com.example.QuizAppSpringBoot.Model.QuestionDAO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity(questionDAO.findAll(), HttpStatus.OK);
        } catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try {
            return new ResponseEntity(questionDAO.findByCategory(category), HttpStatus.OK);
        } catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    @Transactional
    public ResponseEntity<String> addQuestion(Question question){
        try {
            questionDAO.save(question);
        } catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }
}
