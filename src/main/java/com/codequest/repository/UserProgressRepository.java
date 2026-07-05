package com.codequest.repository;

import com.codequest.model.Problem;
import com.codequest.model.User;
import com.codequest.model.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserProgressRepository extends JpaRepository<UserProgress, Integer> {

    // Check if a problem is already added by the user
    Optional<UserProgress> findByUserAndProblem(
            User user,
            Problem problem
    );

    // Get all problems added by a user
    List<UserProgress> findByUser(User user);

    // Get all problems of a user with a specific status
    List<UserProgress> findByUserAndStatus(
            User user,
            String status
    );

    // Count total problems added by a user
    long countByUser(User user);

    // Count solved/unsolved problems
    long countByUserAndStatus(
            User user,
            String status
    );
    // Count solved Easy problems
    long countByUserAndStatusAndProblem_Difficulty(
            User user,
            String status,
            String difficulty
    );

    // Count solved problems from a platform
    long countByUserAndStatusAndProblem_Platform(
            User user,
            String status,
            String platform
    );

    // Get next unsolved problems
    List<UserProgress> findTop3ByUserAndStatusOrderByProblem_DifficultyAscProblem_ProblemNoAsc(
            User user,
            String status
    );

}