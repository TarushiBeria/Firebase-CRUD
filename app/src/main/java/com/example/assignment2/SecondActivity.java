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
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.HashMap;

public class SecondActivity extends AppCompatActivity {

    EditText task;
    Spinner sp;
    Button add;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        task = findViewById(R.id.editTextText);
        sp = findViewById(R.id.spinner);
        add = findViewById(R.id.button);

        ArrayList<String> priority = new ArrayList<>();
        priority.add("High");
        priority.add("Medium");
        priority.add("Low");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.dropdown, R.id.textView2, priority);

        sp.setAdapter(adapter);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Task = task.getText().toString();
                String priority = sp.getSelectedItem().toString();

                addTask(Task, priority);
            }
        });
    }

    private void addTask(String task, String priority) {
        HashMap<String, String> TaskHashMap = new HashMap<>();
        TaskHashMap.put("Task", task);
        TaskHashMap.put("Priority", priority);

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference taskRef = database.getReference("Tasks");

        String key = taskRef.push().getKey();
        TaskHashMap.put("key",key);

        taskRef.child(key).setValue(TaskHashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                Toast.makeText(SecondActivity.this, "Added", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(SecondActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}