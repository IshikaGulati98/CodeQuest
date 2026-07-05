package com.codequest.controller;

import com.codequest.model.Problem;
import com.codequest.service.LibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    // Search by title
    @GetMapping("/search")
    public ResponseEntity<List<Problem>> searchByTitle(
            @RequestParam String title) {

        return ResponseEntity.ok(
                service.searchByTitle(title)
        );

    }

    // Filter by topic
    @GetMapping("/topic/{topic}")
    public ResponseEntity<List<Problem>> searchByTopic(
            @PathVariable String topic) {

        return ResponseEntity.ok(
                service.searchByTopic(topic)
        );

    }

    // Filter by difficulty
    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<Problem>> searchByDifficulty(
            @PathVariable String difficulty) {

        return ResponseEntity.ok(
                service.searchByDifficulty(difficulty)
        );

    }

    // Get problem using platform + problem number
    @GetMapping("/problem")
    public ResponseEntity<?> getProblem(

            @RequestParam String platform,
            @RequestParam String number) {

        Problem problem =
                service.getProblem(platform, number);

        if (problem == null) {

            return ResponseEntity
                    .badRequest()
                    .body("Problem not found");

        }

        return ResponseEntity.ok(problem);

    }

}