package dev.ammarhairi.inchesconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    private EditText inchesInput;
    private Button convertButton;
    private TextView convertResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        findViews();
        ClickedButton();
    }

    private void findViews() {
        inchesInput = findViewById(R.id.inches_input);
        convertButton = findViewById(R.id.convert_button);
        convertResult = findViewById(R.id.convert_result);
    }

    private void ClickedButton() {
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inchesToCM();
            }
        });
    }

    private void inchesToCM() {
        String inches = inchesInput.getText().toString();
        if (inches.isEmpty()) {
            Toast.makeText(this, "Please enter inches", Toast.LENGTH_SHORT).show();
        } else {
            continueCalculate(inches);
        }
    }

    private void continueCalculate(String inches) {
        double result = calculateResult(inches);
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        String resultString = decimalFormat.format(result);
        convertResult.setText(resultString + " cm");
    }

    private double calculateResult( String inch ) {
        int inchToInt = Integer.parseInt(inch);

        return inchToInt * 2.54;
    }


}