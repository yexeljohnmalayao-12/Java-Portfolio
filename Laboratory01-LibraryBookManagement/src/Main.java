import java.util.Scanner;

public class LibraryBookManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static String[] bookTitles = new String[5];
    static String[] bookStatus = new String[5];

    static int bookCount = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Campus Library System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book Status");
            System.out.println("3. Show All Books");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    updateBookStatus();
                    break;
                case 3:
                    showBooks();
                    break;
                case 4:
                    generateReport();
                    break;
                case 5:
                    System.out.println("Thank you for using the Library System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }

        } while (choice != 5);
    }

    public static void addBook() {
        if (bookCount >= 5) {
            System.out.println("Book limit reached. Cannot add more books.");
            return;
        }

        System.out.print("Enter book title: ");
        bookTitles[bookCount] = sc.nextLine();
        bookStatus[bookCount] = "Available";
        bookCount++;

        System.out.println("Book added successfully!");
    }

    public static void updateBookStatus() {
        if (bookCount == 0) {
            System.out.println("No books available to update.");
            return;
        }

        showBooks();

        System.out.print("Enter book number to update: ");
        int number = sc.nextInt();

        if (number < 1 || number > bookCount) {
            System.out.println("Invalid book number.");
            return;
        }

        int index = number - 1;

        if (bookStatus[index].equals("Available")) {
            bookStatus[index] = "Borrowed";
        } else {
            bookStatus[index] = "Available";
        }

        System.out.println("Book status updated successfully!");
    }

    public static void showBooks() {
        if (bookCount == 0) {
            System.out.println("No books registered.");
            return;
        }

        System.out.println("\n--- Book List ---");
        for (int i = 0; i < bookCount; i++) {
            System.out.println((i + 1) + ". " + bookTitles[i] + " - " + bookStatus[i]);
        }
    }

    public static void generateReport() {
        int available = 0;
        int borrowed = 0;

        for (int i = 0; i < bookCount; i++) {
            if (bookStatus[i].equals("Available")) {
                available++;
            } else {
                borrowed++;
            }
        }

        System.out.println("\n--- Library Report ---");
        System.out.println("Total books: " + bookCount);
        System.out.println("Available books: " + available);
        System.out.println("Borrowed books: " + borrowed);
    }
}
