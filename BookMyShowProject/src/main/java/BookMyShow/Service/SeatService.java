package BookMyShow.Service;

import BookMyShow.Exception.SeatNotFoundException;
import BookMyShow.Models.Seat;
import BookMyShow.Repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {
    @Autowired
    private SeatRepository seatRepository;

    public Seat createSeat(Seat seat){
        return seatRepository.save(seat);
    }

    public Seat getSeatById(int id){
        return seatRepository.findById(id).orElseThrow(
                () -> new SeatNotFoundException("Seat with id "+id+" not found")
        );
    }

    public List<Seat> getAllSeat(){
        return seatRepository.findAll();
    }

    public boolean deleteSeatById(int id){
        seatRepository.deleteById(id);
        return true;
    }
}
