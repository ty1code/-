package com.heart.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.heart.mapper.RecordMapper;
import com.heart.util.JwtUtls;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.net.URL;

@RestController
@CrossOrigin
@Slf4j
public class MbtiQuestion {
    @Autowired
    RecordMapper recordMapper;

//    @Autowired
//    private HttpServletRequest req;


    //获取问题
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

    //提交答案
    @PostMapping("/answer")
    public StringBuffer answer(String answer,HttpServletRequest req) throws Exception{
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
        log.info("mbti:{}",response);

        //保存mbti记录
        String json = String.valueOf(response);
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(json);
        // 获取alphabet的值
        String alphabet = rootNode.get("result").get("alphabet").asText();

        //解析token
        String jwt = req.getHeader("token");
        Claims claims = JwtUtls.parseJWT(jwt);
        recordMapper.mbtiRecord((int) claims.get("userid"),alphabet, LocalDateTime.now());
        log.info("用户的mbti: {}",alphabet); // 输出: ENTJ
        return response;
    }
}
