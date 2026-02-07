package com.bryan.BloggingPlatformAPI.model.dto;

import jakarta.validation.constraints.Size;

public record UpdatePostDto(

        @Size(max = 255)
        String title,

        String content,

        @Size(max = 255)
        String category,

        String[] tags
) {}
