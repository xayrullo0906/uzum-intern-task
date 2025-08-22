package library;

import library.entity.Book;
import library.entity.Library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add book");
            System.out.println("2. Show all books");
            System.out.println("3. Find book by ID");
            System.out.println("4. Remove book by ID");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    library.addBook(title, author);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    library.getAllBooks();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int searchId = sc.nextInt();
                    Book book = library.getBookById(searchId);
                    if (book != null) {
                        System.out.println(book);
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    if (library.removeBook(removeId)) {
                        System.out.println("Book removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.println("Program finished!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}


