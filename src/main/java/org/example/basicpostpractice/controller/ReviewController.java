package org.example.basicpostpractice.controller;

import lombok.RequiredArgsConstructor;
import org.example.basicpostpractice.dto.ReviewRequest;
import org.example.basicpostpractice.dto.ReviewResponse;
import org.example.basicpostpractice.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @PostMapping("/movies/{movieId}/reviews")
    public ResponseEntity<ReviewResponse> saveReview(
            @PathVariable Long movieId,
            @RequestBody ReviewRequest reviewRequest
    ) {
        return ResponseEntity.ok(reviewService.save(reviewRequest, movieId));
    }

    @GetMapping("/movies/{movieId}/reviews")
    public ResponseEntity<List<ReviewResponse>> getReviews(
            @PathVariable Long movieId
    ) {
        return ResponseEntity.ok(reviewService.findAllByMovieId(movieId));
    }

    //단건 조회
    @GetMapping("/movies/{movieId}/reviews/{reviewId}")
    public ResponseEntity<ReviewResponse> getReview(
            @PathVariable Long movieId,
            @PathVariable Long reviewId
    ) {
        return ResponseEntity.ok(reviewService.findById(movieId, reviewId));
    }

    //update(수정 기능)
    @PutMapping("/movies/{movieId}/reviews/{reviewId}")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long movieId,
            @PathVariable Long reviewId,
            @RequestBody ReviewRequest reviewRequest
    ) {
        return ResponseEntity.ok(reviewService.update(reviewRequest, movieId, reviewId));
    }
}
