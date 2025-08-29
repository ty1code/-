package com.heart.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.heart.domain.AmapConfig;
import com.heart.domain.WeatherInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WeatherService {

    @Autowired
    private AmapConfig amapConfig;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * 获取实时天气
     *
     * @param cityCode 城市编码
     * @return 天气信息
     */
    public WeatherInfo getRealtimeWeather(String cityCode) {
        String url = amapConfig.getWeatherUrl() + "?key={key}&city={city}&extensions=base";
        Map<String, String> params = new HashMap<>();
        params.put("key", amapConfig.getKey());
        params.put("city", cityCode);

        String result = restTemplate.getForObject(url, String.class, params);
        try {
            return objectMapper.readValue(result, WeatherInfo.class);
        } catch (Exception e) {
            throw new RuntimeException("解析天气数据失败", e);
        }
    }

    /**
     * 获取天气预报
     *
     * @param cityCode 城市编码
     * @return 天气信息
     */
    public WeatherInfo getWeatherForecast(String cityCode) {
        String url = amapConfig.getWeatherUrl() + "?key={key}&city={city}&extensions=all";
        Map<String, String> params = new HashMap<>();
        params.put("key", amapConfig.getKey());
        params.put("city", cityCode);

        String result = restTemplate.getForObject(url, String.class, params);
        try {
            return objectMapper.readValue(result, WeatherInfo.class);
        } catch (Exception e) {
            throw new RuntimeException("解析天气数据失败", e);
        }
    }

}
