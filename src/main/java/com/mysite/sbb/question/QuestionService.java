package com.mysite.sbb.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository qRepo;

    //모든 질문 리스트 조회
    public List<Question> getList(){
        return qRepo.findAll();
    }

    //ID로 질문 조회
    public Question getQuestion(Integer id) {
        Optional<Question> question = qRepo.findById(id);
        if (question.isPresent()) {
            return question.get();
        } else {
            throw new DataNotFoundException("question not found");
        }
    }
}
