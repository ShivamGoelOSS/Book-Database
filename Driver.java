import java.util.*;
public class Driver {
    public static void main(String[] args) {
        // Example usage of DatasetReader
        DatasetReader datasetReader = new DatasetReader("bestsellers with categories.csv");
        // Assuming you have a method to get the books list
        List<Book> books = datasetReader.getBooks();
        // for (Book book : books) {
        //     book.printDetails();
        //     break; // Remove this line to print all books
        // }
        // Example usage of BookService
        BookService bookService = new BookService(books);
        int count = bookService.getNumberOfBooksByAuthor("J.K. Rowling");
        System.out.println("Number of books by J.K. Rowling: " + count);
    }
    
}
