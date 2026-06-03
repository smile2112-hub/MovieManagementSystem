package com.cdac.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import com.cdac.exceptions.MovieNotFoundException;
import com.cdac.model.Movie;
import com.cdac.repository.MovieRepository;

@ExtendWith(MockitoExtension.class)
public class MockMovieServiceTest {

	@Mock
	private MovieRepository repo; //fake repo
	
	@InjectMocks
	private MovieService service;
	
	@Test
	void testGetMovieById() {
		Movie m = new Movie(
				"Bahubali",
				"Action",
				9.5,
				LocalDate.of(2015, 6, 20)
				);
		Mockito.when(repo.findById(1L))
		.thenReturn(Optional.of(m));
		
		Movie result = service.getMovieById(1L);
		
		assertEquals("Bahubali", result.getMovieName());
	}
	
	@Test
	void testMovieNotFound() {
		Mockito.when(repo.findById(1000L))
		.thenReturn(Optional.empty());
		
		assertThrows(
				MovieNotFoundException.class,
				() -> service.getMovieById(1000L)
				);
	}
	
	@Test
	void testSaveMovie() {
		Movie m = new Movie(
				"Bahubali",
				"Action",
				9.5,
				LocalDate.of(2015, 6, 20)
				);
		
		when(repo.save(m)).thenReturn(m);
		
		assertEquals("Bahubali", service.saveMovie(m).getMovieName());
	}
	
	

	
}
