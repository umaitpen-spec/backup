package model;

public class BookIssue {
    private Book book;
    private Member member;
    private int bookCount;
    public BookIssue(Book book, Member member, int bookCount) {
        this.book = book;
        this.member = member;
        this.bookCount = bookCount;
    }
    public Book getBook() {
        return book;
    }
    public void setBook(Book book) {
        this.book = book;
    }
    public Member getMember() {
        return member;
    }
    public void setMember(Member member) {
        this.member = member;
    }
    public int getBookCount() {
        return bookCount;
    }
    public void setBookCount(int bookCount) {
        this.bookCount = bookCount;
    }
    
}
