package com.example.springbootjpa.model.onetomany;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CustomerOrder {        // child entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private String product;
}
