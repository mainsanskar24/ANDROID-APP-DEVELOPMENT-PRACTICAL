
package com.example.prac1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText FirstText, SecText;
    Button compare;
    TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FirstText = findViewById(R.id.FirstText);
        SecText = findViewById(R.id.SecText);
        compare = findViewById(R.id.compare);
        text = findViewById(R.id.text);

        compare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String first = FirstText.getText().toString();
                String second = SecText.getText().toString();

                if (first.equals(second)) {
                    text.setText("Both are Same");
                }
                else {
                    text.setText("Both are Different");
                }
            }
        });
    }
}
