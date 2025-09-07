package com.mobydigital.preacademy.junit_mockito.repository;

import com.mobydigital.preacademy.junit_mockito.dto.PostDto;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Repository
public class PostRepository {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/posts";

    public List<PostDto> findPostsByUser(Long userId) {
        PostDto[] response = restTemplate.getForObject(BASE_URL + "?userId=" + userId, PostDto[].class);
        return Arrays.asList(response != null ? response : new PostDto[0]);
    }
}
