package com.example.myweather;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.myweather.WeatherViewModel;

public class MainActivity extends AppCompatActivity {

    private WeatherViewModel viewModel;
    private SearchView searchView;
    private ImageView imgWeather;
    private TextView txtCity, txtTemp, txtWind, txtHumidity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchView = findViewById(R.id.searchView);
        imgWeather = findViewById(R.id.imgWeather);
        txtCity = findViewById(R.id.txtCity);
        txtTemp = findViewById(R.id.txtTemp);
        txtWind = findViewById(R.id.txtWind);
        txtHumidity = findViewById(R.id.txtHumidity);

        viewModel = new ViewModelProvider(this).get(WeatherViewModel.class);

        viewModel.weatherData.observe(this, new Observer<WeatherModel>() {
            @Override
            public void onChanged(WeatherModel model) {
                if (model != null) {
                    txtCity.setText("City: " + model.city);
                    txtTemp.setText("Temperature: " + model.temperature + "°C");
                    txtWind.setText("Wind Speed: " + model.windSpeed + " m/s");
                    txtHumidity.setText("Humidity: " + model.humidity + "%");

                    setWeatherIcon(model.icon);
                }
            }
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                viewModel.fetchWeather(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private void setWeatherIcon(String icon) {
        if (icon.contains("01")) {
            imgWeather.setImageResource(R.drawable.sun);
        } else if (icon.contains("02") || icon.contains("03") || icon.contains("04")) {
            imgWeather.setImageResource(R.drawable.cloud);
        } else if (icon.contains("09") || icon.contains("10")) {
            imgWeather.setImageResource(R.drawable.rain);
        } else {
            imgWeather.setImageResource(R.drawable.cloud);
        }
    }
}