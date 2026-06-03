package com.cdac.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Movie {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long movieId;
	
	@NotBlank(message="Movie name cannot be blank")
	@Size(min=2,max=20,message="Movie should be min 2 nd 20 characters")
	@Pattern(
			 regexp = "^[A-Za-z ]+$",
			 message="Movie name should contain only alphabets and spaces"
			)
	
	private String movieName;
	
	@NotBlank(message="Genre is required")
	@Pattern(
			 regexp = "Action|Sci-Fi|Comedy|Drama",
			 message="This Genre is not allowed"
			)
	private String genre;
	
	@NotNull(message="Movie Rating is required")
//	@DecimalMin(
//			value = "0.0",
//			message = "Rating cannot be less than 0"
//			)
//	@DecimalMax(
//			value = "10.0",
//			message = "Rating cannot be greater than 10"
//			)
	private double movieRating;
	
	@NotNull(message = "Release date is mandatory")
	@PastOrPresent(message="Release date cannot be future date")
	private LocalDate releaseDate;
	
	public Movie() {
		
	}
	
	public Movie(String movieName, String genre, double movieRating, LocalDate releaseDate) {
		super();
		this.movieName = movieName;
		this.genre = genre;
		this.movieRating = movieRating;
		this.releaseDate = releaseDate;
	}
	public Long getMovieId() {
		return movieId;
	}
	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public double getMovieRating() {
		return movieRating;
	}
	public void setMovieRating(double movieRating) {
		this.movieRating = movieRating;
	}
	public LocalDate getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}

	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", movieName=" + movieName + ", genre=" + genre + ", movieRating="
				+ movieRating + ", releaseDate=" + releaseDate + "]";
	}	
	
	

}
