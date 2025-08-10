package org.example.basicpostpractice.repository;

import org.example.basicpostpractice.entity.Movie;
import org.example.basicpostpractice.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findAllByMovie(Movie movie);

    Optional<Review> findByIdAndMovieId(Long movieId, Long reviewId);
}
