package com.example.myweather;

import androidx.lifecycle.MutableLiveData;

import org.json.JSONArray;
import org.json.JSONObject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WetaherRepository {

    private WeatherApi api;
    private String apiKey = "b4e27622238f7c0a20c11dd31db48df2";

    public WetaherRepository(){
        api = RetrofitClient.getClient().create(WeatherApi.class);
    }

    public MutableLiveData<WeatherModel> getWeather(String city){
        final MutableLiveData<WeatherModel> data = new MutableLiveData<>();

        Call<String> call = api.getWeather(city, apiKey, "metric");

        call.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                try{
                    if(response.isSuccessful() && response.body() != null){
                        JSONObject obj = new JSONObject(response.body());

                        String cityName = obj.getString("name");

                        JSONObject main = obj.getJSONObject("main");
                        float temp = (float) main.getDouble("temp");
                        int humidity = main.getInt("humidity");

                        JSONObject wind = obj.getJSONObject("wind");
                        float windSpeed = (float) wind.getDouble("speed");

                        JSONArray weatherArr = obj.getJSONArray("weather");
                        JSONObject wObj = weatherArr.getJSONObject(0);
                        String icon = wObj.getString("icon");

                        WeatherModel model = new WeatherModel(cityName, temp, windSpeed, humidity, icon);
                        data.setValue(model);
                    } else {
                        data.setValue(null);
                    }
                }
                catch (Exception e){
                    e.printStackTrace();
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                data.setValue(null);
            }
        });

        return data;
    }
}
