package uvt.tp.projet;import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class AddCustomWorkoutActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ExerciseAdapter adapter;
    private List<ExerciseItem> allExercises;
    private List<ExerciseItem> displayedExercises;
    private Button btnDone;
    private boolean isEditMode = false;
    private String originalName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_custom_workout);

        isEditMode = getIntent().getBooleanExtra("EDIT_MODE", false);
        originalName = getIntent().getStringExtra("WORKOUT_NAME");

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rvAllExercises).getRootView(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // No changes needed here if we rely on the layout margins/padding
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbarAdd);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(isEditMode ? "Edit Workout" : "Add Exercises");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        recyclerView = findViewById(R.id.rvAllExercises);
        btnDone = findViewById(R.id.btnDone);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadExercises();
        if (isEditMode) {
            preSelectExercises(originalName);
        }
        displayedExercises = new ArrayList<>(allExercises);
        adapter = new ExerciseAdapter(this, displayedExercises, "Custom");
        recyclerView.setAdapter(adapter);

        updateDoneButton(0);

        adapter.setOnSelectionChangedListener(this::updateDoneButton);

        btnDone.setOnClickListener(v -> {
            showNameWorkoutDialog();
        });

        ChipGroup chipGroup = findViewById(R.id.chipGroupCategories);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                filterExercises("All");
            } else {
                Chip chip = findViewById(checkedIds.get(0));
                filterExercises(chip.getText().toString());
            }
        });
    }

    private void updateDoneButton(int count) {
        if (count == 0) {
            btnDone.setText("ADD EXERCISE");
            btnDone.setEnabled(false);
            btnDone.setAlpha(0.5f);
        } else {
            String text = "ADD " + count + " EXERCISE" + (count > 1 ? "S" : "");
            btnDone.setText(text);
            btnDone.setEnabled(true);
            btnDone.setAlpha(1.0f);
        }
    }

    private void showNameWorkoutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_name_workout, null);
        EditText etName = view.findViewById(R.id.etWorkoutName);
        Button btnSave = view.findViewById(R.id.btnSaveWorkout);
        Button btnCancel = view.findViewById(R.id.btnCancelWorkout);

        if (isEditMode) {
            etName.setText(originalName);
        }

        builder.setView(view);
        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
                return;
            }
            saveCustomWorkout(name);
            dialog.dismiss();
            finish();
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    private void preSelectExercises(String workoutName) {
        SharedPreferences prefs = getSharedPreferences("Workouts", MODE_PRIVATE);
        String json = prefs.getString("custom_workouts", "[]");
        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                if (obj.getString("name").equals(workoutName)) {
                    JSONArray exercisesArray = obj.getJSONArray("exercises");
                    for (int j = 0; j < exercisesArray.length(); j++) {
                        String exName = exercisesArray.getJSONObject(j).getString("name");
                        for (ExerciseItem item : allExercises) {
                            if (item.getName().equals(exName)) {
                                item.setSelected(true);
                            }
                        }
                    }
                    updateDoneButton(exercisesArray.length());
                    break;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void saveCustomWorkout(String name) {
        List<ExerciseItem> selected = new ArrayList<>();
        for (ExerciseItem item : allExercises) {
            if (item.isSelected()) {
                selected.add(item);
            }
        }

        try {
            SharedPreferences prefs = getSharedPreferences("Workouts", MODE_PRIVATE);
            String existing = prefs.getString("custom_workouts", "[]");
            JSONArray workoutsArray = new JSONArray(existing);

            if (isEditMode) {
                // Find and replace
                JSONArray newArray = new JSONArray();
                for (int i = 0; i < workoutsArray.length(); i++) {
                    JSONObject obj = workoutsArray.getJSONObject(i);
                    if (!obj.getString("name").equals(originalName)) {
                        newArray.put(obj);
                    }
                }
                workoutsArray = newArray;
            }

            JSONObject workout = new JSONObject();
            workout.put("name", name);

            JSONArray exercisesArray = new JSONArray();
            for (ExerciseItem item : selected) {
                JSONObject ex = new JSONObject();
                ex.put("name", item.getName());
                ex.put("imageRes", item.getImageRes());
                ex.put("focusArea", item.getFocusArea());
                ex.put("equipment", item.getEquipment());
                ex.put("preparation", item.getPreparation());
                ex.put("sets", item.getSets());
                exercisesArray.put(ex);
            }
            workout.put("exercises", exercisesArray);
            workoutsArray.put(workout);

            prefs.edit().putString("custom_workouts", workoutsArray.toString()).apply();

            Toast.makeText(this, "Workout '" + name + "' saved!", Toast.LENGTH_LONG).show();
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error saving workout", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadExercises() {
        allExercises = new ArrayList<>();

        // CHEST
        allExercises.add(new ExerciseItem("Bench Press", R.drawable.bench_press, "Chest",
                "The bench press is a foundational upper-body exercise.", "Chest, Triceps, Shoulders", "Barbell, Bench",
                "1. Lie on the bench.\n2. Grip the bar slightly wider than shoulder-width.\n3. Lower the bar to mid-chest.\n4. Press back up."));
        allExercises.add(new ExerciseItem("Incline Bench Press", R.drawable.incline_press, "Chest",
                "Targets the upper portion of the chest.", "Upper Chest, Front Delts", "Incline Bench, Barbell",
                "1. Set bench to 30-45 degrees.\n2. Lower weights to upper chest.\n3. Press up."));
        allExercises.add(new ExerciseItem("Dumbbell Flyes", R.drawable.db_fly, "Chest",
                "Isolates the chest muscles.", "Chest", "Dumbbells, Bench",
                "1. Lie on bench, weights above chest.\n2. Open arms in an arc.\n3. Squeeze back together."));
        allExercises.add(new ExerciseItem("Low-to-High Cable Fly", R.drawable.lh_cable_fly, "Chest",
                "Targets the upper chest fibers.", "Upper Chest", "Cable Machine",
                "1. Pulleys at lowest setting.\n2. Pull handles up and together.\n3. Squeeze at top."));
        allExercises.add(new ExerciseItem("Push Ups", R.drawable.pushup, "Chest",
                "High rep bodyweight maintenance.", "Chest, Shoulders, Triceps", "None",
                "1. Standard pushup form.\n2. Focus on volume and speed."));
        allExercises.add(new ExerciseItem("Dips", R.drawable.dips, "Chest",
                "Great for triceps and lower chest.", "Triceps, Chest", "Dip Station",
                "1. Support yourself on bars.\n2. Lower until elbows are at 90 degrees.\n3. Push back up."));

        // BACK
        allExercises.add(new ExerciseItem("Deadlifts", R.drawable.deadlift, "Back",
                "The king of all exercises for overall strength.", "Back, Glutes, Hamstrings", "Barbell",
                "1. Stand with feet hip-width.\n2. Grip bar outside legs.\n3. Lift by extending hips and knees."));
        allExercises.add(new ExerciseItem("Lat Pulldowns", R.drawable.lat_pulldown, "Back",
                "Develops back width.", "Lats, Upper Back", "Lat Pulldown Machine",
                "1. Grip bar wide.\n2. Pull down to upper chest.\n3. Control the weight up."));
        allExercises.add(new ExerciseItem("Seated Cable Rows", R.drawable.seated_cable_row, "Back",
                "Develops back thickness.", "Middle Back, Lats", "Cable Row Machine",
                "1. Sit with feet braced.\n2. Pull handle to stomach.\n3. Squeeze shoulder blades."));
        allExercises.add(new ExerciseItem("One Arm DB Row", R.drawable.one_arm_db_row, "Back",
                "Corrects muscle imbalances in the back.", "Lats, Rhomboids", "Dumbbell, Bench",
                "1. One knee/hand on bench.\n2. Pull DB to hip.\n3. Lower fully."));
        allExercises.add(new ExerciseItem("Pull Ups", R.drawable.pulup, "Back",
                "Best bodyweight exercise for back width.", "Lats, Biceps", "Pull-up Bar",
                "1. Hang with wide grip.\n2. Pull chin over bar.\n3. Lower with control."));
        allExercises.add(new ExerciseItem("T-Bar Rows", R.drawable.tbar, "Back",
                "Builds back thickness.", "Middle Back, Lats", "T-Bar Row Machine",
                "1. Straddle the bar.\n2. Pull weight to chest.\n3. Keep back flat."));

        // LEGS
        allExercises.add(new ExerciseItem("Squats", R.drawable.sqat, "Legs",
                "The primary leg builder.", "Quads, Glutes, Hamstrings", "Barbell, Rack",
                "1. Bar on upper back.\n2. Squat until thighs parallel to floor.\n3. Drive back up."));
        allExercises.add(new ExerciseItem("Leg Press", R.drawable.leg_press, "Legs",
                "Safe way to load the legs.", "Quads, Glutes", "Leg Press Machine",
                "1. Place feet hip-width on platform.\n2. Lower until knees at 90 deg.\n3. Push back up."));
        allExercises.add(new ExerciseItem("Leg Extensions", R.drawable.leg_extension, "Legs",
                "Isolates the quads.", "Quadriceps", "Leg Extension Machine",
                "1. Sit and hook feet.\n2. Extend legs fully.\n3. Return slowly."));
        allExercises.add(new ExerciseItem("Leg Curls", R.drawable.leg_curl, "Legs",
                "Isolates the hamstrings.", "Hamstrings", "Leg Curl Machine",
                "1. Lie face down.\n2. Curl heels to glutes.\n3. Return slowly."));
        allExercises.add(new ExerciseItem("Calf Raises", R.drawable.calf_raises, "Legs",
                "Isolates the calves.", "Calves", "None/Step",
                "1. Stand on edge of step.\n2. Rise on toes.\n3. Lower heels below step level."));
        allExercises.add(new ExerciseItem("Goblet Squats", R.drawable.goblet_squat, "Legs",
                "Great beginner squat variation.", "Quads, Glutes", "Kettlebell/Dumbbell",
                "1. Hold weight at chest.\n2. Squat deep between knees.\n3. Drive through heels."));
        allExercises.add(new ExerciseItem("Bodyweight Squats", R.drawable.bodyweight_squat, "Legs",
                "Maintains leg mobility.", "Quads, Glutes", "None",
                "1. Feet shoulder width.\n2. Squat deep.\n3. Repeat."));

        // SHOULDERS
        allExercises.add(new ExerciseItem("Shoulder Press", R.drawable.shoulder_presss, "Shoulders",
                "Builds strong shoulders.", "Shoulders, Triceps", "Dumbbells",
                "1. Sit upright.\n2. Press DBs from shoulder level to overhead.\n3. Lower with control."));
        allExercises.add(new ExerciseItem("Lateral Raises", R.drawable.lateral_raises, "Shoulders",
                "The best way to widen your shoulders.", "Side Deltoids", "Dumbbells",
                "1. Stand straight.\n2. Raise DBs out to sides.\n3. Keep slight bend in elbows."));
        allExercises.add(new ExerciseItem("Face Pulls", R.drawable.face_pulls, "Shoulders",
                "Excellent for rear delts and posture.", "Rear Deltoids, Upper Back", "Cable Machine, Rope",
                "1. Pull rope toward forehead.\n2. Pull ends apart at face.\n3. Squeeze shoulder blades."));
        allExercises.add(new ExerciseItem("Front Raises", R.drawable.front_raises, "Shoulders",
                "Front delt isolation.", "Front Delts", "Plate or DBs",
                "1. Raise to eye level.\n2. Don't use momentum."));

        // ARMS
        allExercises.add(new ExerciseItem("Barbell Curls", R.drawable.bb_curls, "Arms",
                "Classic bicep builder.", "Biceps", "Barbell",
                "1. Hold bar with underhand grip.\n2. Curl toward shoulders.\n3. Keep elbows at sides."));
        allExercises.add(new ExerciseItem("Hammer Curls", R.drawable.hammer_curls, "Arms",
                "Targets the brachialis and forearms.", "Biceps, Forearms", "Dumbbells",
                "1. Hold DBs with palms facing each other.\n2. Curl up.\n3. Maintain neutral grip."));
        allExercises.add(new ExerciseItem("Preacher Curls", R.drawable.preachcurl, "Arms",
                "Isolates the biceps by preventing momentum.", "Biceps", "Preacher Bench, EZ Bar",
                "1. Sit at bench.\n2. Curl bar toward shoulders.\n3. Lower fully."));
        allExercises.add(new ExerciseItem("Concentration Curls", R.drawable.concentration_curls, "Arms",
                "Develops the bicep peak.", "Biceps", "Dumbbell",
                "1. Sit on bench, lean forward.\n2. Curl DB with one arm.\n3. Squeeze at top."));
        allExercises.add(new ExerciseItem("Triceps Rope Pushdown", R.drawable.tricep_pushdown, "Arms",
                "Excellent tricep isolation.", "Triceps", "Cable Machine, Rope",
                "1. Hold rope with neutral grip.\n2. Push down, spreading rope at bottom.\n3. Return slowly."));
        allExercises.add(new ExerciseItem("Overhead DB Extension", R.drawable.overhead_ext, "Arms",
                "Stretches the long head of the triceps.", "Triceps", "Dumbbell",
                "1. Hold DB overhead with both hands.\n2. Lower behind neck.\n3. Extend back up."));

        // ABS
        allExercises.add(new ExerciseItem("Plank", R.drawable.plank, "Abs",
                "Core stability classic.", "Abs, Core", "None",
                "1. Hold pushup position on elbows.\n2. Keep body straight.\n3. Breathe."));
        allExercises.add(new ExerciseItem("Leg Raises", R.drawable.leg_raises, "Abs",
                "Targets lower abs.", "Abs, Hip Flexors", "None",
                "1. Lie on back.\n2. Raise legs to 90 degrees.\n3. Lower without touching ground."));

        // CARDIO
        allExercises.add(new ExerciseItem("Light Jog", R.drawable.jog, "Cardio",
                "Active recovery cardio.", "Full Body, Cardio", "None",
                "1. Run at easy pace.\n2. Maintain steady breathing."));

        // RECOVERY
        allExercises.add(new ExerciseItem("Stretching", R.drawable.stretching, "Recovery",
                "Full body static stretching.", "Full Body", "None",
                "1. Hold each stretch for 30s.\n2. Focus on sore muscles."));
        allExercises.add(new ExerciseItem("Yoga", R.drawable.yoga, "Recovery",
                "Improves flexibility and recovery.", "Full Body, Mind", "Mat",
                "1. Follow a basic flow.\n2. Focus on breathing."));
    }

    private void filterExercises(String category) {
        displayedExercises.clear();
        if (category.equals("All")) {
            displayedExercises.addAll(allExercises);
        } else {
            for (ExerciseItem item : allExercises) {
                // Using 'sets' field as category for filtering
                if (item.getSets().equalsIgnoreCase(category)) {
                    displayedExercises.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}