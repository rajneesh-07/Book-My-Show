package BookMyShow.Service;

import BookMyShow.Exception.AuditoriumNotFoundException;
import BookMyShow.Models.Auditorium;
import BookMyShow.Repository.AuditoriumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditoriumService {

    @Autowired
    private AuditoriumRepository auditoriumRepository;

    public Auditorium createAuditorium(Auditorium auditorium){
        return auditoriumRepository.save(auditorium);
    }

    public Auditorium getAuditoriumById(int id){
        return auditoriumRepository.findById(id).orElseThrow(
                ()-> new AuditoriumNotFoundException("Auditorium with id "+id+" not found")
        );
    }

    public List<Auditorium> getAllAuditorium(){
        return auditoriumRepository.findAll();
    }

    public boolean deleteAuditoriumById(int id){
        auditoriumRepository.deleteById(id);
        return true;
    }
}
