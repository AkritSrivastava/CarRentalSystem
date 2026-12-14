package in.akrit.CarRentalSystem.Service;

import in.akrit.CarRentalSystem.Repository.CustomerRepository;
import in.akrit.CarRentalSystem.dto.CustomerRequestDTO;
import in.akrit.CarRentalSystem.dto.CustomerResponseDTO;
import in.akrit.CarRentalSystem.entity.Customer;
import in.akrit.CarRentalSystem.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository=customerRepository;

    }
    public CustomerResponseDTO addCustomer(CustomerRequestDTO dto){
        Customer customer = new Customer();

        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());

        Customer savedCustomer = customerRepository.save(customer);

        CustomerResponseDTO response = new CustomerResponseDTO();

        response.setId(savedCustomer.getId());
        response.setName(savedCustomer.getName());
        response.setEmail(savedCustomer.getEmail());
        response.setPhone(savedCustomer.getPhone());
        response.setAddress(savedCustomer.getAddress());

        return response;
    }
    public List<CustomerResponseDTO> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();

        List<CustomerResponseDTO> responseList = new ArrayList<>();

        for (int i=0; i< customers.size(); i++) {
            Customer customer = customers.get(i);

            CustomerResponseDTO response = new CustomerResponseDTO();

            response.setId(customer.getId());
            response.setName(customer.getName());
            response.setEmail(customer.getEmail());
            response.setPhone(customer.getPhone());
            response.setAddress(customer.getAddress());

            responseList.add(response);
        }

        return responseList;
    }
    public CustomerResponseDTO getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        CustomerResponseDTO response = new CustomerResponseDTO();

        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setEmail(customer.getEmail());
        response.setPhone(customer.getPhone());
        response.setAddress(customer.getAddress());

        return response;
    }
    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO dto) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());

        Customer updatedCustomer = customerRepository.save(customer);

        CustomerResponseDTO response = new CustomerResponseDTO();

        response.setId(updatedCustomer.getId());
        response.setName(updatedCustomer.getName());
        response.setEmail(updatedCustomer.getEmail());
        response.setPhone(updatedCustomer.getPhone());
        response.setAddress(updatedCustomer.getAddress());

        return response;
    }

    public String deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found" +id));

        customerRepository.delete(customer);

        return "Customer deleted successfully";
    }
}
