public class Main {
        public static void main(String[] args) {

                Author author1 = new Author("Taras Shevchenko", 1814);
                Author author2 = new Author("Леся Українка", 1871);

                Book book1 = new Book("Кобзар", 1840, author1, "Збірка поезій");
                Book book2 = new Book("Лісова пісня", 1911, author2, "");
                Book book3 = new Book("Анонімна книга", 2000);

                Library library = new Library("My Library");

                library.addBook(book1);
                library.addBook(book2);
                library.addBook(book3);

                System.out.println("All books:");
                System.out.println(library.listBooks());

                System.out.println("Books Shevchenka:");
                System.out.println(library.findBooksByAuthor("Taras Shevchenko"));
        }
}