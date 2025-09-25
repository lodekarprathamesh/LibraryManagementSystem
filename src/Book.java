public class Book {
    private String id;
    private String title;
    private String author;

    public Book(String bookId,String bookTitle,String bookAuthor){
        this.id = bookId;
        this.title = bookTitle;
        this.author = bookAuthor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
