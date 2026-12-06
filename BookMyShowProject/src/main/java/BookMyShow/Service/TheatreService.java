package BookMyShow.Service;

import BookMyShow.Exception.TheatreNotFoundException;
import BookMyShow.Models.Theatre;
import BookMyShow.Repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    @Autowired
    private TheatreRepository theatreRepository;

    public Theatre createTheatre(Theatre theatre){
        return theatreRepository.save(theatre);
    }

    public Theatre getTheatreById(int id){
        return theatreRepository.findById(id).orElseThrow(
                ()-> new TheatreNotFoundException("Theatre with id "+id+" not found")
        );
    }

    public List<Theatre> getAllTheatre(){
        return theatreRepository.findAll();
    }

    public boolean deleteTheatreById(int id){
        theatreRepository.deleteById(id);
        return true;
    }
}
