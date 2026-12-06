package BookMyShow.Service;

import BookMyShow.Exception.SeatNotFoundException;
import BookMyShow.Exception.ShowSeatNotFoundException;
import BookMyShow.Models.ShowSeat;
import BookMyShow.Repository.SeatRepository;
import BookMyShow.Repository.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowSeatService {
    @Autowired
    private ShowSeatRepository showseatRepository;

    public ShowSeat createShowSeat(ShowSeat showseat){
        return showseatRepository.save(showseat);
    }

    public ShowSeat getShowSeatById(int id){
        return showseatRepository.findById(id).orElseThrow(
                () -> new ShowSeatNotFoundException("Show seat with id "+id+" not found")
        );
    }

    public List<ShowSeat> getAllShowSeat(){
        return showseatRepository.findAll();
    }

    public boolean deleteShowSeatById(int id){
        showseatRepository.deleteById(id);
        return true;
    }

    public ShowSeat updateShowSeat(ShowSeat showSeat){
        return showseatRepository.save(showSeat);
    }
}
