package BookMyShow.Controller;

import BookMyShow.Exception.MovieNotFoundException;
import BookMyShow.Models.Movie;
import BookMyShow.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/movie")
    public ResponseEntity<Movie> saveMovie(@RequestBody Movie movie){
        return ResponseEntity.ok(movieService.addMovie(movie));
    }

    @GetMapping("/movie/{id}")
    public ResponseEntity<?>  getMovieById(@PathVariable("id") int id){
        try{
            return ResponseEntity.ok(movieService.getMovieById(id));
        }catch (MovieNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/movies")
    public ResponseEntity<List<Movie>> getAllMovie(){
        return ResponseEntity.ok(movieService.getAllMovie());
    }

    @DeleteMapping("/movie/{id}")
    public ResponseEntity<Boolean> deleteMovieById(@PathVariable("id") int id){
        return ResponseEntity.ok(movieService.deleteMovieById(id));
    }
}
