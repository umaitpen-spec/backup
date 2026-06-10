package repo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BookRepo {
    public Map<String,model.Book> bookList = new HashMap<>();

    public Set<String> getBookList()
    {
        return bookList.keySet();
    }

    public model.Book getBook(String bookName)
    {
        return bookList.get(bookName);
    }
}
