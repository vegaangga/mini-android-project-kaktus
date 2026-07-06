package com.example.vega.kaktus;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;

public class detail extends AppCompatActivity {
    protected Cursor cursor;
    DataHelper dbHelper;
    ImageButton ton2;
    ImageView gbr;
    TextView text1, text2, text3, text4, text5;
    SQLiteDatabase db;
    public Context context;
    int [] resgbr;
    String videonyaa;
    int [] resvid;
    MediaController media_Controller;
    DisplayMetrics dm;
    VideoView videoViewSaya;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act_rincian);

        resgbr = new int[]{
                R.drawable.kk,
                R.drawable.kkk
        };
        resvid = new int[]{
                R.raw.everytime,
                R.raw.everytime
        };

        //dbHelper = new DataHelper(this);
        text1 = (TextView) findViewById(R.id.txt1);
        text2 = (TextView) findViewById(R.id.txt2);

        db = (new DataHelper(this)).getWritableDatabase();
        Intent iIdentifikasi = getIntent();
        String msg_nat = iIdentifikasi.getStringExtra("namat");
        final String msg_des = iIdentifikasi.getStringExtra("des");
        text1.setText(msg_nat);
        text2.setText(msg_des);


        final String id = iIdentifikasi.getStringExtra("id");
        final int mid = Integer.parseInt(id);
        gbr = (ImageView) findViewById(R.id.gbr);
        gbr.setImageResource(resgbr[mid]);

        videoViewSaya = (VideoView) findViewById(R.id.videonyaa);
        media_Controller = new MediaController(this);
        dm = new DisplayMetrics();

        // ambil ukuran layar
        this.getWindowManager().getDefaultDisplay().getMetrics(dm);
        int height = dm.heightPixels;
        int width = dm.widthPixels;

        // lebar dan tinggi video view diberi nilai agar menyesuaikan ukuran layout
        videoViewSaya.setMinimumWidth(width);
        videoViewSaya.setMinimumHeight(height);

        // kontroler video
        //final int mid = Integer.parseInt(videonyaa);
        videoViewSaya.setMediaController(media_Controller);
        videoViewSaya.setVideoPath("android.resource://"+getPackageName()+"/raw/"+resvid[mid]);

        // mulai
        //videoViewSaya.start();

        ton2 = (ImageButton) findViewById(R.id.back);
        ton2.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View arg0) {
                // TODO Auto-generated method stub
                finish();

            }
        });

    }

    @Override
    public void onBackPressed() {
        finish();
        Intent back = new Intent(detail.this,jenis.class);
        startActivity(back);
    }
}