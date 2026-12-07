package com.mysite.sbb.question;

import com.mysite.sbb.user.SiteUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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

    // 새 질문 저장
    public void create(String subject, String content, SiteUser author) {
        Question q = new Question();
        q.setSubject(subject);
        q.setContent(content);
        q.setCreateDate(LocalDateTime.now());
        q.setAuthor(author);
        this.qRepo.save(q);
    }
    //현재 페이지와 한페이지 갯수를 넣어 Pageable 객체를 만들어 입력하면
    public Page<Question> getList(int page){
        Pageable pageable = PageRequest.of(page, 10, Sort.by("createDate").descending());
        return this.qRepo.findAll(pageable);
    }
    // 질문 수정하기
    public void modify(Question question, String subject, String content) {
        question.setSubject(subject);
        question.setContent(content);
        question.setModifyDate(LocalDateTime.now());
        this.qRepo.save(question);
    }
    // 질문 삭제하기
    public void delete(Question question) {
        this.qRepo.delete(question);
    }
    // 질문 추천하기
    public void vote(Question question, SiteUser siteUser) {
        question.getVoter().add(siteUser); //set리스트에 유저추가
        this.qRepo.save(question);
    }
}
