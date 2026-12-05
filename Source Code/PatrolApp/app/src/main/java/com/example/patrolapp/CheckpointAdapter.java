package com.example.patrolapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CheckpointAdapter extends RecyclerView.Adapter<CheckpointAdapter.CheckpointViewHolder> {
    private List<Checkpoint> checkpointList;
    private Context context;
    private OnItemClickListener listener;

    public CheckpointAdapter(List<Checkpoint> checkpointList, Context context) {
        this.checkpointList = checkpointList;
        this.context = context;
    }

    public interface OnItemClickListener {
        void onItemClick(Checkpoint checkpoint);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public CheckpointViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.checkpoint_item, parent, false);
        return new CheckpointViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CheckpointViewHolder holder, int position) {
        Checkpoint checkpoint = checkpointList.get(position);

        holder.description.setText(checkpoint.getDescription());
        holder.status.setText(checkpoint.getIsDone() == 1 ? "Done" : "Not Done");

        String time = checkpoint.getTimeCompleted();
        holder.timeCompleted.setText(
                (time == null || time.isEmpty() || time.equalsIgnoreCase("null")) ? "" : time
        );

        String userNotes = checkpoint.getUserNotes();
        holder.notes.setText(
                (userNotes == null || userNotes.isEmpty() || userNotes.equalsIgnoreCase("null"))
                        ? "Note:"
                        : "Note: " + userNotes
        );

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(checkpoint);
            }
        });
    }

    @Override
    public int getItemCount() {
        return checkpointList.size();
    }

    static class CheckpointViewHolder extends RecyclerView.ViewHolder {
        TextView description, status, timeCompleted, notes;

        public CheckpointViewHolder(@NonNull View itemView) {
            super(itemView);
            description = itemView.findViewById(R.id.checkpoint_description);
            status = itemView.findViewById(R.id.checkpoint_status);
            timeCompleted = itemView.findViewById(R.id.checkpoint_time_completed);
            notes = itemView.findViewById(R.id.checkpoint_note);
        }
    }
}
