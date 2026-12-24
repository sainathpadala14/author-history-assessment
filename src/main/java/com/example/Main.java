package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception{
        String author = args.length > 0 ? args[0] : "epaga";

        AuthorHistoryService service = new AuthorHistoryService();

        List<String> history = service.getAuthorHistory(author);

        history.forEach(System.out::println);
    }
}