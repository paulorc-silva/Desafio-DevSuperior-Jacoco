package com.devsuperior.dsmovie.services;

import com.devsuperior.dsmovie.dto.MovieDTO;
import com.devsuperior.dsmovie.dto.ScoreDTO;
import com.devsuperior.dsmovie.entities.MovieEntity;
import com.devsuperior.dsmovie.entities.ScoreEntity;
import com.devsuperior.dsmovie.entities.UserEntity;
import com.devsuperior.dsmovie.repositories.MovieRepository;
import com.devsuperior.dsmovie.repositories.ScoreRepository;
import com.devsuperior.dsmovie.services.exceptions.ResourceNotFoundException;
import com.devsuperior.dsmovie.tests.MovieFactory;
import com.devsuperior.dsmovie.tests.ScoreFactory;
import com.devsuperior.dsmovie.tests.UserFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(SpringExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class ScoreServiceTests {
	@InjectMocks
	private ScoreService service;

	@Mock
	private UserService userService;

	@Mock
	private MovieRepository movieRepository;

	@Mock
	private ScoreRepository scoreRepository;

	private Long existingMovieId;

    private MovieEntity movie;
    private ScoreDTO scoreWithExistingMovieIdDTO;
    private ScoreDTO scoreWithNonExistingMovieIdDTO;

    @BeforeEach
	void setUp() throws Exception {
        existingMovieId = 1L;
        Long nonExistingMovieId = 100L;

        ScoreEntity scoreWithExistingMovieId = ScoreFactory.createScoreEntity(existingMovieId);
        ScoreEntity scoreWithNonExistingMovieId = ScoreFactory.createScoreEntity(nonExistingMovieId);

		movie = MovieFactory.createMovieEntity(existingMovieId);
        UserEntity user = UserFactory.createUserEntity();

		scoreWithExistingMovieIdDTO = new ScoreDTO(scoreWithExistingMovieId);
		scoreWithNonExistingMovieIdDTO = new ScoreDTO(scoreWithNonExistingMovieId);

		Mockito.when(userService.authenticated()).thenReturn(user);

		Mockito.when(movieRepository.findById(existingMovieId)).thenReturn(Optional.of(movie));
		Mockito.when(movieRepository.findById(nonExistingMovieId)).thenReturn(Optional.empty());

		Mockito.when(scoreRepository.saveAndFlush(any())).thenReturn(scoreWithExistingMovieId);
		Mockito.when(scoreRepository.saveAndFlush(any())).thenReturn(scoreWithNonExistingMovieId);

		Mockito.when(movieRepository.save(any())).thenReturn(movie);
	}

	@Test
	public void saveScoreShouldReturnMovieDTO() {
		ScoreEntity score1 = ScoreFactory.createScoreEntity(existingMovieId);
		score1.setValue(4.0);

		ScoreEntity score2 = ScoreFactory.createScoreEntity(existingMovieId);
		score2.setValue(5.0);

		movie.getScores().add(score1);
		movie.getScores().add(score2);

		MovieDTO result = service.saveScore(scoreWithExistingMovieIdDTO);

		Assertions.assertNotNull(result);
		Assertions.assertEquals(result.getId(), movie.getId());
		Assertions.assertEquals(result.getScore(), movie.getScore());
		Assertions.assertEquals(result.getCount(), movie.getCount());
	}
	
	@Test
	public void saveScoreShouldThrowResourceNotFoundExceptionWhenNonExistingMovieId() {
		Assertions.assertThrows(ResourceNotFoundException.class, () -> {
			service.saveScore(scoreWithNonExistingMovieIdDTO);
		});
	}
}
