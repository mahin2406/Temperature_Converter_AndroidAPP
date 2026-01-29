package com.example.temperature_converter;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import com.example.temperature_converter.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.convertButton.setOnClickListener(v -> {
            String f_Str = binding.editFahrenheit.getText().toString();
            String c_Str = binding.editCelsius.getText().toString();

            try {
                //If F is filled it convert to C- even if C is filled it will convert the value of F in to C
                if (!f_Str.isEmpty()) {
                    double f = Double.parseDouble(f_Str);
                    double c = (f - 32) * 5.0 / 9.0;
                    binding.editCelsius.setText(String.format("%.1f", c));
                }
                //If F is empty and there is value in C than it will convert into F
                else if (!c_Str.isEmpty()) {
                    double c = Double.parseDouble(c_Str);
                    double f = (c * 9.0 / 5.0) + 32;
                    binding.editFahrenheit.setText(String.format("%.1f", f));
                }
                //if both are blank than will do nothing
            } catch (NumberFormatException e) {
                //do nothing for invalid values.
            }
        });
    }
}