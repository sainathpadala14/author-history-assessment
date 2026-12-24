package com.example;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

public class AuthorHistoryService {
    private final ArticleApiClient client = new ArticleApiClient();
    private static final String BASE_URL = "https://jsonmock.hackerrank.com/api";

    public List<String> getAuthorHistory(String author) throws IOException, InterruptedException{

        List<String> history = new ArrayList<>();
        String encodedAuthor = URLEncoder.encode(author, StandardCharsets.UTF_8);

        String userUrl = BASE_URL + "/article_users?username=" + encodedAuthor;

        JsonNode userResponse = client.get(userUrl);

        for (JsonNode user : userResponse.path("data")) {
            String about = user.path("about").asText(null);

            if (about != null && !about.isEmpty()) {
                history.add(about);
            }
        }

        int totalPages = 1;

        for (int page = 1; page <= totalPages; page++) {
            String articlesUrl = BASE_URL
                    + "/articles?author=" + encodedAuthor
                    + "&page=" + page;

            JsonNode articlesResponse = client.get(articlesUrl);

            if (page == 1) {
                totalPages = articlesResponse.path("total_pages").asInt();
            }

            for (JsonNode article : articlesResponse.path("data")) {
                String title = resolveTitle(article);
                if (title != null) {
                    history.add(title);
                }
            }
        }

        return history;

    }

    static String resolveTitle (JsonNode article) {
        String title = article.path("title").asText(null);

        if (title != null && !title.isEmpty()) {
            return title;
        }

        String storyTitle = article.path("story_title").asText(null);

        if (storyTitle != null && !storyTitle.isEmpty()) {
            return storyTitle;
        }

        return null;
    }
}
