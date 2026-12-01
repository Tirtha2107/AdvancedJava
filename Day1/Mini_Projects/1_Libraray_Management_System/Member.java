
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Member implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    List<Book> issuedBooks = new ArrayList<>();

    Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " | " + name;
    }
}
