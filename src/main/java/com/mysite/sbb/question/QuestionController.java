package com.mysite.sbb.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    private QuestionService qService;

    @GetMapping("/list")
    public String list(Model model){
        List<Question> qList = qService.getList();
        model.addAttribute("qList", qList);
        return "question_list";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        //DB에서 id 질문 조회
        Question question = qService.getQuestion(id);
        model.addAttribute("question", question);
        return "question_detail";
    }
    // 질문 작성 폼
    @GetMapping("/create")
    public String questionCreate() {
        return "question_form";
    }
}
