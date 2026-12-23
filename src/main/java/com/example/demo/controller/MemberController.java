package com.example.demo.controller;

import com.example.demo.dto.ArticleRequest;
import com.example.demo.dto.ArticleResponse;
import com.example.demo.dto.MemberRequest;
import com.example.demo.dto.MemberResponse;
import com.example.demo.model.Member;
import com.example.demo.repository.MemberRepository;
import com.example.demo.service.ArticleService;
import com.example.demo.service.MemberService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.sql.rowset.serial.SerialException;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
//    private final MemberRepository memberRepository;
    private final MemberService memberService;
//    private final MemberRepository memberRepository;
    private final ArticleService articleService;

    //게시글 생성
    @PostMapping("/{id}/articles")
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleResponse postArticle(@PathVariable("id") Long id, @RequestBody ArticleRequest articleRequest){
        return articleService.create(id, articleRequest);
    }
//    //리다이렉트
//    @GetMapping("/{id}/articles")
//    public void getArticle(@PathVariable("id") Long id, HttpServletResponse response) throws SerialException, IOException {
//        response.sendRedirect("/api/articles?memberId=" + id);
//    }
    //포워드
    @GetMapping("/{id}/articles")
    public void getArticle(@PathVariable("id") Long id, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession()
                .getServletContext()
                .getRequestDispatcher("/api/articles?memberId=" + id)
                .forward(request, response);
    }


    //--------------------------------------------------------------------

    //회원 생성
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse post(@RequestBody MemberRequest memberRequest){
//        return memberRepository.save(member);
        return  memberService.create(memberRequest);
    }

//    @GetMapping
//    public List<Member> getAll(){
//        return memberRepository.findAll();
//    }


//    @GetMapping("/{id}")
//    public Member get(@PathVariable("id") Long id){
//        return memberRepository.findById(id).orElse(null);
//    }
    //회원 조회
    @GetMapping("/{id}")
    public MemberResponse get(@PathVariable("id") Long id){
        return memberService.findById(id);
    }
    //전체 회원 조회
    @GetMapping
    public List<MemberResponse> getAll(){
        return memberService.findAll();
    }

//    @PutMapping("/{id}")
//    public Member put(@PathVariable("id") Long id, @RequestBody Member member){
//        member.setId(id);
//        return memberRepository.save(member);
//    }

    //회원 PUT 수정
    @PutMapping("/{id}")
    public MemberResponse put(@PathVariable("id") Long id, @RequestBody MemberRequest memberRequest){
        return memberService.update(id, memberRequest);
    }

//    @PatchMapping("/{id}")
//    public Member patch(@PathVariable("id") Long id, @RequestBody Member patch){
//        Member member = memberRepository.findById(id).orElse(null);
//        if(member != null){
//            if(patch.getName() != null) member.setName(patch.getName());
//            if(patch.getEmail() != null) member.setEmail(patch.getEmail());
//            if(patch.getAge() != null) member.setAge(patch.getAge());
//            memberRepository.save(member);
//        }
//        return member;
//    }

    //회원 Patch 수정
    @PatchMapping("/{id}")
    public MemberResponse patch(@PathVariable("id") Long id, @RequestBody MemberRequest memberRequest){
        return memberService.patch(id, memberRequest);
    }

//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable("id") Long id) {
//        memberRepository.deleteById(id);
//    }

    //회원 삭제
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id){
        memberService.deleteById(id);
    }

}
