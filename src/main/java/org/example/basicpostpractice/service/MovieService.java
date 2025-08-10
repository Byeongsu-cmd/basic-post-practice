package org.example.basicpostpractice.service;

import lombok.RequiredArgsConstructor;
import org.example.basicpostpractice.dto.MovieRequest;
import org.example.basicpostpractice.dto.MovieResponse;
import org.example.basicpostpractice.entity.Movie;
import org.example.basicpostpractice.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    @Transactional
    public MovieResponse save(MovieRequest movieRequest) {
        Movie movie = new Movie(movieRequest.getTitle());
        Movie savedMovie = movieRepository.save(movie);
        return new MovieResponse(
                savedMovie.getId(),
                savedMovie.getTitle()
        );
    }

    @Transactional(readOnly = true)
    public List<MovieResponse> findAll() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getTitle()
                )).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse findById(Long id) { //단건 조회
        Movie movie = movieRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("아이디가 존재하지 않습니다.")
        );
        return new MovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }

    @Transactional
    public MovieResponse update(Long id, MovieRequest movieRequest) { // 수정
        Movie movie = movieRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("아이디가 존재하지 않습니다.")
        );
        movie.updateMovie(movieRequest.getTitle());
        return new MovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }
}
