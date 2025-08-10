package org.example.basicpostpractice.service;

import lombok.RequiredArgsConstructor;
import org.example.basicpostpractice.dto.ReviewRequest;
import org.example.basicpostpractice.dto.ReviewResponse;
import org.example.basicpostpractice.entity.Movie;
import org.example.basicpostpractice.entity.Review;
import org.example.basicpostpractice.repository.MovieRepository;
import org.example.basicpostpractice.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;

    @Transactional
    public ReviewResponse save(ReviewRequest reviewRequest, Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new IllegalArgumentException("그런 영화는 없습니다.")
        );
        Review review = new Review(
                reviewRequest.getContent(),
                movie
        );
        Review savedReview = reviewRepository.save(review);
        return new ReviewResponse(
                savedReview.getId(),
                savedReview.getContent()
        );
    }

    @Transactional(readOnly = true)
    public List<ReviewResponse> findAllByMovieId(Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new IllegalArgumentException("그런 영화는 없습니다.")
        );

        List<Review> movies = reviewRepository.findAllByMovie(movie);
        List<ReviewResponse> reviewResponses = new ArrayList<>();
        for (Review review : movies) {
            reviewResponses.add(new ReviewResponse(
                    review.getId(),
                    review.getContent()
            ));
        }
        return reviewResponses;
    }

    @Transactional(readOnly = true)
    public ReviewResponse findById(Long movieId, Long reviewId) {
        Review review = reviewRepository.findByIdAndMovieId(movieId, reviewId).orElseThrow(
                () -> new IllegalArgumentException("그런 리뷰는 없습니다.")
        );
        return new ReviewResponse(
                review.getId(),
                review.getContent()
        );
    }

    @Transactional
    public ReviewResponse update(ReviewRequest reviewRequest, Long movieId, Long reviewId) {
        Review review = reviewRepository.findByIdAndMovieId(movieId, reviewId).orElseThrow(
                () -> new IllegalArgumentException("그런 리뷰는 없습니다.")
        );
        review.reviewUpdate(reviewRequest.getContent(), review.getMovie());
        return new ReviewResponse(
                review.getId(),
                review.getContent()
        );
    }
}
