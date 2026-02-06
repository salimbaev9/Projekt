package service.ServiceImpl;

import models.Library;
import service.LibraryService;

import java.util.List;

public class LibraryServiceImpl implements LibraryService {
    @Override
    public List<Library> saveLibrary(List<Library> libraries) {
        return List.of();
    }

    @Override
    public List<Library> getAllLibrares() {
        return List.of();
    }

    @Override
    public Library updateLibraryById(Long id) {
        return null;
    }

    @Override
    public Library updatelibrary(Long id, Library library) {
        return null;
    }

    @Override
    public String deleteLibrary(Long id) {
        return "";
    }

    @Override
    public void updateLibrary(Long id, Library library) {

    }

    @Override
    public void getAllLibraries() {

    }
}
