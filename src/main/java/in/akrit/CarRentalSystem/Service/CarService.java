package in.akrit.CarRentalSystem.Service;


import in.akrit.CarRentalSystem.Repository.CarRepository;
import in.akrit.CarRentalSystem.dto.CarRequestDTO;
import in.akrit.CarRentalSystem.dto.CarResponseDTO;
import in.akrit.CarRentalSystem.dto.CarUpdateDTO;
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

    public Optional<CarResponseDTO> updateCar(Long id, CarRequestDTO dto){
        Optional<Car> existingCar = carRepository.findById(10L);
        if(existingCar.isEmpty()){
            return Optional.empty();
        }
        Car car = existingCar.get();
        car.setBrand(dto.getBrand());
        car.setModel(dto.getModel());
        car.setPerDayPrice(dto.getPerDayPrice());

        Car updatedCar = carRepository.save(car);

        //convert entity to dto
        CarResponseDTO response = new CarResponseDTO();

        response.setId(updatedCar.getId());
        response.setBrand(updatedCar.getBrand());
        response.setModel(updatedCar.getModel());
        response.setPerDayPrice(updatedCar.getPerDayPrice());

        return Optional.of(response);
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

    public Optional<CarResponseDTO> patchCar(Long id, CarUpdateDTO dto){
        Optional<Car> optionalCar = carRepository.findById(id);
        if(optionalCar.isEmpty()){
            return Optional.empty();
        }
        Car car = optionalCar.get();

        if(dto.getBrand()!=null){
            car.setBrand(dto.getBrand());
        }
        if(dto.getModel()!=null){
            car.setModel(dto.getModel());
        }
        if(dto.getPerDayPrice()!=null){
            car.setPerDayPrice(dto.getPerDayPrice());
        }
        Car updatedCar = carRepository.save(car);

        CarResponseDTO response  = new CarResponseDTO();

        response.setBrand(updatedCar.getBrand());
        response.setModel(updatedCar.getModel());
        response.setId(updatedCar.getId());
        response.setPerDayPrice(updatedCar.getPerDayPrice());

        return Optional.of(response);
    }
}
