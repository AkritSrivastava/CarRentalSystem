package in.akrit.CarRentalSystem.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRequestDTO {
    @NotBlank(message = "Name must be filled")
    private String name;

    @NotBlank(message = "email must be filled")
    @Email(message = "Enter valid Email")
    private String email;

    @NotBlank(message = "phone number must be filled")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Phone number must contain 10 digits")
    private String phone;

    @NotBlank(message = "Address must required")
    private String address;
}
