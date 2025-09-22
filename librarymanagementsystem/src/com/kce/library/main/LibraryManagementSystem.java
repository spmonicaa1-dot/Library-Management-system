package com.kce.library.main;

import com.kce.library.model.*;
import com.kce.library.service.*;
import com.kce.library.exception.*;

import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library library = new Library();
        LibraryService service = new LibraryService(library);

        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Available Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ISBN: ");
                        String isbn = sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author Name: ");
                        String authorName = sc.nextLine();
                        System.out.print("Enter Stock: ");
                        int stock = sc.nextInt();

                        Author author = new Author(authorName, "Unknown");
                        Book book = new Book(isbn, title, author, stock);
                        service.addBook(book);
                        System.out.println("Book added successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Member ID: ");
                        int memberId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Member Name: ");
                        String memberName = sc.nextLine();
                        System.out.print("Premium Member? (yes/no): ");
                        String isPremium = sc.nextLine();

                        Member member;
                        if (isPremium.equalsIgnoreCase("yes")) {
                            member = new PremiumMember(memberId, memberName);
                        } else {
                            member = new Member(memberId, memberName);
                        }
                        service.addMember(member);
                        System.out.println("Member added successfully!");
                        break;

                    case 3:
                        System.out.print("Enter Member ID: ");
                        int borrowMemberId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter ISBN: ");
                        String borrowIsbn = sc.nextLine();

                        BorrowTransaction borrowTxn = service.borrowBook(borrowMemberId, borrowIsbn);
                        System.out.println("Book borrowed successfully!");
                        System.out.println(borrowTxn);
                        break;

                    case 4:
                        System.out.print("Enter Member ID: ");
                        int returnMemberId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter ISBN: ");
                        String returnIsbn = sc.nextLine();

                        ReturnTransaction returnTxn = service.returnBook(returnMemberId, returnIsbn);
                        System.out.println("Book returned successfully!");
                        System.out.println(returnTxn);
                        break;

                    case 5:
                        service.displayAvailableBooks();
                        break;

                    case 6:
                        exit = true;
                        System.out.println("Exiting... Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
