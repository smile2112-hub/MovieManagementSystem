package com.cdac;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.cdac.model.Movie;
import com.cdac.service.MovieService;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SpringDataJpaProject1Application {

	public static void main(String[] args) {
//		ApplicationContext context =   
				SpringApplication.run(SpringDataJpaProject1Application.class, args);
	    //MovieService service =   context.getBean(MovieService.class);
	    
	}
	
	@Bean
	CommandLineRunner loadData(MovieService service) {
		return args -> {
			List<Movie> moviesStock = List.of(
		    		new Movie(
		    				"Bahubali",
		    				"Action",
		    				9.5,
		    				LocalDate.of(2015, 6, 20)
		    				),
		    		new Movie(
		    				"RRR",
		    				"Action",
		    				9.7,
		    				LocalDate.of(2022, 7, 7)
		    				),
		    		new Movie(
		    				"Durandhar",
		    				"Action",
		    				9.5,
		    				LocalDate.of(2022, 10, 20)
		    				),
		    		new Movie(
		    				"Interstellar",
		    				"Sci-Fi",
		    				9.3,
		    				LocalDate.of(2013, 9, 19)
		    				),
		    		new Movie(
		    				"Avengers",
		    				"Action",
		    				9.5,
		    				LocalDate.of(2012, 6, 14)
		    				)
		    		);
		   List<Movie> savedList =  service.saveMovies(moviesStock);
//		    System.out.println("Saved List: "+savedList);
//		    
//		    System.out.println("Get all Movies: "+ service.getAllMovies());
//	 	    System.out.println("Get all Movies count: "+ service.getMovieCount());
//	 	    System.out.println("Get 3rd Movie: "+ service.getMovieById(3L));
//	 	    System.out.println("Get all Movies: "+ service.getMovieByName("Bahubali"));
//	 	    System.out.println("Get all Action Movies: "+ service.getMoviesByGenre("Action"));
//	 	    System.out.println("Get all high rated Movies: "+ service.getMoviesByRating(9.0));
//	 	    System.out.println("Get all high rated Movies: "+ service.getMoviesReleasedAfter(LocalDate.of(2010, 1, 1)));   
		};
	}

}
