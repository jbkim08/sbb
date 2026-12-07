package com.mysite.sbb.answer;

import com.mysite.sbb.question.Question;
import com.mysite.sbb.user.SiteUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@Entity
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createDate;
    private LocalDateTime modifyDate; //수정일자

    @ManyToOne  //외래키 설정
    private Question question;

    @ManyToOne
    private SiteUser author; //외래키 : 글쓴이 (사이트유저 참조)

    @ManyToMany
    Set<SiteUser> voter; //추천인 (중복안됨)
}
