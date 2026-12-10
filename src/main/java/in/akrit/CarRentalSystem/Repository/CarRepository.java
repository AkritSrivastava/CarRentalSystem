package in.akrit.CarRentalSystem.Repository;

import in.akrit.CarRentalSystem.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {

}
