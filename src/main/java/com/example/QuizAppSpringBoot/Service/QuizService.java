package com.example.QuizAppSpringBoot.Service;

import com.example.QuizAppSpringBoot.Model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuestionDAO questionDAO;

    @Autowired
    QuizDAO quizDAO;

    public ResponseEntity<String> createQuiz(String title, int numQ, String category) {

        List<Question> questions = questionDAO.findRandomByCategory(category,numQ);

        Quiz q = new Quiz();

        q.setTitle(title);
        q.setQuestions(questions);
        quizDAO.save(q);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(Integer id) {
        Optional<Quiz> quiz = quizDAO.findById(id);

        List<Question> questionsFromDB = quiz.get().getQuestions();

        List<QuestionWrapper> questionsForUsers = new ArrayList<>();

        for(Question q: questionsFromDB){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionsForUsers.add(qw);
        }

        return new ResponseEntity<>(questionsForUsers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getResult(Integer quizId, List<Response> response) {
        // Fetch the quiz
        Quiz quiz = quizDAO.findById(quizId).orElse(null);
        if (quiz == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        List<Question> questions = quiz.getQuestions();
        int score = 0;

        // Loop through each response
        for (Response res : response) {

            // Find the matching question by ID
            Question matchedQuestion = null;
            for (Question q : questions) {
                if (q.getId() == res.getId()) { // or q.getId().equals(res.getId())
                    matchedQuestion = q;
                    break;
                }
            }

            // If question found and the answer matches, increase score
            if (matchedQuestion != null &&
                    matchedQuestion.getRightAnswer().equals(res.getResponse())) {
                score++;
            }
        }

        return new ResponseEntity<>(score, HttpStatus.OK);
    }
}
