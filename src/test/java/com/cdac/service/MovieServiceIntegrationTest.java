package com.cdac.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.cdac.model.Movie;

@SpringBootTest
public class MovieServiceIntegrationTest {
	
	@Autowired
	private MovieService service;
	
	@Test
	void testSaveMovie() {
		Movie m = new Movie(
				"Blast",
				"Action",
				9.5,
				LocalDate.of(2026, 5, 20)
				);
		
		
		//assertEquals("Blast", service.saveMovie(m).getMovieName());
		assertNotNull(service.saveMovie(m).getMovieId());
	}
	
	

}
