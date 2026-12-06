package BookMyShow.Models;

import BookMyShow.Constants.MovieType;
import jakarta.persistence.Entity;

import java.util.List;

@Entity
public class Movie extends BaseModel{
    private String name;
    private double lengthInMinutes;
    private String language;
    private List<MovieType> movieType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getLengthInMinutes() {
        return lengthInMinutes;
    }

    public void setLengthInMinutes(double lengthInMinutes) {
        this.lengthInMinutes = lengthInMinutes;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public List<MovieType> getMovieType() {
        return movieType;
    }

    public void setMovieType(List<MovieType> movieType) {
        this.movieType = movieType;
    }
}
