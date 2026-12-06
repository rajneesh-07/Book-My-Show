package BookMyShow.Models;

import BookMyShow.Constants.AuditoriumType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Auditorium extends BaseModel{
    private String name;
    private int capacity;
    @OneToMany
    @JoinColumn(name = "auditorium_id")
    private List<Show> shows;
    @OneToMany
    @JoinColumn(name = "auditorium_id")
    private List<Seat> seats;

    private List<AuditoriumType> auditoriumTypes;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void setShows(List<Show> shows) {
        this.shows = shows;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public List<AuditoriumType> getAuditoriumTypes() {
        return auditoriumTypes;
    }

    public void setAuditoriumTypes(List<AuditoriumType> auditoriumTypes) {
        this.auditoriumTypes = auditoriumTypes;
    }
}
