package in.akrit.CarRentalSystem.Controller;


import in.akrit.CarRentalSystem.Service.CarService;
import in.akrit.CarRentalSystem.dto.CarRequestDTO;
import in.akrit.CarRentalSystem.dto.CarResponseDTO;
import in.akrit.CarRentalSystem.dto.CarUpdateDTO;
import in.akrit.CarRentalSystem.entity.Car;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/car")
public class CarController {

    private final CarService CarService;

    public CarController(CarService CarService){
        this.CarService=CarService;
    }
//    @PostMapping
//    public ResponseEntity<String> addCar(@RequestBody Car Car){
//
//        CarService.saveCar(Car);
//        return ResponseEntity.ok("Done");
//    }
    @PostMapping
    public ResponseEntity<CarResponseDTO> addCar(
            @Valid @RequestBody CarRequestDTO dto) {

        CarResponseDTO response = CarService.saveCar(dto);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Car>> getCar(@PathVariable Long id){
    List<Car> cars = CarService.getAllCars(id);
    return ResponseEntity.ok(cars);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCars(@PathVariable Long id){
        Car car = CarService.fetchById(id);
        return ResponseEntity.ok(car);
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Car> updateCar(@PathVariable Long id, @RequestBody Car car){
//        Optional<Car> upadatedCar = CarService.updateCar(id, car);
//        if(upadatedCar.isPresent()){
//            return ResponseEntity.ok(upadatedCar.get());
//        }
//        return ResponseEntity.notFound().build();
//    }
    @PutMapping("/{id}")
    public ResponseEntity<CarResponseDTO> updateCar(
            @PathVariable Long id, @Valid @RequestBody CarRequestDTO carRequestDTO
    ){
        Optional<CarResponseDTO> updatedCar = CarService.updateCar(id, carRequestDTO);
        if(updatedCar.isPresent()){
            return ResponseEntity.ok(updatedCar.get());
        }
        return ResponseEntity.notFound().build();

    }
    @PatchMapping("/{id}")
    public ResponseEntity<CarResponseDTO> patchCar(@PathVariable Long id, @Valid @RequestBody CarUpdateDTO dto){
        Optional<CarResponseDTO> updatedCar = CarService.patchCar(id, dto);
        if(updatedCar.isPresent()){
            return ResponseEntity.ok(updatedCar.get());


        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable Long id){
        boolean deletedCar = CarService.deleteCar(id);

        if(deletedCar==true){
            return ResponseEntity.ok("Car deleted Sucsess fully");
        }
        return ResponseEntity.ok("Car Not found");
    }
}
