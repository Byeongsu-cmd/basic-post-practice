package org.example.basicpostpractice.controller;

import lombok.RequiredArgsConstructor;
import org.example.basicpostpractice.dto.MovieRequest;
import org.example.basicpostpractice.dto.MovieResponse;
import org.example.basicpostpractice.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    // 등록
    @PostMapping("/movies")
    public ResponseEntity<MovieResponse> saveMovie(
            @RequestBody MovieRequest  movieRequest
            ){
        return ResponseEntity.ok(movieService.save(movieRequest));
    }

    // 전체 조회
    @GetMapping("/movies")
    public ResponseEntity<List<MovieResponse>> getMovies(){
        return ResponseEntity.ok(movieService.findAll());
    }

    //단건 조회
    @GetMapping("/movies/{movieId}")
    public ResponseEntity<MovieResponse> getMovie(
            @PathVariable Long movieId
    ){
        return ResponseEntity.ok(movieService.findById(movieId));
    }

    //update(수정 기능)
    @PutMapping("/movies/{movieId}")
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long movieId,
            @RequestBody MovieRequest movieRequest
    ){
        return ResponseEntity.ok(movieService.update(movieId, movieRequest));
    }
}
