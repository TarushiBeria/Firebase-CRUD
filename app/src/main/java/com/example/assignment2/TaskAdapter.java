package com.example.assignment2;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private final Context context;
    private final ArrayList<Task> taskList;

    public TaskAdapter(Context context, ArrayList<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
    }

    // *** NEW METHOD TO HANDLE SWIPE DELETION ***
    public void deleteTask(int position) {
        if (position < 0 || position >= taskList.size()) {
            // Safety check to prevent app from crashing
            return;
        }

        Task taskToDelete = taskList.get(position);
        String taskKey = taskToDelete.getKey();

        if (taskKey == null || taskKey.isEmpty()) {
            Toast.makeText(context, "Error: Cannot delete item without a key.", Toast.LENGTH_SHORT).show();
            // Ask the adapter to redraw the item since it couldn't be deleted
            notifyItemChanged(position);
            return;
        }

        // The deletion logic is the same as your button's OnClickListener
        DatabaseReference database = FirebaseDatabase.getInstance().getReference("Tasks");
        database.child(taskKey).removeValue().addOnCompleteListener(completionTask -> {
            if (completionTask.isSuccessful()) {
                Toast.makeText(context, "Task deleted.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Failed to delete task.", Toast.LENGTH_SHORT).show();
                Log.e("TaskAdapter", "Deletion failed: ", completionTask.getException());
            }
        });
        // The MainActivity's ValueEventListener will automatically update the list from Firebase.
    }


    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.tasks, parent, false);
        return new TaskViewHolder(v, taskList);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.taskName.setText(task.getTask());
        holder.priority.setText("Priority: " + task.getPriority());
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    // The ViewHolder code remains exactly the same.
    public static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView taskName, priority;
        Button deletebtn, updatebtn;

        public TaskViewHolder(@NonNull View itemView, final ArrayList<Task> taskList) {
            super(itemView);
            taskName = itemView.findViewById(R.id.textView3);
            priority = itemView.findViewById(R.id.textView4);
            deletebtn = itemView.findViewById(R.id.button2);
            updatebtn = itemView.findViewById(R.id.button3);

            // The original delete button listener
            deletebtn.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    Task clickedTask = taskList.get(position);
                    String taskKey = clickedTask.getKey();

                    if (taskKey == null || taskKey.isEmpty()) {
                        Toast.makeText(v.getContext(), "Error: Cannot delete item without a key.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    DatabaseReference database = FirebaseDatabase.getInstance().getReference("Tasks");
                    database.child(taskKey).removeValue().addOnCompleteListener(completionTask -> {
                        if (completionTask.isSuccessful()) {
                            Toast.makeText(v.getContext(), "Task deleted successfully.", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(v.getContext(), "Failed to delete task.", Toast.LENGTH_SHORT).show();
                            Log.e("TaskAdapter", "Deletion failed: ", completionTask.getException());
                        }
                    });
                }
            });

            // The original update button listener
            updatebtn.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    Task clickedTask = taskList.get(position);
                    Context context = v.getContext();
                    Intent intent = new Intent(context, UpdateTask.class);
                    intent.putExtra("Key", clickedTask.getKey());
                    intent.putExtra("Task", clickedTask.getTask());
                    intent.putExtra("Priority", clickedTask.getPriority());
                    context.startActivity(intent);
                }
            });
        }
    }
}
