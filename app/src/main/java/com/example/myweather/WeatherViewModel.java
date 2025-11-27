package com.example.myweather;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class WeatherViewModel extends ViewModel {

    private WetaherRepository repo;
    public MutableLiveData<WeatherModel> weatherData = new MutableLiveData<>();

    public WeatherViewModel(){
        repo = new WetaherRepository();
    }

    public void fetchWeather(String city){
        repo.getWeather(city).observeForever(model -> {
            weatherData.setValue(model);
        });
    }
}
