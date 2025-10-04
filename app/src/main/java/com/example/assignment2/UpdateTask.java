package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.HashMap;

public class UpdateTask extends AppCompatActivity {
    private void setSpinnerToValue(Spinner spinner, String value) {
        ArrayAdapter<String> adapter = (ArrayAdapter<String>) spinner.getAdapter();

        if (adapter != null && value != null) {
            int position = adapter.getPosition(value);

            if (position >= 0) {
                spinner.setSelection(position);
            }
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText text1;
        Spinner sp;
        Button update;

        text1 = findViewById(R.id.editTextText);
        sp = findViewById(R.id.spinner);
        update = findViewById(R.id.button);

        ArrayList<String> priority = new ArrayList<>();
        priority.add("High");
        priority.add("Medium");
        priority.add("Low");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.dropdown, R.id.textView2, priority);

        sp.setAdapter(adapter);

        Intent intent = getIntent();
        String key = intent.getStringExtra("Key");
        String task = intent.getStringExtra("Task");
        String priorityy = intent.getStringExtra("Priority");
        text1.setText(task);

        setSpinnerToValue(sp, priorityy);

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String new_task = text1.getText().toString();
                String new_priority = sp.getSelectedItem().toString();

                HashMap<String, String> TaskHashMap = new HashMap<>();
                TaskHashMap.put("Task", new_task);
                TaskHashMap.put("Priority", new_priority);

                FirebaseDatabase database = FirebaseDatabase.getInstance();
                DatabaseReference taskRef = database.getReference("Tasks");
                taskRef.child(key).child("Task").setValue(new_task);
                taskRef.child(key).child("Priority").setValue(new_priority);
                Toast.makeText(UpdateTask.this, "Task Updated", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(UpdateTask.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }
}