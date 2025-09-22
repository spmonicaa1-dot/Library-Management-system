package com.kce.library.model;



import java.util.Date;
import java.util.Calendar;

public class BorrowTransaction {
    private int transactionId;
    private Member member;
    private Book book;
    private Date borrowDate;
    private Date dueDate;

    public BorrowTransaction(int transactionId, Member member, Book book) {
        this.transactionId = transactionId;
        this.member = member;
        this.book = book;
        this.borrowDate = new Date();

        Calendar cal = Calendar.getInstance();
        cal.setTime(borrowDate);
        cal.add(Calendar.DATE, member.getBorrowDays());
        this.dueDate = cal.getTime();
    }

    public int getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public Date getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "Borrow Receipt: TxnID=" + transactionId +
               " Member=" + member.getName() +
               " Book=" + book.getTitle() +
               " Due=" + dueDate;
    }
}

