package com.example.QuizAppSpringBoot.Controller;

import com.example.QuizAppSpringBoot.Model.Question;
import com.example.QuizAppSpringBoot.Model.QuestionWrapper;
import com.example.QuizAppSpringBoot.Model.Response;
import com.example.QuizAppSpringBoot.Service.QuizService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    //In postman - http://localhost:8080/quiz/createQuiz?title=JQuiz&numQ=5&category=JAVA
    @PostMapping("/createQuiz")
    public ResponseEntity<String> createQuiz(@RequestParam String title, @RequestParam int numQ, @RequestParam String category){
        return quizService.createQuiz(title, numQ, category);
        //quizService.createQuiz(title, numQ, category);
    }

    //In postman - http://localhost:8080/quiz/getQuiz/1
    @GetMapping("/getQuiz/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id){
        return quizService.getQuiz(id);
    }


    //http://localhost:8080/quiz/submit/1
    //[
    //    {
    //        "id":12,
    //        "response": "string"
    //    },
    //    {
    //        "id":17,
    //        "response": "public"
    //    },
    //    {
    //        "id":25,
    //        "response": "extends"
    //    },
    //    {
    //        "id":8,
    //        "response": "final"
    //    },
    //    {
    //        "id":10,
    //        "response": "Ability to take multiple forms"
    //    }
    //
    //]
    @PostMapping("/submit/{quizId}")
    public ResponseEntity<Integer> getResult(@PathVariable Integer quizId, @RequestBody List<Response> response){
        return quizService.getResult(quizId, response);
    }
}
