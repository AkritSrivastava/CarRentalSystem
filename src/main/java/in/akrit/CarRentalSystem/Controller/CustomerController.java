package in.akrit.CarRentalSystem.Controller;

import in.akrit.CarRentalSystem.Service.CustomerService;
import in.akrit.CarRentalSystem.dto.CustomerRequestDTO;
import in.akrit.CarRentalSystem.dto.CustomerResponseDTO;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService=customerService;
    }
    @PostMapping
    public CustomerResponseDTO addCustomer(@Valid @RequestBody CustomerRequestDTO dto){
        return customerService.addCustomer(dto);
    }
    @GetMapping
    public List<CustomerResponseDTO> getAllCustomer(){
        return customerService.getAllCustomers();
    }
    @GetMapping("/{id}")
    public CustomerResponseDTO getCustomerById(@PathVariable Long id){
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public CustomerResponseDTO updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequestDTO dto
    ){
        return customerService.updateCustomer(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id){
        return customerService.deleteCustomer(id);
    }




}
