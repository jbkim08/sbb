package com.mysite.sbb;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.answer.AnswerRepository;
import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionRepository;
import com.mysite.sbb.question.QuestionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Optional;

@SpringBootTest
class SbbApplicationTests {
    @Autowired //필드주입
    private QuestionRepository qRepo;
    @Autowired
    private AnswerRepository aRepo;
    @Autowired
    private QuestionService questionService;

    @Test
    void testQuestion() {
        /* 질문 입력
        Question q1 = new Question();
        q1.setSubject("sbb가 무엇인가요?");
        q1.setContent("sbb에 대해서 알고 싶습니다.");
        q1.setCreateDate(LocalDateTime.now());
        qRepo.save(q1);

        Question q2 = new Question();
        q2.setSubject("스프링부트 모델 질문입니다.");
        q2.setContent("id는 자동으로 생성되나요?");
        q2.setCreateDate(LocalDateTime.now());
        qRepo.save(q2); */
//        List<Question> all = qRepo.findAll();
//        for (Question q: all){
//            System.out.println(q.getSubject()); //제목
//        }
//
//       Optional<Question> oq = qRepo.findById(1);
//        if(oq.isPresent()){
//            Question q = oq.get(); //질문이 null일때 get쓰면 에러발생
//        } else {
//            System.out.println("질문을 찾을 수 없습니다.");
//        }

//        Question q = this.qRepo.findBySubject("sbb가 무엇인가요?");
//        System.out.println(q.getSubject());
//        System.out.println(q.getContent());
        //수정시 id가 있으면 수정이고 없으면 새로 입력
//        Optional<Question> oq = this.qRepo.findById(1); //1번 질문 가져오기
//        Question q = oq.get();
//        q.setSubject("수정된 제목!");
//        qRepo.save(q); // id가 있으면 입력이 아니라 수정됨.

        //qRepo.deleteById(4);
        Optional<Question> oq = this.qRepo.findById(3); //1번 질문 가져오기
        Question q = oq.get();
        qRepo.delete(q); //객체로 삭제

    }

    @Test
    void testAnswer(){
        Optional<Question> oq = this.qRepo.findById(2);
        Question q = oq.get(); //2번질문

        Answer a1 = new Answer();
        a1.setContent("네 자동으로 생성됩니다.");
        a1.setQuestion(q);
        a1.setCreateDate(LocalDateTime.now());
        aRepo.save(a1);
        Answer a2 = new Answer();
        a2.setQuestion(q);
        a2.setContent("아니요 생성안됩니다.");
        a2.setCreateDate(LocalDateTime.now());
        aRepo.save(a2);
    }

    @Test
    void testJpa(){
        for (int i = 1; i <= 300; i++) {
            String subject = String.format("테스트 데이터입니다:[%03d]", i);
            String content = "내용무";
            this.questionService.create(subject, content);
        }
    }
}
