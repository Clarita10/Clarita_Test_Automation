package com.example.api.controller;

import com.example.api.model.PersonResponse;
import com.example.api.service.PersonService;

import java.util.Map;

public class PersonController {

    private final PersonService personService;

    public PersonController() {
        this(new PersonService());
    }

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    public PersonResponse getPersons(Map<String, Object> queryParams) {
        return personService.fetchPersons(queryParams);
    }
}



