import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetReader {
    private String filePath;
    private List<Book> books;

    public DatasetReader(String filePath) {
        this.filePath = filePath;
        this.books = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;
            boolean isFirstLine = true;
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header line
                }
                try {
                    // Split the line into fields, handling quoted values
                    List<String> bookData = parseCSVLine(line);
                    if (bookData.size() >= 7) {
                        String title = bookData.get(0);
                        String author = bookData.get(1);
                        float userRating = Float.parseFloat(bookData.get(2));
                        int reviews = Integer.parseInt(bookData.get(3));
                        float price = Float.parseFloat(bookData.get(4));
                        int year = Integer.parseInt(bookData.get(5));
                        String genre = bookData.get(6);
                        Book book = new Book(title, author, userRating, reviews, price, year, genre);
                        books.add(book);
                    }
                } catch (Exception e) {
                    System.out.println("Error parsing line: " + line + " - " + e.getMessage());
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading dataset file: " + e.getMessage());
        }
    }
    public List<Book> getBooks() {
        return books;
    }
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    public String getFilePath() {
        return filePath;
    }

    private List<String> parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder field = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                // Toggle in-quotes status
                inQuotes = !inQuotes;
                // If it's a double quote inside quotes, add a single quote
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++; // Skip next quote
                }
            } else if (c == ',' && !inQuotes) {
                // End of field
                result.add(field.toString().trim());
                field.setLength(0);
            } else {
                field.append(c);
            }
        }
        // Add the last field
        result.add(field.toString().trim());
        
        // Remove quotes from the beginning and end of fields if they exist
        for (int i = 0; i < result.size(); i++) {
            String value = result.get(i);
            if (value.startsWith("\"") && value.endsWith("\"")) {
                result.set(i, value.substring(1, value.length() - 1));
            }
        }
        
        return result;
    }
}
