package com.codequest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NextProblemResponse {

    private String platform;

    private String problemNo;

    private String title;

    private String difficulty;

}