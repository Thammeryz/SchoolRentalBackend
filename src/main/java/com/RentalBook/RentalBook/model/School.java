package com.RentalBook.RentalBook.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "school_tb")
public class School extends Trails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long school_id;

    @Column(name = "school_name", nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String code;

    private String location;


}