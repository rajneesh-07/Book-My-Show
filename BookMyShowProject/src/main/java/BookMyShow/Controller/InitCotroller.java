package BookMyShow.Controller;

import BookMyShow.Service.InitialisationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InitCotroller {

    @Autowired
    private InitialisationService initialisationService;

    @GetMapping("/init")
    public ResponseEntity init(){
        initialisationService.initialise();
        return ResponseEntity.ok(true);
    }

}
