package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etFirstValue, etSecondValue;
    TextView tvAns;
    Button add,Sub,Mul,Divide;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etFirstValue =findViewById(R.id.etFirstValue);
        etSecondValue=findViewById(R.id.etSecondValue);
        tvAns =findViewById(R.id.tvAns);
        add =findViewById(R.id.btnAdd);
        Sub=findViewById(R.id.btnSub);
        Mul =findViewById(R.id.btnMul);
        Divide =findViewById(R.id.btnDiv);


        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double firstValue, secValue, ans;

                firstValue = Double.parseDouble(etFirstValue.getText().toString());
                secValue = Double.parseDouble(etSecondValue.getText().toString());

                ans = firstValue + secValue;

                tvAns.setText("Answer is " + ans);
            }
        });

        Sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double firstValue, secValue, ans;

                firstValue = Double.parseDouble(etFirstValue.getText().toString());
                secValue = Double.parseDouble(etSecondValue.getText().toString());

                ans = firstValue - secValue;

                tvAns.setText("Answer is " + ans);
            }
        });

        Mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double firstValue, secValue, ans;

                firstValue = Double.parseDouble(etFirstValue.getText().toString());
                secValue = Double.parseDouble(etSecondValue.getText().toString());

                ans = firstValue * secValue;

                tvAns.setText("Answer is " + ans);
            }
        });

        Divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double firstValue, secValue, ans;

                firstValue = Double.parseDouble(etFirstValue.getText().toString());
                secValue = Double.parseDouble(etSecondValue.getText().toString());

                if (secValue == 0) {
                    tvAns.setText("Error: Division by zero");
                } else {
                    ans = firstValue / secValue;
                    tvAns.setText("Answer is " + ans);
                }
            }
        });



    }
}