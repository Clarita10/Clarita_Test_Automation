package com.example.api.service;

import com.example.api.model.PersonResponse;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;

import java.util.Map;

public class PersonService {

    private static final String BASE_URL = "https://fakerapi.it";
    private static final String PERSONS_PATH = "/api/v2/persons";

    static {
        RestAssured.config = RestAssuredConfig.config().objectMapperConfig(
                new ObjectMapperConfig().jackson2ObjectMapperFactory((type, charset) -> {
                    ObjectMapper mapper = new ObjectMapper();
                    mapper.registerModule(new JavaTimeModule());
                    mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
                    return mapper;
                })
        );
    }

    public PersonResponse fetchPersons(Map<String, Object> queryParams) {
        Response response = RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .queryParams(queryParams)
                .when()
                .get(PERSONS_PATH)
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.as(PersonResponse.class);
    }
}

