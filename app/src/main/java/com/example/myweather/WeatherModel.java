package com.example.myweather;

public class WeatherModel {

    public String city;
    public float temperature;
    public float windSpeed;
    public int humidity;
    public String icon;

    public WeatherModel(String city, float temperature, float windSpeed, int humidity, String icon){
        this.city = city;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.humidity = humidity;
        this.icon = icon;
    }
}
