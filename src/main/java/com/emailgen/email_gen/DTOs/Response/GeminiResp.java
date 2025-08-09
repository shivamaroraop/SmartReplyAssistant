package com.emailgen.email_gen.DTOs.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GeminiResp {
private List<Candidates> candidates;
private UsageMetadata usageMetadata;
private String modelVersion;
private String responseId;
}
