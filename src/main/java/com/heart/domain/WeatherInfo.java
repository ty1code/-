package com.heart.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class WeatherInfo {
    private String status;
    private String count;
    private String info;
    private String infocode;

    @JsonProperty("lives")
    private List<WeatherLive> weatherLives;

    @JsonProperty("forecasts")
    private List<WeatherForecast> weatherForecasts;

    @Data
    public static class WeatherLive {
        private String province;
        private String city;
        private String adcode;
        private String weather;
        private String temperature;
        private String winddirection;
        private String windpower;
        private String humidity;
        private String reporttime;
    }

    @Data
    public static class WeatherForecast {
        private String city;
        private String adcode;
        private String province;
        private String reporttime;

        @JsonProperty("casts")
        private List<WeatherCast> weatherCasts;

        @Data
        public static class WeatherCast {
            private String date;
            private String week;
            private String dayweather;
            private String nightweather;
            private String daytemp;
            private String nighttemp;
            private String daywind;
            private String nightwind;
            private String daypower;
            private String nightpower;
        }
    }
}
