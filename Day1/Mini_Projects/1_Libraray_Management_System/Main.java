
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = FileManager.loadLibrary();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View All Books");
            System.out.println("8. Search Books");
            System.out.println("9. Sort Books");
            System.out.println("10. Reports");
            System.out.println("11. Export Report");
            System.out.println("12. View Categories");
            System.out.println("13. Recent Activity");
            System.out.println("0. Save and Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    library.addBook(
                            new Book(id, title, author,
                                    category, price));
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    library.removeBook(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    library.addMember(new Member(mid, name));
                    break;

                case 4:
                    library.listMembers();
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int memid = sc.nextInt();

                    library.issueBook(bid, memid);
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int returnId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int returnMem = sc.nextInt();

                    library.returnBook(returnId, returnMem);
                    break;

                case 7:
                    library.listBooks();
                    break;

                case 8:
                    System.out.print("Enter title, author or category: ");
                    String keyword = sc.nextLine();

                    library.searchBooks(keyword);
                    break;

                case 9:
                    System.out.println("1. Sort by Title");
                    System.out.println("2. Sort by Price");
                    System.out.println("3. Sort by Author");

                    System.out.print("Enter choice: ");
                    library.sortBooks(sc.nextInt());
                    break;

                case 10:

                    System.out.println("\n===== REPORTS =====");

                    System.out.println("1. Books per Category");
                    System.out.println("2. Total Library Value");
                    System.out.println("3. Most Expensive Book");
                    System.out.println("4. Members with Issued Books");

                    System.out.print("Enter choice: ");
                    int report = sc.nextInt();

                    switch (report) {

                        case 1:
                            library.categoryReport();
                            break;

                        case 2:
                            library.totalValue();
                            break;

                        case 3:
                            library.expensiveBook();
                            break;

                        case 4:
                            library.issuedReport();
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }
                    break;

                case 11:
                    FileManager.exportReport(library);
                    break;

                case 12:
                    library.showCategories();
                    break;

                case 13:
                    library.showActivity();
                    break;

                case 0:
                    FileManager.saveLibrary(library);
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
