package BookMyShow.Controller;

import BookMyShow.Exception.AuditoriumNotFoundException;
import BookMyShow.Models.Auditorium;
import BookMyShow.Service.AuditoriumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AuditoriumController {

    @Autowired
    private AuditoriumService auditoriumService;

    @PostMapping("/auditorium")
    public ResponseEntity<Auditorium> saveAuditorium(@RequestBody Auditorium auditorium){
        return ResponseEntity.ok(auditoriumService.createAuditorium(auditorium));
    }

    @GetMapping("/auditorium/{id}")
    public ResponseEntity<?> getAuditoriumById(@PathVariable("id") int id){
        try{
            return ResponseEntity.ok(auditoriumService.getAuditoriumById(id));
        }catch (AuditoriumNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/auditoriums")
    public ResponseEntity<List<Auditorium>> getAllAuditorium(){
        return ResponseEntity.ok(auditoriumService.getAllAuditorium());
    }

    @DeleteMapping("/auditorium/{id}")
    public ResponseEntity<Boolean> deleteAuditoriumById(@PathVariable("id") int id){
        return ResponseEntity.ok(auditoriumService.deleteAuditoriumById(id));
    }
}
