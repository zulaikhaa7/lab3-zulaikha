package com.example.lab3_zulaikha;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateBiodataActivity extends AppCompatActivity {

    protected Cursor cursor;
    DataHelper dbHelper;
    Button buttonUpdate, buttonBack;
    EditText textId, textName, textDob, textGender, textAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_biodata);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper      = new DataHelper(this);

        textId        = findViewById(R.id.editTextId);
        textName      = findViewById(R.id.editTextName);
        textDob       = findViewById(R.id.editTextDob);
        textGender    = findViewById(R.id.editTextGender);
        textAddress   = findViewById(R.id.editTextAddress);
        buttonUpdate  = findViewById(R.id.buttonUpdate);
        buttonBack    = findViewById(R.id.buttonBack);

        // Load existing data into fields
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery(
                "SELECT * FROM biodata WHERE name = '" +
                        getIntent().getStringExtra("name") + "'", null);
        cursor.moveToFirst();

        if (cursor.getCount() > 0) {
            cursor.moveToPosition(0);
            textId.setText(cursor.getString(0));
            textName.setText(cursor.getString(1));
            textDob.setText(cursor.getString(2));
            textGender.setText(cursor.getString(3));
            textAddress.setText(cursor.getString(4));
        }

        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                db.execSQL("UPDATE biodata SET " +
                        "name='"    + textName.getText().toString()    + "', " +
                        "dob='"     + textDob.getText().toString()     + "', " +
                        "gender='"  + textGender.getText().toString()  + "', " +
                        "address='" + textAddress.getText().toString() + "' " +
                        "WHERE no='" + textId.getText().toString()     + "'");

                Toast.makeText(getApplicationContext(),
                        "Data Successfully Updated",
                        Toast.LENGTH_SHORT).show();

                MainActivity.ma.RefreshList();
                finish();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}