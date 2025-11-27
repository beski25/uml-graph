import java.util.ArrayList;

public class Library {
    private ArrayList<Book> availableBooks = new ArrayList<>();

    public void addBook(Book book) {
        availableBooks.add(book);
        System.out.println("Додано книгу: " + book);
    }

    public void lendBook(Book book, Reader reader) {
        if (availableBooks.contains(book)) {
            availableBooks.remove(book);
            reader.borrowBook(book);
        } else {
            System.out.println("Книга недоступна: " + book);
        }
    }

    @Override
    public String toString() {
        return "Доступні книги: " + availableBooks;
    }
}
