package uvt.tp.projet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CustomWorkoutAdapter extends RecyclerView.Adapter<CustomWorkoutAdapter.ViewHolder> {

    private List<CustomWorkout> workouts;
    private OnWorkoutClickListener listener;

    public interface OnWorkoutClickListener {
        void onWorkoutClick(CustomWorkout workout);
        void onDeleteClick(CustomWorkout workout);
        void onEditClick(CustomWorkout workout);
    }

    public CustomWorkoutAdapter(List<CustomWorkout> workouts, OnWorkoutClickListener listener) {
        this.workouts = workouts;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_custom_workout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CustomWorkout workout = workouts.get(position);
        holder.tvName.setText(workout.getName());
        holder.tvCount.setText(workout.getExercises().size() + " Exercises");
        holder.itemView.setOnClickListener(v -> listener.onWorkoutClick(workout));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(workout));
        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(workout));
    }

    @Override
    public int getItemCount() { return workouts.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCount;
        android.widget.ImageButton btnDelete, btnEdit;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvWorkoutName);
            tvCount = itemView.findViewById(R.id.tvExerciseCount);
            btnDelete = itemView.findViewById(R.id.btnDeleteWorkout);
            btnEdit = itemView.findViewById(R.id.btnEditWorkout);
        }
    }
}