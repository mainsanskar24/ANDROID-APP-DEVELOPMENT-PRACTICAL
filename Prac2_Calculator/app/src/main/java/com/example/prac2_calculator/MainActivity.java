package com.example.prac2_calculator;

import android.os.Bundle;
import android.view.View;

import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {

    EditText firstnumber, secondnumber;
    Button add, sub, div, mul, history, clear;
    TextView output;
    static ArrayList<String> historyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        firstnumber=findViewById(R.id.firstnumber);
        secondnumber=findViewById(R.id.secondnumber);
        add=findViewById(R.id.add);
        sub=findViewById(R.id.sub);
        div=findViewById(R.id.div);
        mul=findViewById(R.id.mul);
        history=findViewById(R.id.history);
        clear=findViewById(R.id.clear);
        output=findViewById(R.id.output);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a=Double.parseDouble(firstnumber.getText().toString());
                Double b=Double.parseDouble(secondnumber.getText().toString());
                Double sum=a+b;
                String c=Double.toString(sum);
                output.setText(c);
                historyList.add(a + " + " + b + " = " + sum);
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a=Double.parseDouble(firstnumber.getText().toString());
                Double b=Double.parseDouble(secondnumber.getText().toString());
                Double sum=a-b;
                String c=String.valueOf(sum);
                output.setText(c);
                historyList.add(a + " - " + b + " = " + sum);
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a = Double.parseDouble(firstnumber.getText().toString());
                Double b = Double.parseDouble(secondnumber.getText().toString());
                if (b == 0) {
                    output.setText("Invalid!! Denominator cannot be zero.");
                }
                else {
                    Double sum=a/b;
                    String c=String.valueOf(sum);
                    output.setText(c);
                    historyList.add(a + " / " + b + " = " + sum);
                }
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a = Double.parseDouble(firstnumber.getText().toString());
                Double b = Double.parseDouble(secondnumber.getText().toString());
                Double sum=a*b;
                String c=String.valueOf(sum);
                output.setText(c);
                historyList.add(a + " * " + b + " = " + sum);
            }
        });

        history.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String data = "";

                for (String item : historyList) {
                    data = data + item + "\n";
                }

                if (historyList.isEmpty()) {
                    output.setText("No History Available");
                }
                else {
                    output.setText(data);
                }
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                historyList.clear();

                output.setText("History Cleared");
            }
        });
    }
}