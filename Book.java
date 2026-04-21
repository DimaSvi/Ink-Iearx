class Book {
    private String title;
    private int year;
    private Author author; // агрегація
    private String annotation;

    public Book(String title, int year, Author author, String annotation) {
        this.title = title;
        this.year = year;
        this.author = author;
        this.annotation = annotation;
    }

    public Book(String title, int year) {
        this(title, year, null, "");
    }

    public String getInfo() {
        String authorName = (author != null) ? author.getName() : "Невідомий автор";
        String info = "Назва: " + title + ", Рік видання: " + year + ", Автор: " + authorName;

        if (annotation != null && !annotation.isEmpty()) {
            info += "\n" + annotation;
        }

        return info;
    }

    public Author getAuthor() {
        return author;
    }
}