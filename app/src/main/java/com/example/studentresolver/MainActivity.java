package com.example.studentresolver;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    @SuppressLint("Range")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Uri uri = Uri.parse("content://com.example.studentprovider.provider/students");
        ContentResolver cr = getContentResolver();

        Cursor c = cr.query(uri,null,null,null,"name");
        if (c.moveToFirst()) {
            do{
                Toast.makeText(this,
                        c.getString(c.getColumnIndex("_id")) +
                                ", " +  c.getString(c.getColumnIndex("name")) +
                                ", " + c.getString(c.getColumnIndex("grade")),
                        Toast.LENGTH_SHORT).show();
            } while (c.moveToNext());

        }

    }
}