package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.exception.MemberNotFoundException;
import com.library.librarymanagementsystem.model.Member;
import com.library.librarymanagementsystem.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // ADD MEMBER
    public Member addMember(Member member) {
        return memberRepository.save(member);
    }

    // GET ALL MEMBERS
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // GET MEMBER BY ID
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with id: " + id));
    }

    // DELETE MEMBER
    public void deleteMember(Long id) {

        if (!memberRepository.existsById(id)) {
            throw new MemberNotFoundException("Member not found with id: " + id);
        }

        memberRepository.deleteById(id);
    }
}