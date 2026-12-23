package ma.mundiapolis.customerservice.controllers;

import ma.mundiapolis.customerservice.entities.Customer;
import ma.mundiapolis.customerservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerRestController {
    private CustomerService customerService;

    public CustomerRestController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return  customerService.getAllCustomers();
    }
    @GetMapping("/customers/{id}")
    public Customer findCustomerById(@PathVariable Long id) {
        return customerService.findCustomerById(id);
    }
    @PostMapping("/customers")
    public Customer save(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }
}
