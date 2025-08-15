package com.example.springbootjpa.model.onetomany;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Customer {     // parent entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id") // it says column with name "customer_id" will be used as fk in table customerOrders
    private List<CustomerOrder> customerOrders;
}
