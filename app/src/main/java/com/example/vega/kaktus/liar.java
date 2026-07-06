package com.example.vega.kaktus;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class liar extends AppCompatActivity {
    String[] daftar;
    ListView ListView01;
    protected Cursor cursor;
    DataHelper dbcenter;
    public static liar ma;
    Button ton2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act_liar);
        ma = this;
        dbcenter = new DataHelper(this);
        RefreshList();

        ton2 = (Button) findViewById(R.id.back);
        ton2.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View arg0) {
                // TODO Auto-generated method stub
                finish();
                Intent back = new Intent(liar.this,jenis.class);
                startActivity(back);
            }
        });
    }

    public void RefreshList(){
        SQLiteDatabase db = dbcenter.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM kaktus where kat = 'liar'",null);
        daftar = new String[cursor.getCount()];
        cursor.moveToFirst();
        for (int cc=0; cc < cursor.getCount(); cc++){
            cursor.moveToPosition(cc);
            daftar[cc] = cursor.getString(2).toString();
        }
        ListView01 = (ListView)findViewById(R.id.listView1);
        ListView01.setAdapter(new ArrayAdapter(this, android.R.layout.simple_list_item_1, daftar));
        ListView01.setSelected(true);
        ListView01.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                detail(position);
            }
        });
        ((ArrayAdapter)ListView01.getAdapter()).notifyDataSetInvalidated();
    }
    public void detail(int position) {
        int im = 0;
        String id = ""+position;
        String nat = "";
        String des = "";

        if (cursor.moveToFirst()) {
            cursor.moveToPosition(position);
            //im = cursor.getInt(cursor.getColumnIndex("img"));
            nat = cursor.getString(cursor.getColumnIndex("namat"));
            des = cursor.getString(cursor.getColumnIndex("des"));
        }

        Intent iIntent = new Intent(liar.this,detail.class);
        //iIntent.putExtra("dataIM", im);
        iIntent.putExtra("id", id);
        iIntent.putExtra("namat", nat);
        iIntent.putExtra("des",des);

        setResult(RESULT_OK, iIntent);
        startActivityForResult(iIntent, 99);
    }

    @Override
    public void onBackPressed() {
        finish();
        Intent back = new Intent(liar.this,jenis.class);
        startActivity(back);
    }
}
