import java.util.ArrayList;

public class Reader {
    private String name;
    private ArrayList<Book> books = new ArrayList<>();

    public Reader(String name) {
        this.name = name;
    }

    public void borrowBook(Book book) {
        books.add(book);
        System.out.println(name + " взяв книгу: " + book);
    }

    public void returnBook(Book book) {
        books.remove(book);
        System.out.println(name + " повернув книгу: " + book);
    }

    @Override
    public String toString() {
        return "Читач: " + name + ", книги: " + books;
    }
}
