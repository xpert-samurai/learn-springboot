/**
 * FILE: LearningSpringBoot.java
 * PURPOSE: My notes on Java and Spring Boot fundamentals.
 */

package com.amanat.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@SpringBootApplication // TOPIC 1: The Entry Point. This annotation enables auto-configuration and component scanning.
public class LearningSpringBoot {

    public static void main(String[] args) {
        // In Java, every app starts with public static void main.
        // SpringApplication.run launches the Spring context.
        SpringApplication.run(LearningSpringBoot.class, args);
        System.out.println("1. Spring Boot Application Started!");
    }
}

// TOPIC 2: Java Classes & Encapsulation
// Using private fields with Getters/Setters (standard Java "POJO" pattern).
class Project {
    private String name;
    private String techStack;

    public Project(String name, String techStack) {
        this.name = name;
        this.techStack = techStack;
    }

    public String getName() { return name; }
}

// TOPIC 3: Dependency Injection (DI) & @Service
// Instead of creating objects with 'new', Spring manages them for us.
@Service 
class JobService {
    public String getJobStatus() {
        return "Software Engineer at Equilend - Active";
    }
}

// TOPIC 4: REST Controller & Request Mapping
// This turns a class into a web handler that listens for HTTP requests.
@RestController
@RequestMapping("/api/v1") // Base path for all endpoints in this class
class MyController {

    // TOPIC 5: Autowiring
    // Spring "injects" the JobService instance here automatically.
    @Autowired
    private JobService jobService;

    // TOPIC 6: GET Mapping & Path Variables
    // Access this at: http://localhost:8080/api/v1/greet/Amanat
    @GetMapping("/greet/{name}")
    public String sayHello(@PathVariable String name) {
        return "Hello " + name + "! Status: " + jobService.getJobStatus();
    }

    // TOPIC 7: POST Mapping & @RequestBody
    // Used to receive data (usually JSON) from a client.
    @PostMapping("/project")
    public String addProject(@RequestBody Project project) {
        return "Project " + project.getName() + " saved successfully!";
    }

    // TOPIC 8: Collections (List/Map)
    // Java's equivalent to Dart's Lists and Maps.
    @GetMapping("/skills")
    public List<String> getSkills() {
        List<String> skills = new ArrayList<>();
        skills.add("Java");
        skills.add("Spring Boot");
        skills.add("RAG Systems");
        return skills;
    }

    // TOPIC 9: Exception Handling
    // In Spring, we can catch errors globally so the app doesn't crash.
    @ExceptionHandler(RuntimeException.class)
    public String handleErrors(RuntimeException e) {
        return "Oops! Something went wrong: " + e.getMessage();
    }
}

// TOPIC 10: Interfaces (Abstraction)
// Defining what a class *must* do. Essential for the "Repository" pattern.
interface DataProvider {
    List<String> fetchData();
}

class DatabaseProvider implements DataProvider {
    @Override
    public List<String> fetchData() {
        // Imagine fetching from SQL here
        return Arrays.asList("Data 1", "Data 2");
    }
}
