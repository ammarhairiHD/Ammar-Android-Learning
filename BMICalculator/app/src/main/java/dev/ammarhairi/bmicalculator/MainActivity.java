package dev.ammarhairi.bmicalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    // Class variables; are also called 'Fields'
    private TextView resultText;
    private Button calculate;
    private RadioButton male;
    private RadioButton female;
    private EditText age;
    private EditText feet;
    private EditText inches;
    private EditText weimyDecimalFormatter = new DecimalFormat("0.00");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViews();
        setupButtonClickListener();
    }

    private void findViews() {
        resultText = findViewById(R.id.text_view_result);
        male = findViewById(R.id.radio_button_male);
        female = findViewById(R.id.radio_button_female);
        age = findViewById(R.id.age);
        feet = findViewById(R.id.feet);
        inches = findViewById(R.id.inches);
        weight = findViewById(R.id.weight);
        calculate = findViewById(R.id.button_calculate);
    }

    private void setupButtonClickListener() {
        calculate.setOnClickListener((v) -> {
                double bmiResult =calculateBMI();

                String ageText = age.getText().toString();
                int age = Integer.parseInt(ageText);

                if (age >= 18 ) {
                    displayResult(bmiResult);
                } else {
                    displayGuidance(bmiResult);
                }


        });
    }

    private double calculateBMI() {
        String feetText = feet.getText().toString();
        String inchesText = inches.getText().toString();
        String weightText = weight.getText().toString();

        int feet = Integer.parseInt(feetText);
        int inches = Integer.parseInt(inchesText);
        double weight = Double.parseDouble(weightText);

        int totalInches = (feet * 12) + inches;

        //Height in meter
        double heightInMeter = totalInches * 0.0254;

        //BMI formula
        return weight / (heightInMeter * heightInMeter);
        }

        private void displayResult(double bmi) {
            String results = myDecimalFormatter.format(bmi);

            String fullResultString;

            if (bmi < 18.5) {
                fullResultString = results + " - You are underweight";
            } else if ( bmi > 25) {
                fullResultString = results + " - You are overweight";
            } else {
                fullResultString = results + " - You are a healthy weight";
            }

            resultText.setText(fullResultString);
        }

    private void displayGuidance(double bmi) {
        String results = myDecimalFormatter.format(bmi);
        String fullResultString;
        if (male.isChecked()) {
            // Display boy guidance
            fullResultString = results + " Under 18, please consult with your doctor for boys";
        } else if (female.isChecked()) {
            // Display girl guidance
            fullResultString = results + " Under 18, please consult with your doctor for girls";
        } else {
            // Display General Guidance
            fullResultString = results + " Under 18, please consult with your doctor";
        }

        resultText.setText(fullResultString);
    }

}