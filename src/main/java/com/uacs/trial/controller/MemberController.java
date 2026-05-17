package com.uacs.trial.controller;


import com.uacs.trial.entity.Book;
import com.uacs.trial.entity.Member;
import com.uacs.trial.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MemberController {
    private MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/api/members")
    public List<Member> getAllMembers(){
        return memberService.getAllMembers();
    }
    @GetMapping("/api/members/{id}")
    public Member getMemberById(@PathVariable Long id){
        return memberService.getMemberById(id);
    }
    @PostMapping("/api/members")
    Member addMember(@RequestBody Member member){
        return  memberService.addMember(member);
    }
    @PutMapping("/api/members/{id}")
    Member updateMember(@PathVariable Long id, @RequestBody Member member){
        return memberService.updateMember(member,id);
    }
    @PostMapping("/api/members/{memberId}/books/{bookId}")
    void borrowBook(@PathVariable Long memberId, @PathVariable Long bookId){
        memberService.borrowBook(memberId,bookId);
    }
    @DeleteMapping("/api/members/{id}")
    void deleteBook(@PathVariable Long id){
        memberService.deleteMember(id);
    }

    @GetMapping("/api/members/books/{id}")
    List<Book> getBooksByMember(@PathVariable Long id){
        return memberService.getBooksBorrowedByMember(id);
    }

}
