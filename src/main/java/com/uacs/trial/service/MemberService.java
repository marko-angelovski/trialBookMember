package com.uacs.trial.service;

import com.uacs.trial.entity.Book;
import com.uacs.trial.entity.Member;
import com.uacs.trial.exceptions.NotFoundException;
import com.uacs.trial.repository.BookRepository;
import com.uacs.trial.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    private MemberRepository memberRepository;
    private BookRepository bookRepository;

    public MemberService(MemberRepository memberRepository, BookRepository bookRepository) {
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
    }

    public List<Member> getAllMembers(){
        return memberRepository.findAll();
    }
    public Member getMemberById(Long id){
        return memberRepository.findById(id).orElseThrow(()->new NotFoundException("Member with id " + id + " was not found!"));

    }

    public Member addMember(Member member){
        return memberRepository.save(member);

    }

    public Member updateMember(Member member, Long id){
        Member toUpdate = memberRepository.findById(id).orElseThrow(()->new NotFoundException("Member with id " + id + " was not found!"));

        toUpdate.setEmail(member.getEmail());
        toUpdate.setFirstName(member.getFirstName());
        toUpdate.setLastName(member.getLastName());

        return memberRepository.save(toUpdate);

    }

    public void deleteMember(Long id){
        if(!memberRepository.existsById(id)){
            throw new NotFoundException("Member with id \" + id + \" was not found!");
        }
        memberRepository.deleteById(id);
    }

    public void borrowBook(Long memberId, Long bookId){
        Member member= memberRepository.findById(memberId).orElseThrow(()->new NotFoundException("Member with id " + memberId + " was not found!"));
        Book book = bookRepository.findById(bookId).orElseThrow(()->new NotFoundException("Book with id " + bookId + " was not found!"));

        member.getBooks().add(book);
        memberRepository.save(member);



    }

    public List<Book> getBooksBorrowedByMember(Long memberId){
        Member member= memberRepository.findById(memberId).orElseThrow(()->new NotFoundException("Member with id " + memberId + " was not found!"));
        return member.getBooks();

    }

}
