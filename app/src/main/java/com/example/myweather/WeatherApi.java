package com.example.myweather;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherApi {

    @GET("data/2.5/weather")
    Call<String> getWeather(
            @Query("q") String city,
            @Query("appid") String key,
            @Query("units") String units
    );
}
