package com.weprolance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name = "addresses")
@Data
public class Address {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "ADDR_SEQ")
    @SequenceGenerator(
            name = "ADDR_SEQ",
            sequenceName = "ADDRESS_SEQUENCE",
            allocationSize = 1,
            initialValue = 1001)
    private Long id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String zipcode;
}
