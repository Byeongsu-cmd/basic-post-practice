package org.example.basicpostpractice.repository;

import org.example.basicpostpractice.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
