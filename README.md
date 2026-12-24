## Author History

A Java application that retrieves author information and articles from the Hackerrank rest apis

## Requirements
- Java 21
- Maven
- Internet connection for live API requests

## Build

mvn clean compile

## Run 

mvn exec:java -Dexec.mainClass=com.example.Main -Dexec.args=saintamh

Replace saintamh with the required author username

##  Run Tests

mvn clean test

## Features
- Retrieves author biography information.
- Retrieves articles across multiple pages.
- Uses story_title when title is null or empty
- Skips articles when both title fields are missing
- Handles unsuccesful HTTP responses.

## Project structure
- ArticleApiClient: Handles HTTP requests and JSON parsing
- AuthorHistoryService: Contains the author history logic
- Main: Application Enty Point
- AuthorHistoryServiceTest: tests title selection rules.

## AI Tools
None

## Known Limitations
- The application depends on the external API being available,.
- Unit tests focus on title selection logic.
- Live API results may change over time.
- Requests are processed sequentially.