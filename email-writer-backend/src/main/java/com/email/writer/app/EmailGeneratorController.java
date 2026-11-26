package com.email.writer.app;

import lombok.AllArgsConstructor; //automatically generates a constructor containing all fields in the class.
import org.springframework.http.ResponseEntity;//represents an HTTP response.
import org.springframework.web.bind.annotation.*;//This imports Spring's web/REST annotations.

@RestController
@RequestMapping("/api/email")//This establishes a base URL for all endpoints inside this controller.
@AllArgsConstructor
@CrossOrigin(origins = "*")//This controls CORS.(Cross-Origin Resource Sharing)
public class EmailGeneratorController //this class controls the HTTP/API side of your email generator.
{
    private final EmailGeneratorService emailGeneratorService;
    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest)
    {
        String response = emailGeneratorService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(response);
    }
}
