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
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="customer_name", nullable = false)
    private String name;

    @Column(name="customer_email", nullable = false,unique = true)
    private String email;

    @Column(name="customer_phone", nullable = false)
    private String phone;

    @Column(name="customer_address", nullable = false)
    private String address;


}
