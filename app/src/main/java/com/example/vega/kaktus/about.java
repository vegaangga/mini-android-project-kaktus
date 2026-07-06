package com.example.vega.kaktus;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;

public class about extends AppCompatActivity {

    Button back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act_about);

        back = (Button) findViewById(R.id.back);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent back = new Intent(about.this,MainActivity.class);
                startActivity(back);
            }
        });
    }

    @Override
    public void onBackPressed() {
        finish();
        Intent back = new Intent(about.this,MainActivity.class);
        startActivity(back);
    }
}