package in.akrit.CarRentalSystem.Service;


import in.akrit.CarRentalSystem.Repository.CarRepository;
import in.akrit.CarRentalSystem.entity.Car;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class carService {

    private final CarRepository carRepository;
    public carService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public  Car saveCar(Car car) {
        return carRepository.save(car);
    }
    public Car fetchById(Long id){
        Optional<Car> carOptional =carRepository.findById(id);
        return carOptional.get();
    }

    public List<Car> getAllCars(Long id) {
        return carRepository.findAll();
    }
}
