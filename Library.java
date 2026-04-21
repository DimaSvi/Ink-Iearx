import java.util.ArrayList;
import java.util.List;

class Library {
    private String name;
    private List<Book> books;

    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public String listBooks() {
        if (books.isEmpty()) {
            return "Бібліотека порожня.";
        }

        StringBuilder result = new StringBuilder();
        for (Book book : books) {
            result.append(book.getInfo()).append("\n\n");
        }

        return result.toString();
    }

    public String findBooksByAuthor(String authorName) {
        StringBuilder result = new StringBuilder();

        for (Book book : books) {
            if (book.getAuthor() != null &&
                    book.getAuthor().getName().equalsIgnoreCase(authorName)) {
                result.append(book.getInfo()).append("\n\n");
            }
        }

        if (result.length() == 0) {
            return "Книги автора '" + authorName + "' не знайдено.";
        }

        return result.toString();
    }
}