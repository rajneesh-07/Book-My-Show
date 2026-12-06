package BookMyShow.Service;

import BookMyShow.Exception.MovieNotFoundException;
import BookMyShow.Models.Movie;
import BookMyShow.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }

    public Movie getMovieById(int id){
        return movieRepository.findById(id).orElseThrow(
                () -> new MovieNotFoundException("Movie with id "+id+" not found")
                );
    }
    public List<Movie> getAllMovie(){
        return movieRepository.findAll();
    }

    public boolean deleteMovieById(int id){
        movieRepository.deleteById(id);
        return true;
    }
}
