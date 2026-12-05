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
 * Activity for the Intermediate workout program.
 * Features a structured routine for users with some training experience.
 */
public class IntermediateActivity extends AppCompatActivity {

    // UI Components
    private RecyclerView recyclerView;
    private TextView tvFocus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable edge-to-edge display and handle window insets
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_intermediate);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Toolbar with back navigation support
        Toolbar toolbar = findViewById(R.id.intermediateToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Initialize UI elements for showing exercises
        recyclerView = findViewById(R.id.recyclerExercises);
        tvFocus      = findViewById(R.id.tvFocusArea);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Setup TabLayout to switch between workout days
        TabLayout tabLayout = findViewById(R.id.dayTabs);
        loadDay(0); // Load initial day

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // Update the exercise list based on selected tab
                loadDay(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    /**
     * Loads the exercise data for a specific training day.
     * @param day The tab index representing the workout day.
     */
    private void loadDay(int day) {
        List<ExerciseItem> list = new ArrayList<>();
        String focus;
        String programKey = "intermediate_day" + day;

        // Switch exercise list based on the day
        switch (day) {
            case 0:
                focus = "Focus: Chest & Triceps (Heavy)";
                list.add(new ExerciseItem("Bench Press", R.drawable.bench_press, "4 sets x 8 reps", 
                        "The bench press is a foundational upper-body exercise.", "Chest, Triceps, Shoulders", "Barbell, Bench", 
                        "1. Lie on the bench.\n2. Grip the bar slightly wider than shoulder-width.\n3. Lower the bar to mid-chest.\n4. Press back up."));
                list.add(new ExerciseItem("Incline Bench Press", R.drawable.incline_press, "3 sets x 10 reps",
                        "Targets the upper portion of the chest.", "Upper Chest, Front Delts", "Incline Bench, Barbell",
                        "1. Set bench to 30-45 degrees.\n2. Lower bar to upper chest.\n3. Press up until arms are straight."));
                list.add(new ExerciseItem("Dips", R.drawable.dips, "3 sets x 12 reps",
                        "Great for triceps and lower chest.", "Triceps, Chest", "Dip Station",
                        "1. Support yourself on bars.\n2. Lower until elbows are at 90 degrees.\n3. Push back up."));
                list.add(new ExerciseItem("Overhead Extensions", R.drawable.overhead_ext, "3 sets x 12 reps",
                        "Isolates the long head of the triceps.", "Triceps", "Dumbbell",
                        "1. Hold dumbbell with both hands overhead.\n2. Lower behind head.\n3. Extend back up."));
                list.add(new ExerciseItem("Cable Pushdowns", R.drawable.tricep_pushdown, "3 sets x 15 reps",
                        "Polishes the triceps with constant tension.", "Triceps", "Cable Machine",
                        "1. Hold bar with overhand grip.\n2. Push down until arms are locked.\n3. Return slowly."));
                break;
            case 1:
                focus = "Focus: Back & Biceps";
                list.add(new ExerciseItem("Deadlifts", R.drawable.deadlift, "3 sets x 8 reps",
                        "The king of all exercises for overall strength.", "Back, Glutes, Hamstrings", "Barbell",
                        "1. Stand with feet hip-width.\n2. Grip bar outside legs.\n3. Lift by extending hips and knees."));
                list.add(new ExerciseItem("Pull Ups", R.drawable.pulup, "3 sets x Max reps",
                        "Best bodyweight exercise for back width.", "Lats, Biceps", "Pull-up Bar",
                        "1. Hang with wide grip.\n2. Pull chin over bar.\n3. Lower with control."));
                list.add(new ExerciseItem("T-Bar Rows", R.drawable.tbar, "3 sets x 10 reps",
                        "Builds back thickness.", "Middle Back, Lats", "T-Bar Row Machine",
                        "1. Straddle the bar.\n2. Pull weight to chest.\n3. Keep back flat."));
                list.add(new ExerciseItem("Preacher Curls", R.drawable.preachcurl, "3 sets x 12 reps",
                        "Isolates the biceps by preventing momentum.", "Biceps", "Preacher Bench, EZ Bar",
                        "1. Sit at bench.\n2. Curl bar toward shoulders.\n3. Lower fully."));
                list.add(new ExerciseItem("Concentration Curls", R.drawable.concentration_curls, "3 sets x 12 reps",
                        "Develops the bicep peak.", "Biceps", "Dumbbell",
                        "1. Sit on bench, lean forward.\n2. Curl DB with one arm.\n3. Squeeze at top."));
                break;
            case 2:
                focus = "Focus: Shoulders & Abs";
                list.add(new ExerciseItem("Shoulder Press", R.drawable.shoulder_presss, "3 sets x 8-10 reps",
                        "Main mass builder for shoulders.", "Shoulders, Triceps", "Dumbbells or Barbell",
                        "1. Sit or stand with weights at shoulder level.\n2. Press overhead.\n3. Lower slowly."));
                list.add(new ExerciseItem("Lateral Raises", R.drawable.lateral_raises, "3 sets x 15 reps",
                        "Targets side delts for width.", "Side Deltoids", "Dumbbells",
                        "1. Stand with DBs at sides.\n2. Raise arms to shoulder height.\n3. Lower slowly."));
                list.add(new ExerciseItem("Face Pulls", R.drawable.face_pulls, "3 sets x 15 reps",
                        "Excellent for rear delts and posture.", "Rear Deltoids, Upper Back", "Cable Machine, Rope",
                        "1. Pull rope toward forehead.\n2. Pull ends apart at face.\n3. Squeeze shoulder blades."));
                list.add(new ExerciseItem("Plank", R.drawable.plank, "3 sets x 1 min",
                        "Core stability classic.", "Abs, Core", "None",
                        "1. Hold pushup position on elbows.\n2. Keep body straight.\n3. Breathe."));
                list.add(new ExerciseItem("Leg Raises", R.drawable.leg_raises, "3 sets x 15 reps",
                        "Targets lower abs.", "Abs, Hip Flexors", "None",
                        "1. Lie on back.\n2. Raise legs to 90 degrees.\n3. Lower without touching ground."));
                break;
            case 3:
                focus = "Focus: Legs & Lower Back";
                list.add(new ExerciseItem("Squats", R.drawable.sqat, "3 sets x 8-10 reps",
                        "The primary leg builder.", "Quads, Glutes, Hamstrings", "Barbell, Rack",
                        "1. Bar on upper back.\n2. Squat until thighs parallel to floor.\n3. Drive back up."));
                list.add(new ExerciseItem("Leg Extensions", R.drawable.leg_extension, "3 sets x 15 reps",
                        "Isolates the quads.", "Quadriceps", "Leg Extension Machine",
                        "1. Sit and hook feet.\n2. Extend legs fully.\n3. Return slowly."));
                list.add(new ExerciseItem("Leg Curls", R.drawable.leg_curl, "3 sets x 15 reps",
                        "Isolates the hamstrings.", "Hamstrings", "Leg Curl Machine",
                        "1. Lie face down.\n2. Curl heels to glutes.\n3. Return slowly."));
                list.add(new ExerciseItem("Deadlift", R.drawable.deadlift, "3 sets x 10 reps",
                        "Focus on hamstring/lower back pull.", "Hamstrings, Lower Back", "Barbell",
                        "1. Hinge at hips.\n2. Pull bar close to shins.\n3. Extend to upright."));
                list.add(new ExerciseItem("Calf Raises", R.drawable.calf_raises, "3 sets x 15 reps",
                        "Targets the gastrocnemius.", "Calves", "Calf Raise Machine",
                        "1. Stand on balls of feet.\n2. Push up high.\n3. Lower heels below platform."));
                break;
            default:
                focus = "Focus: Full Body Recovery";
                list.add(new ExerciseItem("Light Jog", R.drawable.jog, "20 mins",
                        "Active recovery cardio.", "Full Body, Cardio", "None",
                        "1. Run at easy pace.\n2. Maintain steady breathing."));
                list.add(new ExerciseItem("Push Ups", R.drawable.pushup, "3 sets x 20 reps",
                        "High rep bodyweight maintenance.", "Chest, Shoulders, Triceps", "None",
                        "1. Standard pushup form.\n2. Focus on volume and speed."));
                list.add(new ExerciseItem("Bodyweight Squats", R.drawable.bodyweight_squat, "3 sets x 20 reps",
                        "Maintains leg mobility.", "Quads, Glutes", "None",
                        "1. Feet shoulder width.\n2. Squat deep.\n3. Repeat."));
                list.add(new ExerciseItem("Stretching", R.drawable.stretching, "10 mins",
                        "Full body static stretching.", "Full Body", "None",
                        "1. Hold each stretch for 30s.\n2. Focus on sore muscles."));
                list.add(new ExerciseItem("Yoga", R.drawable.yoga, "15 mins",
                        "Improves flexibility and recovery.", "Full Body, Mind", "Mat",
                        "1. Follow a basic flow.\n2. Focus on breathing."));
                break;
        }

        // Apply title and refresh the adapter with new data
        tvFocus.setText(focus);
        recyclerView.setAdapter(new ExerciseAdapter(this, list, programKey));
    }
}