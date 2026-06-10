package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import model.Book;
import model.BookIssue;
import model.Member;
import repo.BookRepo;

public class BookService {
    BookRepo bookRepo;
    public Map<Book,Integer> bookStatusList = new HashMap<>();
    public Map<Member,List<BookIssue>> memberStatusList = new HashMap<>();
    Scanner sc;

    public BookService(Scanner sc) {
        this.sc = sc;
        bookRepo = new BookRepo();
        addDefaultBook("Java", 5);
        addDefaultBook("Python", 5);
        addDefaultBook("C++", 5);
        addDefaultBook("DataStructures", 5);
        addDefaultBook("Algorithms", 5);
    }

    private void addDefaultBook(String bookName, int qty) {
        Book book = new Book(bookName);
        bookRepo.bookList.put(bookName, book);
        bookStatusList.put(book, qty);
    }
    public Set<String> getBookList()
    {
        return bookRepo.getBookList();
    }

    public void borrowBook(String bookName, int qty,Member member) {
        Book book = bookRepo.getBook(bookName);
        if (book == null) {
            System.out.println("Book Not Found");
            return;
        }
        if (member == null) {
            System.out.println("Please login first");
            return;
        }
        if (qty <= 0) {
            System.out.println("Invalid Quantity");
            return;
        }
        int bookCount = bookStatusList.get(book);
        if(bookCount >= qty)
        {
            System.out.println("Book Issued");
            bookStatusList.put(book,bookCount-qty);
            List<BookIssue> bookList = memberStatusList.computeIfAbsent(member, key -> new ArrayList<>());
            for(BookIssue bissue:bookList)
            {
                if(bissue.getBook().getName().equals(book.getName())) {
                    bissue.setBookCount(bissue.getBookCount() + qty);
                    return;
                }
            }
            BookIssue bookIssue = new BookIssue(book,member,qty);
            bookList.add(bookIssue);

        }
        else
            System.out.println("Book Not Available");

    }
    public void returnBook(String bookName, int qty, Member currUser) {
        Book book = bookRepo.getBook(bookName);
        if (book == null) {
            System.out.println("Book Not Found");
            return;
        }
        if (currUser == null) {
            System.out.println("Please login first");
            return;
        }
        if (qty <= 0) {
            System.out.println("Invalid Quantity");
            return;
        }

        List<BookIssue> bookList = memberStatusList.get(currUser);
        if (bookList == null || bookList.isEmpty()) {
            System.out.println("No books borrowed");
            return;
        }

        for(int i = 0; i < bookList.size(); i++)
        {
            BookIssue bissue = bookList.get(i);
            if(bissue.getBook().getName().equals(book.getName()))
            {
                if (bissue.getBookCount() < qty) {
                    System.out.println("Return quantity is greater than borrowed quantity");
                    return;
                }

                int remainingCount = bissue.getBookCount() - qty;
                if (remainingCount == 0) {
                    bookList.remove(i);
                }
                else {
                    bissue.setBookCount(remainingCount);
                }

                if (bookList.isEmpty()) {
                    memberStatusList.remove(currUser);
                }

                bookStatusList.put(book, bookStatusList.getOrDefault(book, 0) + qty);
                System.out.println("Book returned");
                return;
            }
        }
        System.out.println("This book was not borrowed by user");
    }
}
