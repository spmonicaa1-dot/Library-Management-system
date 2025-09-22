package com.kce.library.service;

import com.kce.library.model.*;
import com.kce.library.exception.*;

import java.util.*;

public class LibraryService {
    private Library library;
    private int transactionCounter = 1;

    // To keep track of borrowed books per member
    private Map<Integer, List<BorrowTransaction>> borrowedBooks = new HashMap<>();

    public LibraryService(Library library) {
        this.library = library;
    }

    public void addBook(Book book) {
        library.addBook(book);
    }

    public void addMember(Member member) {
        library.addMember(member);
    }

    public BorrowTransaction borrowBook(int memberId, String isbn)
            throws BookNotAvailableException, MemberNotFoundException, TransactionException {

        // find member
        Member member = library.getMembers().stream()
                .filter(m -> m.getMemberId() == memberId)
                .findFirst()
                .orElseThrow(() -> new MemberNotFoundException("Member not found"));

        // check borrow limit
        List<BorrowTransaction> borrowed = borrowedBooks.getOrDefault(memberId, new ArrayList<>());
        if (borrowed.size() >= member.getBorrowLimit()) {
            throw new TransactionException("Borrowing limit exceeded! Allowed: " + member.getBorrowLimit());
        }

        // find book
        Book book = library.getBooks().stream()
                .filter(b -> b.getIsbn().equals(isbn) && b.isAvailable())
                .findFirst()
                .orElseThrow(() -> new BookNotAvailableException("Book not available"));

        // update stock
        book.reduceStock();

        // create transaction
        BorrowTransaction txn = new BorrowTransaction(transactionCounter++, member, book);

        // store transaction
        borrowed.add(txn);
        borrowedBooks.put(memberId, borrowed);

        return txn;
    }

    public ReturnTransaction returnBook(int memberId, String isbn) throws TransactionException {
        List<BorrowTransaction> borrowed = borrowedBooks.get(memberId);

        if (borrowed == null || borrowed.isEmpty()) {
            throw new TransactionException("No borrowed books found for this member.");
        }

        // find transaction for this book
        BorrowTransaction borrowTxn = borrowed.stream()
                .filter(t -> t.getBook().getIsbn().equals(isbn))
                .findFirst()
                .orElseThrow(() -> new TransactionException("This book was not borrowed by the member."));

        // remove from borrowed list
        borrowed.remove(borrowTxn);

        // update stock
        borrowTxn.getBook().increaseStock();

        // create return transaction
        return new ReturnTransaction(transactionCounter++, borrowTxn, new Date());
    }

    public void displayAvailableBooks() {
        library.getBooks().forEach(System.out::println);
        
    }
}
