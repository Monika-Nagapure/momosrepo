package com.momos.momos.controller;

import com.momos.momos.service.MomosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MomosController {

    @Autowired
    private MomosService momosService;

    @GetMapping("/starts-with")
    public ResponseEntity<List<String>> getUsers(@RequestParam String usernames) {
        List<String> users = momosService.fetchUsers(usernames);
        return ResponseEntity.ok(users);
    }
}



