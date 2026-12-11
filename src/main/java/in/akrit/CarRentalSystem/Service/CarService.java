package in.akrit.CarRentalSystem.Service;


import in.akrit.CarRentalSystem.Repository.CarRepository;
import in.akrit.CarRentalSystem.dto.CarRequestDTO;
import in.akrit.CarRentalSystem.dto.CarResponseDTO;
import in.akrit.CarRentalSystem.entity.Car;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    private final CarRepository carRepository;
    public CarService(CarRepository carRepository) {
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

    public Optional<Car> updateCar(Long id, Car updatedCar){
        Optional<Car> existingCar = carRepository.findById(id);
        if(existingCar.isPresent()){
            Car car = existingCar.get();

            car.setBrand(updatedCar.getBrand());
            car.setModel(updatedCar.getModel());
            car.setPerDayPrice(updatedCar.getPerDayPrice());

            return Optional.of(carRepository.save(car));
        }
        return Optional.empty();
    }
    public boolean deleteCar(Long id){
        if(carRepository.existsById(id)){
            carRepository.deleteById(id);

            return true;
        }
        return false;
    }
    public CarResponseDTO saveCar(CarRequestDTO dto) {

        Car car = new Car();

        car.setBrand(dto.getBrand());
        car.setModel(dto.getModel());
        car.setPerDayPrice(dto.getPerDayPrice());

        Car savedCar = carRepository.save(car);

        return convertToDTO(savedCar);
    }
    public CarResponseDTO convertToDTO(Car car) {

        CarResponseDTO dto = new CarResponseDTO();

        dto.setId(car.getId());
        dto.setBrand(car.getBrand());
        dto.setModel(car.getModel());
        dto.setPerDayPrice(car.getPerDayPrice());

        return dto;
    }
}
