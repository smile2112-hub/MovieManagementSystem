package com.cdac.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.model.Movie;
import com.cdac.service.MovieService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/movies")
public class MovieController {
	
	//@Autowired
	private MovieService service;

	
	public MovieController(MovieService service) {
		super();
		this.service = service;
	}


	@GetMapping("/welcome")
	public ResponseEntity<String> getWelcome() {
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("Company", "CDAC")
				.body("Welcome!!!!");
	}
	
	
	@GetMapping
	public ResponseEntity<List<Movie>> getAllMovies(){
		return ResponseEntity.ok(service.getAllMovies());	
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Movie> getMovieById(
			@Min(value=1,
			     message = "Id must be positive"
					)
			@PathVariable Long id){
		return ResponseEntity.ok(service.getMovieById(id));	
	}
	
	@PostMapping
	public ResponseEntity<Movie> saveMovie(@Valid @RequestBody Movie m){
		Movie saved = service.saveMovie(m);
		return  ResponseEntity.status(HttpStatus.CREATED)
				.body(saved);	
	}
	
	///movies?id=4;
	@DeleteMapping
	public ResponseEntity<String> deleteMovie(@Min(value=1,
		     message = "Id must be positive"
				)
	       @RequestParam Long id){
		
		Movie m = service.getMovieById(id);
		if(m!= null) {
			service.deleteMovie(id);
			return  ResponseEntity.status(HttpStatus.OK)
					.body("Movie Deleted");	
		}
		return  ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body("Movie Not Found");	
	}
	
	//@PutMapping : Whole resource update(Entire Movie) 
	
	@PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@Min(value=1,
		     message = "Id must be positive"
				)
    @PathVariable Long id, @Valid @RequestBody Movie movie){
		
		return  ResponseEntity.status(HttpStatus.OK)
				.body(service.updateMovie(id,movie));	
	}
	
	
	//@PatchMapping : Partial Update
	
	
	@PatchMapping("/{id}/rating")
    public ResponseEntity<Movie> updateMovieRating(@Min(value=1,
		     message = "Id must be positive"
				)
    @PathVariable Long id, @Valid @RequestBody Movie movie){
		
		return  ResponseEntity.status(HttpStatus.OK)
				.body(service.updateMovieRating(id,movie.getMovieRating()));	
	}
	
	@GetMapping("/page")
	public ResponseEntity<Page<Movie>> getMoviesOverPage(@RequestParam int pageNo, 
			@RequestParam int pageSize){
		return  ResponseEntity.status(HttpStatus.OK)
				.body(service.getMoviesByPage(pageNo, pageSize));	
	}
	
	@GetMapping("/sort-page")
	public ResponseEntity<Page<Movie>> getMoviesOverPageSorted(@RequestParam int pageNo, 
			@RequestParam int pageSize){
		return  ResponseEntity.status(HttpStatus.OK)
				.body(service.getMoviesSortedByRatingDescAlongWithPaging(pageNo, pageSize));	
	}
	
	
	@GetMapping("/search")
	public ResponseEntity<List<Movie>> searchMovies(@RequestParam String keyword){
		return  ResponseEntity.status(HttpStatus.OK)
				.body(service.getMoviesBasedonKeyword(keyword));	
	}	

}
