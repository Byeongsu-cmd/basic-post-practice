package org.example.basicpostpractice.dto;

import lombok.Getter;

@Getter
public class ReviewRequest {
    private Long movieId;
    private String content;
}
