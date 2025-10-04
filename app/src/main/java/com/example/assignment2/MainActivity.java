package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.common.util.Log;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    FloatingActionButton btn;
    RecyclerView recyclerView;
    TaskAdapter taskAdapter;
    ArrayList<Task> taskList;

    ItemTouchHelper.SimpleCallback itemTouchHelperCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
        @Override
        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
            return false;
        }

        @Override
        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
            // Get the position of the swiped item
            int position = viewHolder.getAdapterPosition();
            // Call the public method in your adapter to handle the deletion
            taskAdapter.deleteTask(position);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn = findViewById(R.id.floatingActionButton);

        recyclerView = findViewById(R.id.recyclerView);
        DatabaseReference database = FirebaseDatabase.getInstance().getReference("Tasks");
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        taskList = new ArrayList<>();
        taskAdapter = new TaskAdapter(this, taskList);
        recyclerView.setAdapter(taskAdapter);

        new ItemTouchHelper(itemTouchHelperCallback).attachToRecyclerView(recyclerView);

        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                taskList.clear();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Task task = new Task();
                    task.setKey(dataSnapshot.child("key").getValue().toString());
                    task.setTask(dataSnapshot.child("Task").getValue().toString());
                    task.setPriority(dataSnapshot.child("Priority").getValue().toString());
                    if (task != null) {
                        if ("High".equals(task.getPriority())) {
                            taskList.add(task);
                        }
                    }
                }
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Task task = new Task();
                    task.setKey(dataSnapshot.child("key").getValue().toString());
                    task.setTask(dataSnapshot.child("Task").getValue().toString());
                    task.setPriority(dataSnapshot.child("Priority").getValue().toString());
                    if (task != null) {
                        if ("Medium".equals(task.getPriority())) {
                            taskList.add(task);
                        }
                    }
                }
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Task task = new Task();
                    task.setKey(dataSnapshot.child("key").getValue().toString());
                    task.setTask(dataSnapshot.child("Task").getValue().toString());
                    task.setPriority(dataSnapshot.child("Priority").getValue().toString());
                    if (task != null) {
                        if ("Low".equals(task.getPriority())) {
                            taskList.add(task);
                        }
                    }
                }
                taskAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Handle potential errors (e.g., permission denied)
                Log.w("MainActivity", "Failed to read value.", error.toException());
            }
        });

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
            }
        });
    }
}
