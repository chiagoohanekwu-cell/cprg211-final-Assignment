package app;

import service.BookDAO;
import model.Book;
import exception.InvalidInputException;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        while (true) {
            System.out.println("\n========================");
            System.out.println("     LIBRARY SYSTEM     ");
            System.out.println("========================");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid menu input.");
                continue;
            }

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter author: ");
                        String author = scanner.nextLine();

                        if (title.isEmpty() || author.isEmpty()) {
                            throw new InvalidInputException("Fields cannot be empty.");
                        }

                        dao.addBook(new Book(0, title, author, true));

                    } catch (InvalidInputException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;

                case 2:
                    List<Book> books = dao.getAllBooks();

                    if (books.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        for (Book b : books) {
                            System.out.println(
                                    b.getId() + " | " +
                                    b.getTitle() + " | " +
                                    b.getAuthor() + " | Available: " +
                                    b.isAvailable()
                            );
                        }
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter Book ID to update: ");
                        int updateId = Integer.parseInt(scanner.nextLine());

                        System.out.print("New title: ");
                        String newTitle = scanner.nextLine();

                        System.out.print("New author: ");
                        String newAuthor = scanner.nextLine();

                        if (newTitle.isEmpty() || newAuthor.isEmpty()) {
                            throw new InvalidInputException("Fields cannot be empty.");
                        }

                        dao.updateBook(updateId, newTitle, newAuthor);

                    } catch (InvalidInputException e) {
                        System.out.println("❌ " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("❌ Invalid input.");
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Enter Book ID to delete: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());

                        dao.deleteBook(deleteId);

                    } catch (Exception e) {
                        System.out.println("❌ Invalid input.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("❌ Invalid option.");
            }
        }
    }
}