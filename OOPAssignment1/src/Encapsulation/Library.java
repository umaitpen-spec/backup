package Encapsulation;

import java.util.List;

public class Library {
    List<Book> bookList;

    public Library(List<Book> bookList) {
        this.bookList = bookList;
    }

    public boolean addBook(Book book)
    {
        try {
            bookList.add(book);
            return true;
        }
        catch (Exception ex)
        {
            return false;
        }
    }

    public boolean removeBook(Book book)
    {
        try {
            bookList.remove(book);
            return true;
        }
        catch (Exception ex)
        {
            return false;
        }
    }
}
