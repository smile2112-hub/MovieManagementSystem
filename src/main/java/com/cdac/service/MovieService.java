package com.cdac.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.cdac.exceptions.DuplicateMovieException;
import com.cdac.exceptions.InvalidRatingException;
import com.cdac.exceptions.MovieNotFoundException;
import com.cdac.model.Movie;
import com.cdac.repository.MovieRepository;

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository repo;
	
	public Movie saveMovie(Movie movie) {
		Optional<Movie> existing = repo.findByMovieName(movie.getMovieName());
		if(existing.isPresent()) {
			throw new DuplicateMovieException("Movie Already Exists");
		}
		
		if(movie.getMovieRating() <0 || movie.getMovieRating() > 10) {
			throw new InvalidRatingException("Rating should be between 0 and 10");
		}
		
		return repo.save(movie);
	}
	
	public List<Movie> getAllMovies(){
		return repo.findAll();
	}
	
	public Movie getMovieById(Long id){
		return repo.findById(id).orElseThrow(() ->
				new MovieNotFoundException("Movie with id "+id+" does not exists")
				);
	}
	
	public Movie getMovieByName(String movie){
		return repo.findByMovieName(movie).orElse(null);
	}
	
	public List<Movie> getMoviesByGenre(String movie){
		return repo.findByGenre(movie);
	}
	
	public List<Movie> getMoviesByRating(Double rating){
		return repo.findByMovieRatingGreaterThan(rating);
	}
	
	public List<Movie> getMoviesReleasedAfter(LocalDate date){
		return repo.findByReleaseDateAfter(date);
	}
	
	public void deleteMovie(Long id){
		repo.deleteById(id);
	}
	
	public long getMovieCount() {
		return repo.count();
	}
	
	public List<Movie> saveMovies(List<Movie> movies){
		return repo.saveAll(movies);
	}
	
	public List<Movie> getMoviesByGenreWithRatingSorted(String genre){
		return repo.findMoviesByGenreWithRatingSorted(genre);
	}
	
	public List<Movie> getMoviesBasedonKeyword(String keyword){
		return repo.searchMoviesBasedOnKeyword(keyword);
	}
	
	public Double findAverageRatingOfAllMovies(){
		return repo.getAverageRatingOfAllMovies();
	}
	
//	select * from movies limit 0,3;
//	//10 -> 1,2,3,4,5,6,7,8,9,10
//	
//	//0->3 -> 1,2,3
//	//1->3 -> 4,5,6
//	//2->5 -> 7,8,9,10
	
	 //paging
	 public Page<Movie> getMoviesByPage(int pageNo, int pageSize){
	 Pageable page	=PageRequest.of(pageNo, pageSize);
	 return repo.findAll(page);	
	 }
	 
	 //only sorting
	 public List<Movie> getMoviesSortedByRatingDesc(){
		 
		 return repo.findAll(
				 Sort.by(
						 Sort.Direction.DESC,
						 "movieRating"
						)
				 );
				 
	 }
	 
	 //sorting with paging
     public Page<Movie> getMoviesSortedByRatingDescAlongWithPaging(
    		 int pageNo,
    		 int pageSize
    		 ){ 
    	 Pageable pageable =	 PageRequest.of(pageNo, pageSize,
    			 Sort.by("movieRating").descending());	
		 return repo.findAll(
				   pageable
				 );		 
	 }
     
     //update whole resource
     public Movie updateMovie(Long id,Movie movie) {
    	Movie existing= repo.findById(id)
    			.orElseThrow(()->new RuntimeException("Movie not found!!!"));
    	existing.setMovieName(movie.getMovieName());
    	existing.setGenre(movie.getGenre());
    	existing.setMovieRating(movie.getMovieRating());
    	existing.setReleaseDate(movie.getReleaseDate());
    	
    	return repo.save(existing);
    	
     }
     
     //update only rating -> Patch
     public Movie updateMovieRating(Long id,Double rating) {
     	Movie existing= repo.findById(id)
     			.orElseThrow(()->new RuntimeException("Movie not found!!!"));
     	
     	existing.setMovieRating(rating);
     	return repo.save(existing);
     	
      }
	
	
	
}
