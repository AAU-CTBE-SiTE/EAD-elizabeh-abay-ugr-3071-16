package  com.example;

import java.util.List;



import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CustomerController {

    private final CustomerService customerService;
    private OrderClient orderClient;

    public CustomerController(CustomerService customerService , OrderClient orderClient) {

        this.customerService = customerService;
        this.orderClient = orderClient;
    }


    @GetMapping("/customers/orders")
    public  List<OrderVal> getOrders(){
        return orderClient.fetchOrders();
    }


    @PostMapping("/customers/orders")
    public OrderVal createOrder(@RequestBody OrderVal newOrder){

        return orderClient.createOrder(newOrder);
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/customers/{id}")
    public Customer getCustomer(@PathVariable int id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping("/customers")
    public Customer createCustomer(@RequestBody Customer customerInfo) {
        return customerService.createCustomer(customerInfo);
    }

    @DeleteMapping("/customers/{id}")
    public boolean deleteCustomer(@PathVariable int id) {
        return customerService.deleteCustomer(id);
    }

    @PutMapping("/customers/{id}")
    public boolean updateCustomer(@PathVariable int id, @RequestBody Customer newCustomerData) {
        return customerService.updateCustomer(id, newCustomerData);
    }
}