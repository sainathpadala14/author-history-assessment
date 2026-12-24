package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class AuthorHistoryServiceTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void shouldPreferTitle() {
        ObjectNode article = mapper.createObjectNode();

        article.put("title","Java Basics");
        article.put("story_title","Java_Tutorial");

        assertEquals("Java Basics", AuthorHistoryService.resolveTitle(article));
    }
}
