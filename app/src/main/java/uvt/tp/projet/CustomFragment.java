package uvt.tp.projet;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomFragment extends Fragment {

    private RecyclerView recyclerView;
    private TextView tvNoCustom;
    private List<CustomWorkout> workoutList;
    private CustomWorkoutAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_custom, container, false);

        recyclerView = view.findViewById(R.id.rvCustomWorkouts);
        tvNoCustom = view.findViewById(R.id.tvNoCustom);
        ExtendedFloatingActionButton btnNew = view.findViewById(R.id.btnNewWorkout);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        workoutList = new ArrayList<>();
        adapter = new CustomWorkoutAdapter(workoutList, new CustomWorkoutAdapter.OnWorkoutClickListener() {
            @Override
            public void onWorkoutClick(CustomWorkout workout) {
                Intent intent = new Intent(getActivity(), CustomWorkoutActivity.class);
                intent.putExtra("WORKOUT_NAME", workout.getName());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(CustomWorkout workout) {
                showDeleteConfirmation(workout);
            }

            @Override
            public void onEditClick(CustomWorkout workout) {
                Intent intent = new Intent(getActivity(), AddCustomWorkoutActivity.class);
                intent.putExtra("EDIT_MODE", true);
                intent.putExtra("WORKOUT_NAME", workout.getName());
                startActivity(intent);
            }
        });
        recyclerView.setAdapter(adapter);

        btnNew.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddCustomWorkoutActivity.class);
            startActivity(intent);
        });

        loadCustomWorkouts();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadCustomWorkouts();
    }

    private void showDeleteConfirmation(CustomWorkout workout) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Program")
                .setMessage("Are you sure you want to delete '" + workout.getName() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> deleteWorkout(workout))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteWorkout(CustomWorkout workout) {
        SharedPreferences prefs = getActivity().getSharedPreferences("Workouts", Context.MODE_PRIVATE);
        String json = prefs.getString("custom_workouts", "[]");
        try {
            JSONArray array = new JSONArray(json);
            JSONArray newArray = new JSONArray();
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                if (!obj.getString("name").equals(workout.getName())) {
                    newArray.put(obj);
                }
            }
            prefs.edit().putString("custom_workouts", newArray.toString()).apply();
            loadCustomWorkouts(); // Refresh list
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void loadCustomWorkouts() {
        workoutList.clear();
        SharedPreferences prefs = getActivity().getSharedPreferences("Workouts", Context.MODE_PRIVATE);
        String json = prefs.getString("custom_workouts", "[]");

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String name = obj.getString("name");
                JSONArray exercisesArray = obj.getJSONArray("exercises");
                List<ExerciseItem> exercises = new ArrayList<>();
                for (int j = 0; j < exercisesArray.length(); j++) {
                    JSONObject exObj = exercisesArray.getJSONObject(j);
                    exercises.add(new ExerciseItem(
                            exObj.getString("name"),
                            exObj.getInt("imageRes"),
                            exObj.getString("sets"), // Using 'sets' as category for simplicity in storage
                            "", // description not saved to save space
                            exObj.getString("focusArea"),
                            exObj.getString("equipment"),
                            exObj.getString("preparation")
                    ));
                }
                workoutList.add(new CustomWorkout(name, exercises));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        if (workoutList.isEmpty()) {
            tvNoCustom.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvNoCustom.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter.notifyDataSetChanged();
        }
    }
}