package com.example.bmi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText editWeight , editHeightFt , editHeightINc;
        Button btnCalculate;
        TextView txtResult;
        LinearLayout LLmain;

        editWeight = findViewById(R.id.editWeight);
        editHeightFt = findViewById(R.id.edittHeightFt);
        editHeightINc = findViewById(R.id.editHeightInc);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);
        LLmain = findViewById(R.id.LLmain);


        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               int wt = Integer.parseInt(editWeight.getText().toString());
                int ft = Integer.parseInt(editHeightFt.getText().toString());
                int in = Integer.parseInt(editHeightINc.getText().toString());


                int totalIn = ft * 12 + in;

                double totalCm = totalIn * 2.53;

                double totalM = totalCm/100;

                double bmi = wt/(totalM*totalM);

                if(bmi>25){
                    txtResult.setText("You are Overweight");
                    LLmain.setBackgroundColor(getResources().getColor(R.color.red));
                }
                else if(bmi<18){
                    txtResult.setText("you are Underweight");
                    LLmain.setBackgroundColor(getResources().getColor(R.color.yellow));
                }
                else{
                    txtResult.setText("You are Healthy");
                    LLmain.setBackgroundColor(getResources().getColor(R.color.green));
                }
            }
        });
    }
}