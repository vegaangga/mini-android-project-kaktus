package com.example.vega.kaktus;

import android.content.DialogInterface;
import android.content.Intent;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button c,d,e,f,g;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        c = (Button) findViewById(R.id.jenis);
        d = (Button) findViewById(R.id.quiz);
        e = (Button) findViewById(R.id.about);
        f = (Button) findViewById(R.id.help);
        g = (Button) findViewById(R.id.exit);

        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent c = new Intent(MainActivity.this, jenis.class);
                startActivity(c);
            }
        });
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent d = new Intent(MainActivity.this, quiz.class);
                startActivity(d);
            }
        });
        e.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent e = new Intent(MainActivity.this, about.class);
                startActivity(e);
            }
        });
        f.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent f = new Intent(MainActivity.this, help.class);
                startActivity(f);
            }
        });
    }
    public void exit (View view){
        new AlertDialog.Builder(this)
                .setMessage("Apakah Anda Yakin Keluar Dari Aplikasi ?")
                .setCancelable(false)
                .setPositiveButton("YA", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        MainActivity.this.finish();
                        moveTaskToBack(true);
                        System.exit(0);
                    }
                })
                .setNegativeButton("TIDAK", null)
                .show();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setMessage("Apakah Anda Yakin Keluar Dari Aplikasi ?")
                .setCancelable(false)
                .setPositiveButton("YA", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        MainActivity.this.finish();
                        moveTaskToBack(true);
                        System.exit(0);
                    }
                })
                .setNegativeButton("TIDAK", null)
                .show();
    }
}