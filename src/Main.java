import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        // Adaugam cateva carti
        library.addBook(new Book(1, "The Little Prince", "Antoine de Saint-Exupery", 1943));
        library.addBook(new Book(2, "Harry Potter", "J.K. Rowling", 1997));
        library.addBook(new Book(3, "Atomic Habits", "James Clear", 2018));

        // Adaugam membri
        library.addMember(new Member(1, "Ana", "ana@gmail.com"));
        library.addMember(new Member(2, "Maria", "maria@gmail.com"));

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display all books");
            System.out.println("2. Add a book");
            System.out.println("3. Remove a book");
            System.out.println("4. Find a book");
            System.out.println("5. Update a book");
            System.out.println("6. Add a member");
            System.out.println("7. Borrow a book");
            System.out.println("8. Return a book");
            System.out.println("9. Display borrowed books");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    library.displayAllBooks();
                    break;

                case 2:
                    System.out.print("Enter book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter publication year: ");
                    int year = scanner.nextInt();

                    library.addBook(new Book(bookId, title, author, year));
                    break;

                case 3:
                    System.out.print("Enter book ID to remove: ");
                    int removeId = scanner.nextInt();

                    library.removeBook(removeId);
                    break;

                case 4:
                    System.out.print("Enter book ID: ");
                    int findId = scanner.nextInt();

                    Book foundBook = library.findBooksById(findId);

                    if (foundBook != null) {
                        System.out.println(foundBook);
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter book ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter new title: ");
                    String newTitle = scanner.nextLine();

                    System.out.print("Enter new author: ");
                    String newAuthor = scanner.nextLine();

                    library.updateBook(updateId, newTitle, newAuthor);
                    break;

                case 6:
                    System.out.print("Enter member ID: ");
                    int memberId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter member name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter member email: ");
                    String email = scanner.nextLine();

                    library.addMember(new Member(memberId, name, email));
                    break;

                case 7:
                    System.out.print("Enter book ID: ");
                    int borrowBookId = scanner.nextInt();

                    System.out.print("Enter member ID: ");
                    int borrowMemberId = scanner.nextInt();

                    library.borrowBook(borrowBookId, borrowMemberId);
                    break;

                case 8:
                    System.out.print("Enter book ID: ");
                    int returnBookId = scanner.nextInt();

                    System.out.print("Enter member ID: ");
                    int returnMemberId = scanner.nextInt();

                    library.returnBook(returnBookId, returnMemberId);
                    break;

                case 9:
                    System.out.print("Enter member ID: ");
                    int displayMemberId = scanner.nextInt();

                    Member member = library.findMemberById(displayMemberId);

                    if (member != null) {
                        member.displayBorrowedBooks();
                    } else {
                        System.out.println("Member not found!");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 0);

        scanner.close();
    }
}
