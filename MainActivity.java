package com.example.student_registration;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText eduse, pass, addr, age, dob;
    RadioGroup rg;
    RadioButton rb;
    Spinner state;
    Button btnsbt;
    TextView res;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_main);

        // Connect XML components
        eduse = findViewById(R.id.eduse);
        pass = findViewById(R.id.pass);
        addr = findViewById(R.id.addr);
        age = findViewById(R.id.age);
        dob = findViewById(R.id.dob);

        rg = findViewById(R.id.rg);
        state = findViewById(R.id.state);

        btnsbt = findViewById(R.id.btnsbt);
        res = findViewById(R.id.res);

        // State Spinner
        String[] states = {
                "Select State",
                "Maharashtra",
                "Karnataka",
                "Goa",
                "Gujarat",
                "Kerala"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                states
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        state.setAdapter(adapter);

        // Date Picker
        dob.setOnClickListener(v -> {

            Calendar c = Calendar.getInstance();

            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dp = new DatePickerDialog(
                    MainActivity.this,
                    (view, year1, month1, day1) -> {

                        dob.setText(
                                day1 + "/" + (month1 + 1) + "/" + year1
                        );

                    },
                    year,
                    month,
                    day
            );

            dp.show();
        });

        // Submit Button
        btnsbt.setOnClickListener(v -> {

            String user = eduse.getText().toString();

            String password = pass.getText().toString();

            String address = addr.getText().toString();

            String ag = age.getText().toString();

            String date = dob.getText().toString();

            // Get selected gender
            int id = rg.getCheckedRadioButtonId();

            String gender;

            if (id != -1) {

                rb = findViewById(id);

                gender = rb.getText().toString();

            } else {

                gender = "Not Selected";

            }

            // Get selected state
            String st = state.getSelectedItem().toString();

            // Display all data
            res.setText(
                    "Username: " + user +
                            "\nPassword: " + password +
                            "\nAddress: " + address +
                            "\nGender: " + gender +
                            "\nAge: " + ag +
                            "\nDate of Birth: " + date +
                            "\nState: " + st
            );
        });

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars()
                            );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
    }
}
