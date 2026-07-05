package com.codequest.repository;

import com.codequest.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibraryRepository extends JpaRepository<Problem, Integer> {

    // Search by title
    List<Problem> findByTitleContainingIgnoreCase(String title);

    // Filter by topic
    List<Problem> findByTopicIgnoreCase(String topic);

    // Filter by difficulty
    List<Problem> findByDifficultyIgnoreCase(String difficulty);

    // Get a specific problem using platform + problem number
    Optional<Problem> findByPlatformIgnoreCaseAndProblemNo(
            String platform,
            String problemNo
    );

}