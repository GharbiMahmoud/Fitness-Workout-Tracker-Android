package uvt.tp.projet;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * Activity for the Beginner workout program.
 * Provides a guided exercise list organized by days for users starting their fitness journey.
 */
public class BeginnerActivity extends AppCompatActivity {

    // UI Components
    private RecyclerView recyclerView;
    private TextView tvFocus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable edge-to-edge display and handle system window insets
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_beginner);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Setup Toolbar with back button
        Toolbar toolbar = findViewById(R.id.beginnerToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Initialize RecyclerView and Focus Area text
        recyclerView = findViewById(R.id.recyclerExercises);
        tvFocus      = findViewById(R.id.tvFocusArea);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Setup TabLayout for selecting workout days
        TabLayout tabLayout = findViewById(R.id.dayTabs);
        loadDay(0); // Load default day

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // Refresh list when a new day is selected
                loadDay(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    /**
     * Populates the exercise list based on the selected day.
     * @param day Index of the day selected in the TabLayout.
     */
    private void loadDay(int day) {
        List<ExerciseItem> list = new ArrayList<>();
        String focus;
        String programKey = "beginner_day" + day;

        // Define specific workout plans for different days
        switch (day) {
            case 0:
                focus = "Focus: Upper Body & Triceps";
                list.add(new ExerciseItem("Incline Bench Press", R.drawable.incline_press, "3 sets x 10-12 reps",
                        "Great for upper chest development.", "Upper Chest, Shoulders", "Incline Bench, Barbell/DBs",
                        "1. Set bench to 30-45 degrees.\n2. Lower weights to upper chest.\n3. Press up."));
                list.add(new ExerciseItem("Dumbbell Flyes", R.drawable.db_fly, "3 sets x 15 reps",
                        "Isolates the chest muscles.", "Chest", "Dumbbells, Bench",
                        "1. Lie on bench, weights above chest.\n2. Open arms in an arc.\n3. Squeeze back together."));
                list.add(new ExerciseItem("Low-to-High Cable Fly", R.drawable.lh_cable_fly, "3 sets x 15 reps",
                        "Targets the upper chest fibers.", "Upper Chest", "Cable Machine",
                        "1. Pulleys at lowest setting.\n2. Pull handles up and together.\n3. Squeeze at top."));
                list.add(new ExerciseItem("Triceps Rope Pushdown", R.drawable.tricep_pushdown, "3 sets x 12-15 reps",
                        "Excellent tricep isolation.", "Triceps", "Cable Machine, Rope",
                        "1. Hold rope with neutral grip.\n2. Push down, spreading rope at bottom.\n3. Return slowly."));
                list.add(new ExerciseItem("Overhead DB Extension", R.drawable.overhead_ext, "3 sets x 12 reps",
                        "Stretches the long head of the triceps.", "Triceps", "Dumbbell",
                        "1. Hold DB overhead with both hands.\n2. Lower behind neck.\n3. Extend back up."));
                break;
            case 1:
                focus = "Focus: Back & Biceps";
                list.add(new ExerciseItem("Lat Pulldowns", R.drawable.lat_pulldown, "3 sets x 10-12 reps",
                        "Develops back width.", "Lats, Upper Back", "Lat Pulldown Machine",
                        "1. Grip bar wide.\n2. Pull down to upper chest.\n3. Control the weight up."));
                list.add(new ExerciseItem("Seated Cable Rows", R.drawable.seated_cable_row, "3 sets x 12 reps",
                        "Develops back thickness.", "Middle Back, Lats", "Cable Row Machine",
                        "1. Sit with feet braced.\n2. Pull handle to stomach.\n3. Squeeze shoulder blades."));
                list.add(new ExerciseItem("One Arm DB Row", R.drawable.one_arm_db_row, "3 sets x 12 reps",
                        "Corrects muscle imbalances in the back.", "Lats, Rhomboids", "Dumbbell, Bench",
                        "1. One knee/hand on bench.\n2. Pull DB to hip.\n3. Lower fully."));
                list.add(new ExerciseItem("Barbell Curls", R.drawable.bb_curls, "3 sets x 10-12 reps",
                        "Classic bicep builder.", "Biceps", "Barbell",
                        "1. Hold bar with underhand grip.\n2. Curl toward shoulders.\n3. Keep elbows at sides."));
                list.add(new ExerciseItem("Hammer Curls", R.drawable.hammer_curls, "3 sets x 12 reps",
                        "Targets the brachialis and forearms.", "Biceps, Forearms", "Dumbbells",
                        "1. Hold DBs with palms facing each other.\n2. Curl up.\n3. Maintain neutral grip."));
                break;
            default:
                focus = "Focus: Shoulders & Legs";
                list.add(new ExerciseItem("Shoulder Press", R.drawable.shoulder_presss, "3 sets x 10 reps",
                        "Builds strong shoulders.", "Shoulders, Triceps", "Dumbbells",
                        "1. Sit upright.\n2. Press DBs from shoulder level to overhead.\n3. Lower with control."));
                list.add(new ExerciseItem("Lateral Raises", R.drawable.lateral_raises, "3 sets x 15 reps",
                        "The best way to widen your shoulders.", "Side Deltoids", "Dumbbells",
                        "1. Stand straight.\n2. Raise DBs out to sides.\n3. Keep slight bend in elbows."));
                list.add(new ExerciseItem("Goblet Squats", R.drawable.goblet_squat, "3 sets x 12-15 reps",
                        "Great beginner squat variation.", "Quads, Glutes", "Kettlebell/Dumbbell",
                        "1. Hold weight at chest.\n2. Squat deep between knees.\n3. Drive through heels."));
                list.add(new ExerciseItem("Leg Press", R.drawable.leg_press, "3 sets x 12 reps",
                        "Safe way to load the legs.", "Quads, Glutes", "Leg Press Machine",
                        "1. Place feet hip-width on platform.\n2. Lower until knees at 90 deg.\n3. Push back up."));
                list.add(new ExerciseItem("Calf Raises", R.drawable.calf_raises, "3 sets x 20 reps",
                        "Isolates the calves.", "Calves", "None/Step",
                        "1. Stand on edge of step.\n2. Rise on toes.\n3. Lower heels below step level."));
                break;
        }

        // Apply focus text and update adapter
        tvFocus.setText(focus);
        recyclerView.setAdapter(new ExerciseAdapter(this, list, programKey));
    }
}