package com.emailgen.email_gen.DTOs.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Candidates {
    private ResponseContent content;
    private String finishReason;
    private Double avgLogprobs;
}
