package com.momos.momos.controller;

import com.momos.momos.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmailController {

@Autowired
private EmailService emailService;

@GetMapping("/getemail/{email}")
public ResponseEntity<String>getEmail(@PathVariable String email )  {
   return ResponseEntity.ok().body(emailService.fetchEmail(email));


}
}
