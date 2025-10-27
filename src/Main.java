class Author {
    private String firstName;
    private String lastName;

    public Author(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}

class Book {
    private String title;
    private Author author;
    private int publicationYear;

    public Book(String title, Author author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
}

public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Александр", "Пушкин");
        Author author2 = new Author("Лев", "Толстой");

        Book book1 = new Book("Евгений Онегин", author1, 1833);
        Book book2 = new Book("Война и мир", author2, 1869);

        System.out.println("Книга 1: " + book1.getTitle() + ", автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", год: " + book1.getPublicationYear());
        System.out.println("Книга 2: " + book2.getTitle() + ", автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() + ", год: " + book2.getPublicationYear());

        book1.setPublicationYear(1831); // Изменяем год публикации

        System.out.println("\nПосле изменения года публикации:");
        System.out.println("Книга 1: " + book1.getTitle() + ", автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", год: " + book1.getPublicationYear());
    }
}