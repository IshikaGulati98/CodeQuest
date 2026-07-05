package com.codequest.service;

import com.codequest.dto.AddProblemRequest;
import com.codequest.model.Problem;
import com.codequest.model.User;
import com.codequest.model.UserProgress;
import com.codequest.repository.LibraryRepository;
import com.codequest.repository.UserProgressRepository;
import com.codequest.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import com.codequest.dto.UserProblem;
import java.util.stream.Collectors;

import com.codequest.dto.UserStatsResponse;
import com.codequest.model.User;
import com.codequest.dto.NextProblemResponse;
import java.util.List;




@Service
public class UserProgressService {

    private final UserProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final LibraryRepository libraryRepository;

    public UserProgressService(
            UserProgressRepository progressRepository,
            UserRepository userRepository,
            LibraryRepository libraryRepository) {

        this.progressRepository = progressRepository;
        this.userRepository = userRepository;
        this.libraryRepository = libraryRepository;
    }

    public String addProblem(String email, AddProblemRequest request) {

        // Find logged-in user
        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return "User not found";
        }

        // Find problem in library
        Problem problem = libraryRepository
                .findByPlatformIgnoreCaseAndProblemNo(
                        request.getPlatform(),
                        request.getProblemNo()
                )
                .orElse(null);

        if (problem == null) {
            return "Problem not found";
        }

        // Check duplicate
        if (progressRepository
                .findByUserAndProblem(user, problem)
                .isPresent()) {

            return "Problem already exists in your list";
        }

        // Create new progress
        UserProgress progress = new UserProgress();

        progress.setUser(user);
        progress.setProblem(problem);
        progress.setStatus("Unsolved");
        progress.setDateSolved(null);

        progressRepository.save(progress);

        return "Problem added successfully";
    }
    public List<UserProblem> getAllProblems(String email) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return Collections.emptyList();
        }

        return progressRepository.findByUser(user)
                .stream()
                .map(progress -> new UserProblem(
                        progress.getProblem().getPlatform(),
                        progress.getProblem().getProblemNo(),
                        progress.getProblem().getTitle(),
                        progress.getProblem().getDifficulty(),
                        progress.getProblem().getTopic(),
                        progress.getStatus()
                ))
                .collect(Collectors.toList());
    }
    public List<UserProblem> getSolvedProblems(String email) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return Collections.emptyList();
        }

        return progressRepository.findByUserAndStatus(user, "Solved")
                .stream()
                .map(progress -> new UserProblem(
                        progress.getProblem().getPlatform(),
                        progress.getProblem().getProblemNo(),
                        progress.getProblem().getTitle(),
                        progress.getProblem().getDifficulty(),
                        progress.getProblem().getTopic(),
                        progress.getStatus()
                ))
                .collect(Collectors.toList());
    }
    public String markSolved(String email, AddProblemRequest request) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return "User not found";
        }

        Problem problem = libraryRepository
                .findByPlatformIgnoreCaseAndProblemNo(
                        request.getPlatform(),
                        request.getProblemNo()
                )
                .orElse(null);

        if (problem == null) {
            return "Problem not found";
        }

        UserProgress progress = progressRepository
                .findByUserAndProblem(user, problem)
                .orElse(null);

        if (progress == null) {
            return "Problem not added to your list";
        }

        if ("Solved".equals(progress.getStatus())) {
            return "Problem already marked as solved";
        }

        progress.setStatus("Solved");
        progress.setDateSolved(Date.valueOf(LocalDate.now()));

        progressRepository.save(progress);

        return "Problem marked as solved";
    }
    public UserStatsResponse getStats(String email) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null)
            return null;

        long total = progressRepository.countByUser(user);

        long solved = progressRepository.countByUserAndStatus(user, "Solved");

        long unsolved = total - solved;

        double completionPercentage = 0;

        if (total != 0) {
            completionPercentage = (solved * 100.0) / total;
        }

        long easySolved = progressRepository
                .countByUserAndStatusAndProblem_Difficulty(
                        user,
                        "Solved",
                        "Easy"
                );

        long mediumSolved = progressRepository
                .countByUserAndStatusAndProblem_Difficulty(
                        user,
                        "Solved",
                        "Medium"
                );

        long hardSolved = progressRepository
                .countByUserAndStatusAndProblem_Difficulty(
                        user,
                        "Solved",
                        "Hard"
                );

        long leetcodeSolved = progressRepository
                .countByUserAndStatusAndProblem_Platform(
                        user,
                        "Solved",
                        "LeetCode"
                );

        long gfgSolved = progressRepository
                .countByUserAndStatusAndProblem_Platform(
                        user,
                        "Solved",
                        "GeeksForGeeks"
                );

        List<UserProgress> next = progressRepository
                .findTop3ByUserAndStatusOrderByProblem_DifficultyAscProblem_ProblemNoAsc(
                        user,
                        "Unsolved"
                );

        List<NextProblemResponse> nextProblems = next.stream()
                .map(progress -> new NextProblemResponse(
                        progress.getProblem().getPlatform(),
                        progress.getProblem().getProblemNo(),
                        progress.getProblem().getTitle(),
                        progress.getProblem().getDifficulty()
                ))
                .toList();

        return new UserStatsResponse(
                user.getUsername(),
                total,
                solved,
                unsolved,
                completionPercentage,
                easySolved,
                mediumSolved,
                hardSolved,
                leetcodeSolved,
                gfgSolved,
                nextProblems
        );

    }


}