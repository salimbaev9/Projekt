package service;


import java.awt.print.Book;
import java.util.List;

public interface BookService {
    Book saveBook(Long libraryId, Book book);

    List<Book> getAllBooks(Long libraryId);

    Book getAllBookById(Long libraryId, Long bookId);

    String deleteBook(Long libraryId,Long bookId);
    void clearBooksByLibraryId(Long libraryId);
    void saveBook(Long libId,models.Book book);

}