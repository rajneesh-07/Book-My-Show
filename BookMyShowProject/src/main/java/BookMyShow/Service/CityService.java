package BookMyShow.Service;

import BookMyShow.Exception.CityNotFoundException;
import BookMyShow.Models.City;
import BookMyShow.Repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {
    @Autowired
    private CityRepository cityRepository;

    public City save(City city){
        return cityRepository.save(city);
    }

    public City getCityById(int id){
        return cityRepository.findById(id).orElseThrow(
                () ->new CityNotFoundException("City with id " + id + " not found")
        );
    }

    public List<City> getAllCity(){
        return cityRepository.findAll();
    }

    public boolean deleteCityById(int id){
        cityRepository.deleteById(id);
        return true;
    }
}
