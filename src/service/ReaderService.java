package service;


import java.io.Reader;
import java.util.List;

public interface ReaderService {
    void saveReader(Reader reader);

    List<Reader> getAllReader();

    Reader updateReader(Long id, Reader reader);

    void assignReaderToLibrary(Long readerid, Long LibraryId);

    void updateReader(Long id, models.Reader reader);

    void saveReader(models.Reader reader);
}