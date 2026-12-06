package BookMyShow.Controller;

import BookMyShow.Exception.ShowNotFoundException;
import BookMyShow.Models.Show;
import BookMyShow.Service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ShowController {

    @Autowired
    private ShowService showService;

    @PutMapping("/show")
    public ResponseEntity<Show> createShow(@RequestBody Show show){
        return ResponseEntity.ok(showService.createShow(show));
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<?> getShowById(@PathVariable("id") int id){
        try{
            return ResponseEntity.ok(showService.getShowById(id));
        }catch (ShowNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/shows")
    public ResponseEntity<List<Show>> getAllShows(){
        return ResponseEntity.ok(showService.getAllShow());
    }

    @DeleteMapping("/show/{id}")
    public ResponseEntity<Boolean> deleteShowById(@PathVariable("id") int id){
        return ResponseEntity.ok(showService.deleteShowById(id));
    }
}
