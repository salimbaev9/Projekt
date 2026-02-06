package service.ServiceImpl;

import service.ReaderService;

import java.io.Reader;
import java.util.List;

public class  ReaderServiceImpl implements ReaderService {
    @Override
    public void saveReader(Reader reader) {

    }

    @Override
    public List<Reader> getAllReader() {
        return List.of();
    }

    @Override
    public Reader updateReader(Long id, Reader reader) {
        return null;
    }

    @Override
    public void assignReaderToLibrary(Long readerid, Long LibraryId) {

    }

    @Override
    public void updateReader(Long id, models.Reader reader) {

    }

    @Override
    public void saveReader(models.Reader reader) {

    }
}
