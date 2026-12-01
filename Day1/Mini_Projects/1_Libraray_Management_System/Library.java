
import java.io.Serializable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Library implements Serializable {

    private static final long serialVersionUID = 1L;

    Repository<Book> books = new Repository<>();
    Repository<Member> members = new Repository<>();

    HashSet<Integer> bookIds = new HashSet<>();
    TreeSet<String> categories = new TreeSet<>();

    Map<Integer, Queue<Integer>> waitingList = new HashMap<>();

    LinkedList<String> activityLog = new LinkedList<>();

    // Add activity
    void log(String message) {
        activityLog.addFirst(message);

        if (activityLog.size() > 10) {
            activityLog.removeLast();
        }
    }

    // Add Book
    void addBook(Book b) {

        if (bookIds.contains(b.id)) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(b.id, b);
        bookIds.add(b.id);
        categories.add(b.category);

        log("Book added: " + b.title);

        System.out.println("Book added successfully!");
    }

    // Remove Book using Iterator
    void removeBook(int id) {

        Iterator<Book> it = books.getAll().iterator();

        while (it.hasNext()) {
            Book b = it.next();

            if (b.id == id) {

                if (!b.available) {
                    System.out.println("Book is issued!");
                    return;
                }

                it.remove();
                bookIds.remove(id);
                log("Book removed: " + b.title);

                System.out.println("Book removed successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Add Member
    void addMember(Member m) {

        if (members.findById(m.id) != null) {
            System.out.println("Member ID already exists!");
            return;
        }

        members.add(m.id, m);
        log("Member added: " + m.name);

        System.out.println("Member added successfully!");
    }

    // List Books
    void listBooks() {

        if (books.getAll().isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books.getAll()) {
            System.out.println(b);
        }
    }

    // List Members
    void listMembers() {

        for (Member m : members.getAll()) {
            System.out.println(m);
        }
    }

    // Issue Book
    void issueBook(int bookId, int memberId) {

        Book b = books.findById(bookId);
        Member m = members.findById(memberId);

        if (b == null || m == null) {
            System.out.println("Book or Member not found!");
            return;
        }

        if (!b.available) {

            waitingList.putIfAbsent(bookId, new LinkedList<>());
            waitingList.get(bookId).offer(memberId);

            System.out.println("Book already issued.");
            System.out.println("Member added to waiting list.");
            return;
        }

        b.available = false;
        m.issuedBooks.add(b);

        log("Book issued: " + b.title + " to " + m.name);

        System.out.println("Book issued successfully!");
    }

    // Return Book
    void returnBook(int bookId, int memberId) {

        Book b = books.findById(bookId);
        Member m = members.findById(memberId);

        if (b == null || m == null ||
                !m.issuedBooks.contains(b)) {

            System.out.println("Invalid return details!");
            return;
        }

        m.issuedBooks.remove(b);
        b.available = true;

        log("Book returned: " + b.title);

        System.out.println("Book returned successfully!");

        // Give book to next waiting member
        Queue<Integer> q = waitingList.get(bookId);

        if (q != null && !q.isEmpty()) {

            while (!q.isEmpty()) {

                int nextId = q.poll();
                Member nextMember = members.findById(nextId);

                if (nextMember != null) {

                    b.available = false;
                    nextMember.issuedBooks.add(b);

                    log("Book issued to waiting member: "
                            + nextMember.name);

                    System.out.println(
                            "Book automatically issued to "
                            + nextMember.name);

                    break;
                }
            }
        }
    }

    // Search Books using Predicate
    void searchBooks(String keyword) {

        Predicate<Book> search = b ->
                b.title.toLowerCase().contains(keyword.toLowerCase())
                || b.author.toLowerCase().contains(keyword.toLowerCase())
                || b.category.toLowerCase().contains(keyword.toLowerCase());

        books.getAll().stream()
                .filter(search)
                .forEach(System.out::println);
    }

    // Sort Books
    void sortBooks(int choice) {

        List<Book> list = new ArrayList<>(books.getAll());

        if (choice == 1) {
            list.sort(Comparator.comparing(b -> b.title));
        }
        else if (choice == 2) {
            list.sort(Comparator.comparingDouble(
                    (Book b) -> b.price).reversed());
        }
        else if (choice == 3) {
            list.sort(Comparator.comparing(b -> b.author));
        }

        list.forEach(System.out::println);
    }

    // Category Report using HashMap and Stream
    void categoryReport() {

        Map<String, Long> count = books.getAll().stream()
                .collect(Collectors.groupingBy(
                        b -> b.category, Collectors.counting()));

        count.forEach((category, total) ->
                System.out.println(category + " : " + total));
    }

    // Total Library Value
    void totalValue() {

        double total = books.getAll().stream()
                .mapToDouble(b -> b.price)
                .sum();

        System.out.println("Total Library Value: Rs. " + total);
    }

    // Most Expensive Book using PriorityQueue
    void expensiveBook() {

        PriorityQueue<Book> pq = new PriorityQueue<>(
                Comparator.comparingDouble(
                        (Book b) -> b.price).reversed());

        pq.addAll(books.getAll());

        if (!pq.isEmpty()) {
            System.out.println("Most Expensive Book:");
            System.out.println(pq.poll());
        }
    }

    // Members with Issued Books
    void issuedReport() {

        for (Member m : members.getAll()) {

            if (!m.issuedBooks.isEmpty()) {

                System.out.println("Member: " + m.name);

                for (Book b : m.issuedBooks) {
                    System.out.println(b.title);
                }
            }
        }
    }

    // Unique Categories using TreeSet
    void showCategories() {
        for (String c : categories) {
            System.out.println(c);
        }
    }

    // Recent Activity
    void showActivity() {

        ListIterator<String> it =
                activityLog.listIterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
