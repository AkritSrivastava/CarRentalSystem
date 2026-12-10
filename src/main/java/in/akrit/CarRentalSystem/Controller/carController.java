package in.akrit.CarRentalSystem.Controller;


import in.akrit.CarRentalSystem.Service.carService;
import in.akrit.CarRentalSystem.entity.Car;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/car")
public class carController {

    private final carService CarService;

    public carController(carService CarService){
        this.CarService=CarService;
    }
    @PostMapping
    public ResponseEntity<String> addCar(@RequestBody Car Car){

        CarService.saveCar(Car);
        return ResponseEntity.ok("Done");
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
}
