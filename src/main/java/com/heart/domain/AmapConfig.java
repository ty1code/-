package com.heart.domain;

import org.springframework.stereotype.Component;

//天气预报
@Component
public class AmapConfig {
    private String Key="5f64ad948387506c41572289b6c695f8";
    private String WeatherUrl="https://restapi.amap.com/v3/weather/weatherInfo";

    @Override
    public String toString() {
        return "AmapConfig{" +
                "key='" + Key + '\'' +
                ", WeatherUrl='" + WeatherUrl + '\'' +
                '}';
    }

    public String getKey() {
        return Key;
    }

    public void setKey(String key) {
        this.Key = key;
    }

    public String getWeatherUrl() {
        return WeatherUrl;
    }

    public void setWeatherUrl(String weatherUrl) {
        WeatherUrl = weatherUrl;
    }
}
