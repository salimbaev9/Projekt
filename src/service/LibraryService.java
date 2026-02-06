package service;

import models.Library;

import java.util.List;

public interface LibraryService {
List<Library> saveLibrary(List<Library> libraries);
List<Library> getAllLibrares();
Library updateLibraryById(Long id);
Library updatelibrary(Long id,Library library);
String deleteLibrary(Long id );
void updateLibrary(Long id,Library library);

    void getAllLibraries();
}