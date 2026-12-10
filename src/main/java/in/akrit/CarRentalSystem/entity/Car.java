package in.akrit.CarRentalSystem.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="brand_name", nullable = false)
    private String brand;
    @Column(name="models_name", nullable = false)
    private String model;
    @Column(name="price_per_day", nullable = false)
    private double perDayPrice;
}
