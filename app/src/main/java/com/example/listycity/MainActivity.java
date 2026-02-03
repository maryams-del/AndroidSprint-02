package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    Button addCity,deleteCity,confirmAddCity;
    boolean deleting = false;
    EditText cityToAdd;
    LinearLayout addCityBar;
    int selectedCity = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list); // find ref to listview, assign it to city list
        addCity = findViewById(R.id.button_addCity);
        deleteCity = findViewById(R.id.button_deleteCity);
        cityToAdd = findViewById(R.id.cityInput);
        confirmAddCity = findViewById(R.id.confirmAddCity);
        addCityBar = findViewById(R.id.addCityBar);

        String []cities = {"Edmonton","Vancouver", "Moscow"};

        dataList = new ArrayList<>(); //create an array list
        dataList.addAll(Arrays.asList(cities)); //add the string we created to that list.

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);

        cityList.setAdapter(cityAdapter);
        cityList.setOnItemClickListener((parent, view, position, id) ->
        {
            selectedCity = position;
        });

        addCity.setOnClickListener(v -> {
            addCityBar.setVisibility(View.VISIBLE);
            cityToAdd.setText("");
            deleting = false;
        });

        confirmAddCity.setOnClickListener(v -> {
            String cityName = cityToAdd.getText().toString().trim();
            if (!cityName.isEmpty()) {
                dataList.add(cityName);
                cityAdapter.notifyDataSetChanged();
                addCityBar.setVisibility(View.GONE);
            }
        });

        deleteCity.setOnClickListener(v -> {
            deleting = true;
            addCityBar.setVisibility(View.GONE);
        });

        cityList.setOnItemClickListener((parent, view, position, id) -> {

            if (deleting) {
                dataList.remove(position);
                cityAdapter.notifyDataSetChanged();
                deleting = false;
            }
        });

    }




}