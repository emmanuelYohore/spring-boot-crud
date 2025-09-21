package com.manu.simplecrud.entities;

import jakarta.persistence.*;
import lombok.Data;


import java.util.UUID;

@Entity
@Data
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private String description;
    private Double price;
}
