package view;

import java.util.Scanner;
import java.util.Set;
import model.Member;
import service.BookService;

public class BookView {
    Scanner sc;
    BookService bookSrc;
    public BookView(Scanner sc) {
        this.sc = sc;
        bookSrc = new BookService(sc);
    }

    public void borrowBook(Member currUser) {
        Set<String> bookSet = bookSrc.getBookList();
        System.out.println("Book List");
        for(String book:bookSet)
                System.out.println(book);
        System.out.print("Enter BookName");
        String bookName = sc.next();
        System.out.print("Enter Quantity");
        int qty = sc.nextInt();
        bookSrc.borrowBook(bookName, qty, currUser);
    }

    public void returnBook(Member currUser) {
        System.out.print("Enter BookName");
        String bookName = sc.next();
        System.out.print("Enter Quantity");
        int qty = sc.nextInt();
        bookSrc.returnBook(bookName,qty,currUser);
    }

}
