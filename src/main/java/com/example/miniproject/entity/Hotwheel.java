package com.example.miniproject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hotwheels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hotwheel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;

    private String collection;

    private Integer year;

    @Enumerated(EnumType.STRING)
    private Condition condition;

    private Boolean isDeleted = false;
}

