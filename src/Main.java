public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("Кобзар", "Тарас Шевченко", 1840);
        Book b2 = new Book("Місто", "Валер'ян Підмогильний", 1928);

        Reader r1 = new Reader("Олег");

        library.addBook(b1);
        library.addBook(b2);

        System.out.println(library);

        library.lendBook(b1, r1);
        System.out.println(library);

        r1.returnBook(b1);
        library.addBook(b1);

        System.out.println(r1);
        System.out.println(library);
    }
}
