package service;

import model.Problem;
import repository.LibraryRepository;

public class LibraryService {

    private final LibraryRepository repository;

    public LibraryService() {
        repository = new LibraryRepository();
    }

    public Problem searchProblem(String platform, String title) {
        return repository.findProblem(platform, title);
    }
    public Problem findProblem(String platform, String title) {

        return repository.findProblem(platform, title);
}}