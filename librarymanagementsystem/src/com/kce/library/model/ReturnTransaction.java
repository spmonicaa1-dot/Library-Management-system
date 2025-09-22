package com.kce.library.model;



import java.util.Date;

public class ReturnTransaction {
    private int transactionId;
    private BorrowTransaction borrowTransaction;
    private Date returnDate;
    private double fine;

    public ReturnTransaction(int transactionId, BorrowTransaction borrowTransaction, Date returnDate) {
        this.transactionId = transactionId;
        this.borrowTransaction = borrowTransaction;
        this.returnDate = returnDate;
        this.fine = calculateFine();
    }

    private double calculateFine() {
        long diff = returnDate.getTime() - borrowTransaction.getDueDate().getTime();
        if (diff > 0) {
            long daysLate = diff / (1000 * 60 * 60 * 24);
            return daysLate * 10; // Rs.10 per day late
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Return Receipt: TxnID=" + transactionId +
               " Book=" + borrowTransaction.getBook().getTitle() +
               " Fine=" + fine;
    }
}

