package com.mobydigital.preacademy.junit_mockito.repository;

import com.mobydigital.preacademy.junit_mockito.dto.UserDto;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/users";

    public List<UserDto> findAllUsers() {
        UserDto[] response = restTemplate.getForObject(BASE_URL, UserDto[].class);
        return Arrays.asList(response != null ? response : new UserDto[0]);
    }

    public UserDto findUserById(Long id) {
        return restTemplate.getForObject(BASE_URL + "/" + id, UserDto.class);
    }
}
