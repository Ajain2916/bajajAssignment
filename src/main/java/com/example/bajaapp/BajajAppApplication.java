package com.example.bajaapp;

import com.example.bajaapp.dto.GenerateWebhookResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class BajajAppApplication implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();

    public static void main(String[] args) {
        SpringApplication.run(BajajAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Step 1: Generate webhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> req = new HashMap<>();
        req.put("name", "Akshat Jain");
        req.put("regNo", "22BIT0355"); 
        req.put("email", "akshat.jain2022a@vitstudent.ac.in");

        ResponseEntity<GenerateWebhookResponse> response =
                restTemplate.postForEntity(url, req, GenerateWebhookResponse.class);

        String webhook = response.getBody().getWebhook();
        String token = response.getBody().getAccessToken();

        System.out.println("Webhook: " + webhook);
        System.out.println("Token: " + token);

       
        String finalQuery =
                "SELECT d.department_name, SUM(p.amount) AS total_payment " +
                "FROM department d " +
                "JOIN employee e ON d.department_id = e.department " +
                "JOIN payments p ON e.emp_id = p.emp_id " +
                "GROUP BY d.department_name " +
                "ORDER BY total_payment DESC;";

        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        Map<String, String> payload = new HashMap<>();
        payload.put("finalQuery", finalQuery);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(payload, headers);

        ResponseEntity<String> submission =
                restTemplate.postForEntity(webhook, entity, String.class);

        System.out.println("Submission Response: " + submission.getBody());
    }
}
