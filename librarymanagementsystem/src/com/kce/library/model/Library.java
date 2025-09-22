package com.kce.library.model;


import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book book) { books.add(book); }
    public void addMember(Member member) { members.add(member); }
    public List<Book> getBooks() { return books; }
    public List<Member> getMembers() { return members; }
}

