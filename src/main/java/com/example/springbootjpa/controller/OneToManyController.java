package com.example.springbootjpa.controller;

import com.example.springbootjpa.model.onetomany.Customer;
import com.example.springbootjpa.model.onetomany.CustomerOrder;
import com.example.springbootjpa.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class OneToManyController {

    @Autowired
    CustomerService customerService;

    @PostMapping("customer")
    public void addCustomer(@RequestBody Customer customer){
        customerService.addCustomer(customer);
    }

    @GetMapping("customer/{id}")
    public Optional<Customer> getCustomer(@PathVariable int id) {
        return customerService.getCustomer(id);
    }

    @PutMapping("customer/{id}")
    public void updateCustomer(@PathVariable int id, @RequestBody Customer updatedCustomer) {
        Optional<Customer> customerOptional = customerService.getCustomer(id);

        if (customerOptional.isPresent()) {
            Customer existingCustomer = customerOptional.get();
            existingCustomer.setName(updatedCustomer.getName());
            updateExistingCustomerOrdersList(existingCustomer.getCustomerOrders(), updatedCustomer.getCustomerOrders());
            customerService.addCustomer(existingCustomer);
        }
        else {
            customerService.addCustomer(updatedCustomer);
        }
    }

    public void updateExistingCustomerOrdersList(List<CustomerOrder> existingOrderList, List<CustomerOrder> updatedOrderList) {
        Map<Long, Integer> map = new HashMap<>();
        //   id,    index at which that ids order is stored in the list
        for (int i=0; i<existingOrderList.size(); i++) {
            map.put(existingOrderList.get(i).getOrderId(), i);
        }

        for (CustomerOrder changedOrder: updatedOrderList) {
            if (changedOrder.getOrderId() != null && map.containsKey(changedOrder.getOrderId())) {
                CustomerOrder existingOrder = existingOrderList.get(map.get(changedOrder.getOrderId()));
                existingOrder.setProduct(changedOrder.getProduct());
            }
            else {
                changedOrder.setOrderId(null);
                existingOrderList.add(changedOrder);
            }
        }
    }
}


