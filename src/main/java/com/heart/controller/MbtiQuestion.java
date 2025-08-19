package com.heart.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.net.URL;

@RestController
@CrossOrigin
public class MbtiQuestion {

    @GetMapping("/mbtique")
    public StringBuffer question() throws Exception{
        String apiKey = "73f5844f468af59be6fbfe1018886282";
        String apiUrl = "http://apis.juhe.cn/fapig/character_test/questions";

        HashMap<String, String> map = new HashMap<>();
        map.put("key", apiKey);
        map.put("level", "senior");

        URL ques = new URL(String.format("%s?%s", apiUrl, params(map)));
        BufferedReader in = new BufferedReader(new InputStreamReader((ques.openConnection()).getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        System.out.println(response);
        return response;

    }
    public static String params(Map<String, String> map) {
        return map.entrySet().stream()
                .map(entry -> {
                    try {
                        return entry.getKey() + "=" + URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                        return entry.getKey() + "=" + entry.getValue();
                    }
                })
                .collect(Collectors.joining("&"));
    }

    @PostMapping("/answer")
    public StringBuffer answer(String answer) throws Exception{
        //System.out.println(answer);
        String apiKey = "73f5844f468af59be6fbfe1018886282";
        String apiUrl = "http://apis.juhe.cn/fapig/character_test/analysis";


        HashMap<String, String> map = new HashMap<>();
        map.put("key", apiKey);
        map.put("answers", answer);

        URL an = new URL(String.format("%s?%s", apiUrl, params(map)));
        BufferedReader in = new BufferedReader(new InputStreamReader((an.openConnection()).getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        System.out.println(response);
        return response;
    }
}
