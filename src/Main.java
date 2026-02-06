import enums.Gender;
import enums.Genre;
import models.Book;
import models.Library;
import models.Reader;
import service.BookService;
import service.LibraryService;
import service.ReaderService;
import service.ServiceImpl.BookServiceImpl;
import service.ServiceImpl.LibraryServiceImpl;
import service.ServiceImpl.ReaderServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LibraryService libraryService = new LibraryServiceImpl();
        BookService bookService = new BookServiceImpl();
        ReaderService readerService = new ReaderServiceImpl();

        while (true) {
            System.out.println("""
                     1: Add Library
                     2: Show All Libraries
                     3: Update Library
                     4: Delete Library
                     5: Add Book to Library
                     6: Delete Book from Library
                     7: Show Books by Library
                     8: Add Reader
                     9: Update Reader
                     10: Assign Reader to Library
                     0: Exit
                    """);

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1: {
                    System.out.print("Library ID: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Library name: ");
                    String name = scanner.nextLine();
                    System.out.print("Library address: ");
                    String address = scanner.nextLine();

                    List<Library> libraries = new ArrayList<>();
                    libraries.add(new Library(id, name, address));

                    libraryService.saveLibrary(libraries);
                    System.out.println("Library added");
                }

                case 2: {
                    libraryService.getAllLibraries();
                    System.out.println();
                    break;
                }

                case 3: {
                    System.out.print("Library ID: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("New name: ");
                    String name = scanner.nextLine();
                    System.out.print("New address: ");
                    String address = scanner.nextLine();

                    libraryService.updateLibrary(id, new Library(id, name, address));
                }

                case 4: {
                    System.out.print("Library ID: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(libraryService.deleteLibrary(id));
                }

                case 5: {
                    System.out.print("Library ID: ");
                    Long libId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Book ID: ");
                    Long bookId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Book name: ");
                    String name = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();

                    bookService.saveBook(libId, new Book(bookId, name, author, Genre.FANTASE));
                }

                case 6: {
                    System.out.print("Library ID: ");
                    Long libId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Book ID: ");
                    Long bookId = scanner.nextLong();
                    scanner.nextLine();

                    bookService.deleteBook(libId, bookId);
                }

                case 7: {
                    System.out.print("Library ID: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();

                    List<java.awt.print.Book> books = bookService.getAllBooks(id);
                    if (books != null) books.forEach(System.out::println);
                }

                case 8: {
                    System.out.print("Reader ID: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Full name: ");
                    String name = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();

                    readerService.saveReader(new Reader(id, name, email, phone, Gender.MALE));
                }

                case 9: {
                    System.out.print("Reader ID: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("New name: ");
                    String name = scanner.nextLine();
                    System.out.print("New email: ");
                    String email = scanner.nextLine();
                    System.out.print("New phone: ");
                    String phone = scanner.nextLine();

                    readerService.updateReader(id, new Reader(id, name, email, phone, Gender.MALE));
                }

                case 10: {
                    System.out.print("Reader ID: ");
                    Long readerId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Library ID: ");
                    Long libraryId = scanner.nextLong();
                    scanner.nextLine();

                    readerService.assignReaderToLibrary(readerId, libraryId);
                }

                case 0:
                    System.exit(0);
            }
        }
    }
}
