package com.cdac.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cdac.model.Movie;

@Repository  //optional because anyways your spring data jpa
public interface MovieRepository extends JpaRepository<Movie,Long> {
      Optional<Movie> findByMovieName(String movieName);
      
      List<Movie> findByGenre(String genre);
      
      @Query("""  
      		  select m 
      		  from Movie m 
      		  where m.genre=:genre
      		  order by m.movieRating desc
      	     """)
      List<Movie> findMoviesByGenreWithRatingSorted(@Param("genre") String genre);
      
      @Query("""  
      		  select m from Movie m where m.movieName 
      		  like %:keyword%
      	     """)
      List<Movie> searchMoviesBasedOnKeyword(@Param("keyword") String keyword);
      
      @Query(value = """  
      		  select avg(movieRating) from movie
      	     """, nativeQuery = true)
      Double getAverageRatingOfAllMovies();
      
      
      List<Movie> findByMovieRatingGreaterThan(Double rating);
       
      List<Movie> findByReleaseDateAfter(LocalDate date);
      
      
      
      
}
