package com.example.demo.service;

import com.example.demo.dto.MemberRequest;
import com.example.demo.dto.MemberResponse;
import com.example.demo.exception.NotFoundException;
import com.example.demo.model.Member;
import com.example.demo.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    //DTO변환
    private MemberResponse mapToMemberResponse(Member member){
        return MemberResponse.builder()
                .id(member.getId())
                .name(member.getName())
                .email(member.getEmail())
                .age(member.getAge()).build();
    }

    //회원 생성
    public MemberResponse create(MemberRequest memberRequest) {
        Member member = Member.builder()
                .name(memberRequest.getName())
                .email(memberRequest.getEmail())
                .age(memberRequest.getAge())
                .build();
        memberRepository.save(member);

        return mapToMemberResponse(member);
    }

    //회원 전체 조회
    public List<MemberResponse> findAll() {
        return memberRepository
                .findAll()
                .stream()
                .map(this::mapToMemberResponse)
                .toList();
    }

    //회원 ID로 조회
    public MemberResponse findById(Long id){
        Member member = memberRepository.findById(id).orElseThrow(NotFoundException::new);
        return mapToMemberResponse(member);
    }

    //회원 정보 수정
    public MemberResponse update(Long id, MemberRequest memberRequest){
        Member member = memberRepository.findById(id).orElseThrow(NotFoundException::new);
        //password, enabled 필드를 유지해야함 나머지만 업데이트
        member.setName(memberRequest.getName());
        member.setEmail(memberRequest.getEmail());
        member.setAge(memberRequest.getAge());
        memberRepository.save(member);
        return mapToMemberResponse(member);
    }

    //회원 정보 수정(Patch방식)
    public MemberResponse patch(Long id, MemberRequest memberRequest){
        Member member = memberRepository.findById(id).orElseThrow(NotFoundException::new);

        //전달된 값이 있는 필드만 업데이트
        if(memberRequest.getName() != null)
            member.setName(memberRequest.getName());
        if(memberRequest.getEmail() != null)
            member.setEmail(memberRequest.getEmail());
        if(memberRequest.getAge() != null)
            member.setAge(memberRequest.getAge());

        memberRepository.save(member);
        return mapToMemberResponse(member);
    }

    //회원 삭제
    public void deleteById(Long id){
        Member member = memberRepository.findById(id).orElseThrow(NotFoundException::new);
        memberRepository.delete(member);
    }
}