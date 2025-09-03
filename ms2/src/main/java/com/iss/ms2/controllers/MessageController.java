package com.iss.ms2.controllers;

import org.apache.http.client.methods.RequestBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class MessageController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/message")
    public Map<String, String> getMessage(){
        return Map.of("message", "ms2 message success");
    }

    @GetMapping("/ms1")
    public Map<String, String> callingMs1(){
        String url = "http://ms1/api/message";
        Map<String, String> response = restTemplate.getForObject(url, Map.class);
        System.out.println(response);
        return Map.of("message", "ms2 successfully called ms1",
                "response", response.get("message").toString());
    }

}
