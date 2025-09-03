package ru.netology.hibernate_persons_demo.entity;

import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonId implements Serializable {
    private String name;
    private String surname;
    private int age;
}
