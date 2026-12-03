package com.mysite.sbb.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository qRepo;

    //모든 질문 리스트 조회
    public List<Question> getList(){
        return qRepo.findAll();
    }
}
