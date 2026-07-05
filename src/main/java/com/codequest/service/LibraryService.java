package com.codequest.service;

import com.codequest.model.Problem;
import com.codequest.repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository) {
        this.repository = repository;
    }

    // Search by title
    public List<Problem> searchByTitle(String title) {

        return repository.findByTitleContainingIgnoreCase(title);

    }

    // Filter by topic
    public List<Problem> searchByTopic(String topic) {

        return repository.findByTopicIgnoreCase(topic);

    }

    // Filter by difficulty
    public List<Problem> searchByDifficulty(String difficulty) {

        return repository.findByDifficultyIgnoreCase(difficulty);

    }

    // Get one problem
    public Problem getProblem(String platform, String problemNo) {

        return repository
                .findByPlatformIgnoreCaseAndProblemNo(platform, problemNo)
                .orElse(null);

    }

}