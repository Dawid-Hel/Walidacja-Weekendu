package com.example.walidacjaweekendu;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainActivity extends AppCompatActivity {

    private DatePicker datePicker;
    private TimePicker timePicker;
    private Button btnConfirm;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        datePicker = findViewById(R.id.datePicker);
        btnConfirm = findViewById(R.id.btnConfirm);
        tvResult = findViewById(R.id.tvResult);

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkDate();
            }
        });
    }

    private void checkDate() {
        // 1. Pobranie danych z DatePicker
        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth(); // Uwaga: zwraca 0-11
        int year = datePicker.getYear();

        LocalDate selectedDate = LocalDate.of(year, month + 1, day);
        DayOfWeek dzien = selectedDate.getDayOfWeek();
        LocalDate now = LocalDate.now();

        if (dzien == DayOfWeek.SATURDAY || dzien == DayOfWeek.SUNDAY){
            String message = "W weekendy nie przyjmujemy rezerwacji!";
            tvResult.setText(message);
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }

    }
}