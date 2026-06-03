package com.cdac.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.time.LocalDate;

import com.cdac.model.Movie;
import com.cdac.service.MovieService;
import com.fasterxml.jackson.databind.ObjectMapper;


@WebMvcTest(MovieController.class)
public class MovieControllerTest {
	
	@Autowired
	private MockMvc mockMvc;
	
	@MockitoBean
	private MovieService service;
	
	@Test
	public void testgetMovieById() throws Exception {
		Movie m = new Movie();
		m.setMovieName("Bahubali");
		
		when(service.getMovieById(1L)).thenReturn(m);
		
		mockMvc.perform(
				get("/movies/1"))
		.andExpect(status().isOk());		
	}
	
	@Test
	public void testSaveMovie() throws Exception {
		Movie m = new Movie();
		m.setMovieName("Good luck");
		m.setGenre("Comedy");
		m.setMovieRating(9.8);
		//m.setReleaseDate(LocalDate.of(2022, 7, 16));
		
		when(service.saveMovie(any(Movie.class)))
				.thenReturn(m);
		
	    ObjectMapper mapper = new ObjectMapper();
	    String json =  mapper.writeValueAsString(m);
		
		mockMvc.perform(
				post("/movies")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json)
				)
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.movieName").value("Good luck"))
		.andExpect(jsonPath("$.movieRating").value(9.8));
	}
	
	

}
