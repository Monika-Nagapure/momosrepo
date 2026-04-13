package com.momos.momos.service;

import com.momos.momos.client.MomosFeignClient;
import com.momos.momos.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MomosService {

@Autowired
private MomosFeignClient momosFeignClient;

public List<String> fetchUsers(String usernames) {

    if (usernames == null || usernames.isEmpty()) {
        throw new BadRequestException("Alphabet cannot be empty");
    }

    //Fetching data from other microservice through feign client
    List<String> users = momosFeignClient.getUsersByAlphabet();

    return users.stream()
            .filter(name -> name.toLowerCase().startsWith(usernames.toLowerCase()))
            .collect(Collectors.toList());
    }
}

