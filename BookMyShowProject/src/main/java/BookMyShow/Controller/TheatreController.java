package BookMyShow.Controller;

import BookMyShow.Exception.TheatreNotFoundException;
import BookMyShow.Models.Theatre;
import BookMyShow.Service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TheatreController {

    @Autowired
    private TheatreService theatreService;

    @PostMapping("/theatre")
    public ResponseEntity<Theatre> createTheatre(@RequestBody Theatre theatre){
        return ResponseEntity.ok(theatreService.createTheatre(theatre));
    }

    @GetMapping("/theatre/{id}")
    public ResponseEntity<?> getTheaterById(@PathVariable("id") int id){
        try{
            return ResponseEntity.ok(theatreService.getTheatreById(id));
        }catch (TheatreNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/theaters")
    public ResponseEntity<List<Theatre>> getAllTheaters(){
        return ResponseEntity.ok(theatreService.getAllTheatre());
    }

    @DeleteMapping("/theatre/{id}")
    public ResponseEntity<Boolean> deleteTheatreById(@PathVariable("id") int id){
        return ResponseEntity.ok(theatreService.deleteTheatreById(id));
    }
}
