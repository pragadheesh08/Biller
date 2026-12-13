package org.biller.modules.customer.controller;

import java.sql.SQLException;
import java.time.Instant;
import java.util.Optional;

import org.biller.modules.customer.dto.CreateCustomerRequest;
import org.biller.modules.customer.dto.CustomerResponse;
import org.biller.modules.customer.dto.ListCustomerResponse;
import org.biller.modules.customer.model.Customer;
import org.biller.modules.customer.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/customer")
public class CustomerController {
    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository){
        this.repository = repository;
    }
    @GetMapping
    public ResponseEntity<ListCustomerResponse> listCustomers(){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(new ListCustomerResponse("Success",this.repository.findAll()));
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ListCustomerResponse("Failed",null));
        }
    }
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CreateCustomerRequest request){
        Customer customer = new Customer(
            0l, 
            request.name(), 
            request.contact_no(), 
            request.address_line1(), 
            request.address_line2(), 
            request.address_line3(), 
            request.GSTIN(),
            Instant.now()
        );
        try {
            customer = this.repository.create(customer);
            return ResponseEntity.status(HttpStatus.CREATED).body(new CustomerResponse("Success",customer));
        } catch(SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CustomerResponse("Failed",null));
        }
        
    }
    @GetMapping ("/{id}")
    public ResponseEntity<CustomerResponse> customerdetails(@PathVariable Long id){
        try{
            Optional<Customer> a = this.repository.findById(id);
            if (a.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            return ResponseEntity.status(HttpStatus.OK).body(new CustomerResponse("Success",a.get())); 
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomerResponse("Failed",null));
        }
    }
    @PutMapping ("/{id}")
    public ResponseEntity<CustomerResponse> updatecustomer(@PathVariable Long id, @Valid @RequestBody CreateCustomerRequest request){
        try{
            Customer updated = new Customer(id,
                request.name(),
                request.contact_no(),
                request.address_line1(),
                request.address_line2(),
                request.address_line3(),
                request.GSTIN(),
                null
            );
            boolean update = repository.updateCustomer(updated);
            if(update){
                return ResponseEntity.status(HttpStatus.OK).body(new CustomerResponse("Updated Successfully",updated));
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CustomerResponse("Data Not Found",null));
        }
        catch(SQLException e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomerResponse("Failed to Update", null));
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id){
        try{
            Optional<Customer> delete = repository.deleteCustomer(id);
            if (delete.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("NOT FOUND");
            }
            return ResponseEntity.status(HttpStatus.OK).body("Success");
        }
        catch(SQLException e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
