package com.example.api.controller;

import com.example.api.model.Person;
import com.example.api.model.PersonResponse;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PersonControllerTest {

    private static final LocalDate BIRTHDAY_START = LocalDate.parse("1990-01-01");
    private static final LocalDate BIRTHDAY_END = LocalDate.parse("2000-12-31");

    @Test
    void shouldValidatePersonsResponse() {
        PersonController controller = new PersonController();
        Map<String, Object> queryParams = buildQueryParams();

        // Print the response data to the console
        PersonResponse response = controller.getPersons(queryParams);

        response.getData().forEach(person -> System.out.printf(
                "%s %s | email=%s | gender=%s | birthday=%s%n",
                person.getFirstname(),
                person.getLastname(),
                person.getEmail(),
                person.getGender(),
                person.getBirthday()
        ));

        assertThat(response.getTotal())
                .as("total persons")
                .isEqualTo(10);

        assertThat(response.getData())
                .as("persons list should not be empty")
                .isNotNull()
                .hasSize(10);

        for (Person person : response.getData()) {
            assertThat(person.getGender())
                    .as("gender for person %s %s", person.getFirstname(), person.getLastname())
                    .isEqualTo("male");

            LocalDate birthday = person.getBirthday();
            assertThat(birthday)
                    .as("birthday for person %s %s should not be null", person.getFirstname(), person.getLastname())
                    .isNotNull();
            assertThat(birthday)
                    .as("birthday for person %s %s", person.getFirstname(), person.getLastname())
                    .isBetween(BIRTHDAY_START, BIRTHDAY_END);
        }
    }

    private Map<String, Object> buildQueryParams() {
        Map<String, Object> params = new HashMap<>();
        params.put("_quantity", 10);
        params.put("_gender", "male");
        params.put("_birthday_start", BIRTHDAY_START.toString());
        params.put("_birthday_end", BIRTHDAY_END.toString());
        return params;
    }
}

