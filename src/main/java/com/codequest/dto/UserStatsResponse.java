package com.codequest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserStatsResponse {

    private String username;

    private long totalProblems;
    private long solvedProblems;
    private long unsolvedProblems;

    private double completionPercentage;

    private long easySolved;
    private long mediumSolved;
    private long hardSolved;

    private long leetcodeSolved;
    private long gfgSolved;

    private List<NextProblemResponse> nextProblems;

}