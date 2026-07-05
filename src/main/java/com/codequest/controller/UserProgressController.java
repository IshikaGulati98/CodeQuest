package com.codequest.controller;

import com.codequest.dto.AddProblemRequest;
import com.codequest.security.JwtService;
import com.codequest.service.UserProgressService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/progress")
public class UserProgressController {

    private final UserProgressService service;
    private final JwtService jwtService;

    public UserProgressController(UserProgressService service,
                                  JwtService jwtService) {

        this.service = service;
        this.jwtService = jwtService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addProblem(

            @RequestBody AddProblemRequest request,

            HttpServletRequest httpRequest
    ) {

        String header = httpRequest.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {

            return ResponseEntity
                    .badRequest()
                    .body("Token Missing");

        }

        String token = header.substring(7);

        String email = jwtService.extractEmail(token);

        String response = service.addProblem(email, request);

        return ResponseEntity.ok(response);

    }
    @GetMapping("/all")
    public ResponseEntity<?> getAllProblems(HttpServletRequest request) {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("Token Missing");
        }

        String token = header.substring(7);

        String email = jwtService.extractEmail(token);

        return ResponseEntity.ok(service.getAllProblems(email));

    }

    @GetMapping("/solved")
    public ResponseEntity<?> getSolvedProblems(HttpServletRequest request) {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("Token Missing");
        }

        String token = header.substring(7);

        String email = jwtService.extractEmail(token);

        return ResponseEntity.ok(service.getSolvedProblems(email));

    }

    @PutMapping("/solve")
    public ResponseEntity<String> markSolved(

            @RequestBody AddProblemRequest request,
            HttpServletRequest httpRequest
    ) {

        String header = httpRequest.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("Token Missing");
        }

        String token = header.substring(7);

        String email = jwtService.extractEmail(token);

        return ResponseEntity.ok(
                service.markSolved(email, request)
        );

    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStats(HttpServletRequest request) {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("Token Missing");
        }

        String token = header.substring(7);

        String email = jwtService.extractEmail(token);

        return ResponseEntity.ok(
                service.getStats(email)
        );

    }

}