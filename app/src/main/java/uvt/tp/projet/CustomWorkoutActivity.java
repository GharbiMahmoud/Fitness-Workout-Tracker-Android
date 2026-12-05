package uvt.tp.projet;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomWorkoutActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<ExerciseItem> exercises;
    private String workoutName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_custom_workout);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        workoutName = getIntent().getStringExtra("WORKOUT_NAME");

        Toolbar toolbar = findViewById(R.id.toolbarCustom);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(workoutName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        recyclerView = findViewById(R.id.rvExercises);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadWorkoutExercises();
        
        // Use "Custom_Saved_" + workoutName as programKey for logging
        ExerciseAdapter adapter = new ExerciseAdapter(this, exercises, "Custom_Saved_" + workoutName);
        recyclerView.setAdapter(adapter);
    }

    private void loadWorkoutExercises() {
        exercises = new ArrayList<>();
        SharedPreferences prefs = getSharedPreferences("Workouts", MODE_PRIVATE);
        String json = prefs.getString("custom_workouts", "[]");

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                if (obj.getString("name").equals(workoutName)) {
                    JSONArray exercisesArray = obj.getJSONArray("exercises");
                    for (int j = 0; j < exercisesArray.length(); j++) {
                        JSONObject exObj = exercisesArray.getJSONObject(j);
                        exercises.add(new ExerciseItem(
                                exObj.getString("name"),
                                exObj.getInt("imageRes"),
                                exObj.getString("sets"),
                                "", // Description ignored for now
                                exObj.getString("focusArea"),
                                exObj.getString("equipment"),
                                exObj.getString("preparation")
                        ));
                    }
                    break;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}