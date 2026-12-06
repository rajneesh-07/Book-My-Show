package BookMyShow.Controller;

import BookMyShow.Exception.CityNotFoundException;
import BookMyShow.Models.City;
import BookMyShow.Service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CityController {

    @Autowired
    private CityService cityService;

    @PostMapping("/city")
    public ResponseEntity<City> createCity(@RequestBody City city){
        return ResponseEntity.ok(cityService.save(city));
    }

    @GetMapping("/city/{id}")
    public ResponseEntity<?> getCityById(@PathVariable("id") int id){
        try {
            return ResponseEntity.ok(cityService.getCityById(id));
        }catch(CityNotFoundException ex){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping("/city")
    public ResponseEntity<List<City>> getAllCity(){
        return ResponseEntity.ok(cityService.getAllCity());
    }

    @DeleteMapping("/city/{id}")
    public ResponseEntity<Boolean> deleteCityById(@PathVariable("id") int id){
        return ResponseEntity.ok(cityService.deleteCityById(id));
    }

}
