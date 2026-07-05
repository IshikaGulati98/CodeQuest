package com.codequest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProblem {

    private String platform;

    private String problemNo;

    private String title;

    private String difficulty;

    private String topic;

    private String status;

}