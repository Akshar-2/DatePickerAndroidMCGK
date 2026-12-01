package com.example.datepicker;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import java.util.Calendar;
import com.example.datepicker.R;

public class MainActivity extends AppCompatActivity {

    Button btnShowDialog;
    TextView tvSelectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShowDialog = findViewById(R.id.btnShowDialog);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);

        btnShowDialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                int year = 2022;
                int month = 1; //
                int day = 22;

                DatePickerDialog dialog = new DatePickerDialog(
                        MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int y, int m, int d) {
                                tvSelectedDate.setText("Selected: " + d + "/" + (m+1) + "/" + y);
                            }
                        },
                        year, month, day);
                dialog.show();
            }
        });
    }
}