package ru.netology.hibernate_persons_demo.controller;

import ru.netology.hibernate_persons_demo.entity.Person;
import ru.netology.hibernate_persons_demo.repository.PersonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    // Доступен без логина
    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.findByCityOfLiving(city);
    }

    // Требует логина
    @GetMapping("/by-age")
    public List<Person> getByAge(@RequestParam int age) {
        return repository.findByAgeLessThanOrderByAgeAsc(age);
    }

    // Требует логина
    @GetMapping("/by-name-surname")
    public Person getByNameSurname(@RequestParam String name, @RequestParam String surname) {
        return repository.findByNameAndSurname(name, surname)
                .orElse(null);
    }
}


