package com.example.vega.kaktus;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;

public class jenis extends AppCompatActivity {

    Button liar,hias,back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act_jenis);

        liar = (Button) findViewById(R.id.kaktusliar);
        hias = (Button) findViewById(R.id.kaktushias);
        back = (Button) findViewById(R.id.back);

        liar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent liar = new Intent(jenis.this, liar.class);
                startActivity(liar);
            }
        });

        hias.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent hias = new Intent(jenis.this, hias.class);
                startActivity(hias);
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent back = new Intent(jenis.this,MainActivity.class);
                startActivity(back);
            }
        });
    }

    @Override
    public void onBackPressed() {
        finish();
        Intent back = new Intent(jenis.this,MainActivity.class);
        startActivity(back);
    }
}