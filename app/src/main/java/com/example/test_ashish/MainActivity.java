package com.example.test_ashish;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText edweight,edheightf,edheighti;
        Button btn;
        TextView result;
        LinearLayout l;
        edweight= findViewById(R.id.edweight);
        edheightf=findViewById(R.id.edheightf);
        edheighti=findViewById(R.id.edheighti);
        btn=findViewById(R.id.btn);
        result=findViewById(R.id.result);
        l=findViewById(R.id.main);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int w=Integer.parseInt(edweight.getText().toString());
                int hf=Integer.parseInt(edheightf.getText().toString());
                int hi=Integer.parseInt(edheighti.getText().toString());
                int th=hf*12 + hi;
                double total=(th*2.53)/100;
                double b=w/(total*total);
                if(b>25){
                    result.setText("OverWeight");
                    l.setBackgroundColor(getResources().getColor(R.color.over));
                }else if(b<18){
                    result.setText("UnderWeight");
                    l.setBackgroundColor(getResources().getColor(R.color.under));
                }else{
                    result.setText("Healthy");
                    l.setBackgroundColor(getResources().getColor(R.color.normal));
                }

            }
        });
    }
}