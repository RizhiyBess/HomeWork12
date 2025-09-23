import javax.lang.model.element.Name;

public class Book {
    private final Author author;
    private String titleBook;
    private int yearPublication;

    public Book(String titleBook, Author author, int yearPublication) {
        this.titleBook = titleBook;
        this.author = author;
        this.yearPublication = yearPublication;
    }

    public String getTitleBook() {
        return titleBook;
    }

    public String getAuthor() {
        return author.getName() + " " + author.getSurname();
    }

    public int getYearPublication() {
        return yearPublication;
    }

    public void setYearPublication(int yearPublication) {
        this.yearPublication = yearPublication;
    }
}
