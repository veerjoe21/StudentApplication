package com.example.studentapplication;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName, etCourse;
    Button btnAdd, btnView, btnUpdate, btnDelete;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etCourse = findViewById(R.id.etCourse);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        db = new DBHelper(this);

        btnAdd.setOnClickListener(v -> {
            if (etId.getText().toString().isEmpty() ||
                    etName.getText().toString().isEmpty() ||
                    etCourse.getText().toString().isEmpty()){

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = db.insertStudent(
                    Integer.parseInt(etId.getText().toString()),
                    etName.getText().toString(),
                    etCourse.getText().toString()
            );

            if (inserted) {
                Toast.makeText(this, "Student Added", Toast.LENGTH_SHORT).show();
                etId.setText("");
                etName.setText("");
                etCourse.setText("");
                etId.requestFocus();
            } else {
                Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show();
            }
        });

        btnView.setOnClickListener(v -> {
            Cursor cursor = db.getAllStudents();
            if (cursor.getCount() == 0) {
                Toast.makeText(this, "No Records Found", Toast.LENGTH_SHORT).show();
                return;
            }
            StringBuilder buffer = new StringBuilder();
            while (cursor.moveToNext()) {
                buffer.append("ID: ").append(cursor.getInt(0)).append("\n");
                buffer.append("Name: ").append(cursor.getString(1)).append("\n");
                buffer.append("Course: ").append(cursor.getString(2)).append("\n\n");
            }
            showMessage("Student Records", buffer.toString());
        });

        btnUpdate.setOnClickListener(v -> {
            boolean updated = db.updateStudent(
                    Integer.parseInt(etId.getText().toString()),
                    etName.getText().toString(),
                    etCourse.getText().toString()
            );
            Toast.makeText(this, updated ? "Updated" : "Update Failed", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            boolean deleted = db.deleteStudent(Integer.parseInt(etId.getText().toString()));
            Toast.makeText(this, deleted ? "Deleted" : "Delete Failed", Toast.LENGTH_SHORT).show();
        });
    }

    private void showMessage(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setCancelable(true);
        builder.show();
    }
}