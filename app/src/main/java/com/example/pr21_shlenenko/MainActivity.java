package com.example.pr21_shlenenko;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper sqlHelper;
    private SQLiteDatabase db;
    private Cursor userCursor;
    private SimpleCursorAdapter userAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sqlHelper = new DatabaseHelper(this);
        db = sqlHelper.getWritableDatabase();

        ListView listView = findViewById(R.id.listView);
        Button addButton = findViewById(R.id.addButton);

        String[] headers = {DatabaseHelper.COLUMN_NAME, DatabaseHelper.COLUMN_YEAR};
        userCursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE, null);
        userAdapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_2, userCursor, headers,
                new int[]{android.R.id.text1, android.R.id.text2}, 0);
        listView.setAdapter(userAdapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, UserActivity.class);
            intent.putExtra("id", id);
            startActivity(intent);
        });

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, UserActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        userCursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE, null);
        userAdapter.swapCursor(userCursor);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Закрываем ресурсы при закрытии активности
        if (userCursor != null) userCursor.close();
        if (db != null) db.close();
    }
}