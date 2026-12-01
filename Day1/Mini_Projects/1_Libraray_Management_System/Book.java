
import java.io.Serializable;

class Book implements Comparable<Book>, Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String title, author, category;
    double price;
    boolean available = true;

    Book(int id, String title, String author,
         String category, double price) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
    }

    public int compareTo(Book b) {
        return Integer.compare(id, b.id);
    }

    public String toString() {
        return id + " | " + title + " | " + author
                + " | " + category + " | " + price
                + (available ? " | Available" : " | Issued");
    }
}
