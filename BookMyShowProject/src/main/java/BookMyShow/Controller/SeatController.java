package BookMyShow.Controller;

import BookMyShow.Exception.SeatNotFoundException;
import BookMyShow.Models.Seat;
import BookMyShow.Service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SeatController {

    @Autowired
    private SeatService seatService;

    @PostMapping("/seat")
    public ResponseEntity<Seat> createSeat(@RequestBody Seat seat){
        return ResponseEntity.ok(seatService.createSeat(seat));
    }

    @GetMapping("/seat/{id}")
    public ResponseEntity<?> getSeatById(@PathVariable("id") int id){
        try {
            return ResponseEntity.ok(seatService.getSeatById(id));
        }catch(SeatNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/seat")
    public ResponseEntity<List<Seat>> getAllSeat(){
        return ResponseEntity.ok(seatService.getAllSeat());
    }

    @DeleteMapping("/seat/{id}")
    public ResponseEntity<Boolean> deleteSeatById(@PathVariable("id") int id){
        return ResponseEntity.ok(seatService.deleteSeatById(id));
    }

}
