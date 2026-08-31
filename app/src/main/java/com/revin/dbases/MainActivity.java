package com.revin.dbases; // замени на свой пакет

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private DBHelper dbHelper;
    private SQLiteDatabase database;
    private Button btnShowPersons, btnShowLanguages, btnShowCompanies;
    private ListView listDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShowPersons = findViewById(R.id.btnShowPersons);
        btnShowLanguages = findViewById(R.id.btnShowLanguages);
        btnShowCompanies = findViewById(R.id.btnShowCompanies);
        listDB = findViewById(R.id.listDB);

        dbHelper = new DBHelper(this);
        try {
            database = dbHelper.getWritableDatabase();
        } catch (SQLException e) {
            throw e;
        }

        btnShowPersons.setOnClickListener(v -> loadPersons());
        btnShowLanguages.setOnClickListener(v -> loadLanguages());
        btnShowCompanies.setOnClickListener(v -> loadCompanies());
    }

    private void loadPersons() {
        ArrayList<HashMap<String, String>> list = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM persons", null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            HashMap<String, String> item = new HashMap<>();
            item.put("name", cursor.getString(1));
            item.put("achievement", cursor.getString(2));
            list.add(item);
            cursor.moveToNext();
        }
        cursor.close();
        SimpleAdapter adapter = new SimpleAdapter(this, list,
                R.layout.listview_item,
                new String[]{"name", "achievement"},
                new int[]{R.id.textPerson, R.id.textAchievement});
        listDB.setAdapter(adapter);
    }

    private void loadLanguages() {
        ArrayList<HashMap<String, String>> list = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM languages", null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            HashMap<String, String> item = new HashMap<>();
            item.put("name", cursor.getString(1));
            item.put("creator", cursor.getString(2));
            item.put("year", String.valueOf(cursor.getInt(3)));
            list.add(item);
            cursor.moveToNext();
        }
        cursor.close();
        SimpleAdapter adapter = new SimpleAdapter(this, list,
                R.layout.listview_item_language,
                new String[]{"name", "creator", "year"},
                new int[]{R.id.textName, R.id.textCreator, R.id.textYear});
        listDB.setAdapter(adapter);
    }

    private void loadCompanies() {
        ArrayList<HashMap<String, String>> list = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM companies", null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            HashMap<String, String> item = new HashMap<>();
            item.put("name", cursor.getString(1));
            item.put("founded", String.valueOf(cursor.getInt(2)));
            item.put("product", cursor.getString(3));
            list.add(item);
            cursor.moveToNext();
        }
        cursor.close();
        SimpleAdapter adapter = new SimpleAdapter(this, list,
                R.layout.listview_item_company,
                new String[]{"name", "founded", "product"},
                new int[]{R.id.textName, R.id.textFounded, R.id.textProduct});
        listDB.setAdapter(adapter);
    }
}