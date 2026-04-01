package com.monjurul.attendanceapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SheetListActivity extends AppCompatActivity {

    private ListView sheetlist;
    private ArrayAdapter adapter;
    private ArrayList <String>listItems=new ArrayList();
    private long cid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sheet_list);


       cid=getIntent().getLongExtra("cid",-1);
        loadListItem();

        sheetlist=findViewById(R.id.sheetlist);
        adapter=new ArrayAdapter(this,R.layout.sheet_list,R.id.date_list_item,listItems);
        sheetlist.setAdapter(adapter);

        sheetlist.setOnItemClickListener((parent, view, position, id) -> openSheetActivity(position));



    }

    private void openSheetActivity(int position) {

        long []idArray=getIntent().getLongArrayExtra("idArray");
        int []rollArray=getIntent().getIntArrayExtra("rollArray");
        String []nameArray=getIntent().getStringArrayExtra("nameArray");

        Intent intent=new Intent(this,sheetActivity.class);

        intent.putExtra("idArray",idArray);
        intent.putExtra("rollArray",rollArray);
        intent.putExtra("nameArray",nameArray);
        intent.putExtra("month",listItems.get(position));

        startActivity(intent);

    }

    private void loadListItem() {

        Cursor cursor=new DbHelper(this).getDistinctMonth(cid);
        while (cursor.moveToNext()){
            @SuppressLint("Range")
            String date=cursor.getString(cursor.getColumnIndex(DbHelper.DATE_KEY));
            listItems.add(date.substring(3));
        }

    }
}