package BookMyShow.Controller;

import BookMyShow.Exception.ShowSeatNotFoundException;
import BookMyShow.Models.Show;
import BookMyShow.Models.ShowSeat;
import BookMyShow.Service.ShowSeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ShowSeatController {

    @Autowired
    private ShowSeatService showSeatService;

    @PostMapping("/showseat")
    public ResponseEntity<ShowSeat> createShowSeat(@RequestBody ShowSeat showSeat){
        return ResponseEntity.ok(showSeatService.createShowSeat(showSeat));
    }

    @GetMapping("/showseat/{id}")
    public ResponseEntity<?> getShowSeatById(@PathVariable("id") int id){
        try {
            return ResponseEntity.ok(showSeatService.getShowSeatById(id));
        }catch(ShowSeatNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/showseat")
    public ResponseEntity<List<ShowSeat>> getAllShowSeat(){
        return ResponseEntity.ok(showSeatService.getAllShowSeat());
    }

    @DeleteMapping("/showseat/{id}")
    public ResponseEntity<Boolean> deleteShowSeatById(@PathVariable("id") int id){
        return ResponseEntity.ok(showSeatService.deleteShowSeatById(id));
    }

    @PutMapping("/showseat")
    public ResponseEntity<ShowSeat> updateShowSeat(@RequestBody ShowSeat showSeat){
        return ResponseEntity.ok(showSeatService.updateShowSeat(showSeat));
    }

}
