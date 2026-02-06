package service.ServiceImpl;


import service.BookService;

import java.awt.print.Book;
import java.util.List;


public class BookServiceImpl implements BookService {


    @Override
    public Book saveBook(Long libraryId, Book book) {
        return null;
    }

    @Override
    public List<Book> getAllBooks(Long libraryId) {
        return List.of();
    }

    @Override
    public Book getAllBookById(Long libraryId, Long bookId) {
        return null;
    }

    @Override
    public String deleteBook(Long libraryId, Long bookId) {
        return "";
    }

    @Override
    public void clearBooksByLibraryId(Long libraryId) {

    }

    @Override
    public void saveBook(Long libId, models.Book book) {

    }
}
