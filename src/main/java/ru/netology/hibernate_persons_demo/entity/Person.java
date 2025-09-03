package ru.netology.hibernate_persons_demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "persons")
@IdClass(PersonId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @Id
    private String name;

    @Id
    private String surname;

    @Id
    private int age;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;
}
