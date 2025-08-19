import java.util.ArrayList;
import java.util.List;

public class BookService {
    private List<Book> books;
    public BookService(List<Book> books) {
        this.books = books;
    }
    public int getNumberOfBooksByAuthor(String author) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                count++;
            }
        }
        return count;
    }

    public void printAllAuthors() {
        List<String> authors = new ArrayList<>();
        for (Book book : books) {
            String author = book.getAuthor();
            if (!authors.contains(author)) {
                authors.add(author);
            }
        }
        for (String author : authors) {
            System.out.println(author);
        }
    }

    public void printBooksNamesByAuthor(String author) {
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book.getTitle());
            }
        }
    }

    public void printBooksWithRatingEqualTo(float rating) {
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                System.out.println(book.getTitle() + " by " + book.getAuthor());
            }
        }
    }

    public void printPriceOfBooksByAuthor(String author) {
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book.getTitle() + " - Price: $" + book.getPrice());
            }
        }
    }
}
