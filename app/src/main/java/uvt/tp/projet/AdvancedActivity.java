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

public class AdvancedActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView tvFocus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_advanced);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.advancedToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.recyclerExercises);
        tvFocus      = findViewById(R.id.tvFocusArea);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        TabLayout tabLayout = findViewById(R.id.dayTabs);
        loadDay(0);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                loadDay(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void loadDay(int day) {
        List<ExerciseItem> list = new ArrayList<>();
        String focus;
        String programKey = "advanced_day" + day;

        switch (day) {
            case 0:
                focus = "Focus: Chest & Triceps (Strength)";
                list.add(new ExerciseItem("Flat Bench Press", R.drawable.bench_press, "5 sets x 5 reps",
                        "The primary exercise for building upper body power.", "Chest, Triceps, Shoulders", "Barbell, Bench",
                        "1. Grip bar at 1.5x shoulder width.\n2. Lower to nipple line.\n3. Explode upward."));
                list.add(new ExerciseItem("Incline Bench Press", R.drawable.incline_press, "4 sets x 8 reps",
                        "Focused on upper chest power.", "Upper Chest, Front Delts", "Barbell, Incline Bench",
                        "1. Bench at 45 degrees.\n2. Bar to upper chest.\n3. Drive weight up."));
                list.add(new ExerciseItem("Dumbbell Flyes", R.drawable.db_fly, "3 sets x 12 reps",
                        "Isolation for chest depth.", "Chest", "Dumbbells, Bench",
                        "1. Slight bend in elbows.\n2. Wide arc movement.\n3. Squeeze hard at top."));
                list.add(new ExerciseItem("Dips", R.drawable.dips, "3 sets x Max reps",
                        "Compound movement for lower chest/triceps.", "Triceps, Chest", "Dip Bars",
                        "1. Lean forward for chest focus.\n2. Go below 90 deg.\n3. Lock out."));
                list.add(new ExerciseItem("Overhead Extensions", R.drawable.overhead_ext, "4 sets x 10 reps",
                        "Tricep long-head power.", "Triceps", "EZ Bar or Dumbbell",
                        "1. Weights behind head.\n2. Elbows close to ears.\n3. Full extension."));
                break;
            case 1:
                focus = "Focus: Back & Biceps (Hypertrophy)";
                list.add(new ExerciseItem("Lat Pulldowns", R.drawable.lat_pulldown, "4 sets x 12 reps",
                        "Building a wide 'V-taper'.", "Lats", "Lat Pulldown Machine",
                        "1. Pull bar to upper chest.\n2. Retract shoulder blades.\n3. Slow eccentric."));
                list.add(new ExerciseItem("Seated Rows", R.drawable.seated_cable_row, "3 sets x 12 reps",
                        "Back thickness and posture.", "Middle Back", "Cable Row Machine",
                        "1. Pull handle to naval.\n2. Squeeze back together.\n3. Don't swing."));
                list.add(new ExerciseItem("One Arm Row", R.drawable.one_arm_db_row, "3 sets x 10 reps",
                        "Unilateral back strength.", "Lats, Rhomboids", "Dumbbell",
                        "1. Pull DB toward hip.\n2. Stretch at bottom.\n3. Keep torso stable."));
                list.add(new ExerciseItem("Barbell Curls", R.drawable.bb_curls, "4 sets x 12 reps",
                        "The mass builder for biceps.", "Biceps", "Barbell",
                        "1. Strict form, no swinging.\n2. Full range of motion."));
                list.add(new ExerciseItem("Hammer Curls", R.drawable.hammer_curls, "3 sets x 15 reps",
                        "Building bicep thickness.", "Brachialis, Forearms", "Dumbbells",
                        "1. Neutral grip.\n2. Control the descent."));
                break;
            case 2:
                focus = "Focus: Shoulders & Abs (Advanced)";
                list.add(new ExerciseItem("Shoulder Press", R.drawable.shoulder_presss, "4 sets x 10 reps",
                        "Overhead power.", "Shoulders, Triceps", "Barbell/Dumbbells",
                        "1. Core tight.\n2. Press fully overhead."));
                list.add(new ExerciseItem("Lateral Raises", R.drawable.lateral_raises, "4 sets x 20 reps",
                        "High volume side delt work.", "Side Delts", "Dumbbells",
                        "1. Pinkies up slightly.\n2. Controlled reps."));
                list.add(new ExerciseItem("Front Raises", R.drawable.front_raises, "3 sets x 15 reps",
                        "Front delt isolation.", "Front Delts", "Plate or DBs",
                        "1. Raise to eye level.\n2. Don't use momentum."));
                list.add(new ExerciseItem("Plank", R.drawable.plank, "4 sets x 1.5 mins",
                        "Core endurance.", "Core", "None",
                        "1. Maintain rigid body line."));
                list.add(new ExerciseItem("Leg Raises", R.drawable.leg_raises, "4 sets x 15 reps",
                        "Lower ab focus.", "Lower Abs", "None/Hanging",
                        "1. Don't let back arch."));
                break;
            case 3:
                focus = "Focus: Legs (Heavy)";
                list.add(new ExerciseItem("Squats", R.drawable.sqat, "5 sets x 5 reps",
                        "The foundation of leg power.", "Quads, Glutes, Hamstrings", "Barbell, Rack",
                        "1. High bar or low bar.\n2. Deep squat."));
                list.add(new ExerciseItem("Leg Press", R.drawable.leg_press, "4 sets x 12 reps",
                        "Heavy volume for legs.", "Quads", "Leg Press Machine",
                        "1. Wide stance for depth."));
                list.add(new ExerciseItem("Leg Extensions", R.drawable.leg_extension, "4 sets x 15 reps",
                        "Quad isolation/finisher.", "Quads", "Machine",
                        "1. Squeeze at top."));
                list.add(new ExerciseItem("Leg Curls", R.drawable.leg_curl, "4 sets x 15 reps",
                        "Hamstring isolation.", "Hamstrings", "Machine",
                        "1. Control the weight."));
                list.add(new ExerciseItem("Calf Raises", R.drawable.calf_raises, "5 sets x 20 reps",
                        "Building powerful calves.", "Calves", "Machine/Step",
                        "1. Deep stretch, high peak."));
                break;
            case 4:
                focus = "Focus: Upper Body (Pump)";
                list.add(new ExerciseItem("Incline Bench Press", R.drawable.incline_press, "3 sets x 15 reps",
                        "Hypertrophy rep range for chest.", "Chest", "Barbell",
                        "1. Focus on the stretch."));
                list.add(new ExerciseItem("Low-to-High Cable Flyes", R.drawable.lh_cable_fly, "4 sets x 15 reps",
                        "Upper chest finisher.", "Upper Chest", "Cables",
                        "1. Hands together at chin level."));
                list.add(new ExerciseItem("Face Pulls", R.drawable.face_pulls, "4 sets x 20 reps",
                        "Rear delt and trap work.", "Rear Delts, Traps", "Rope",
                        "1. External rotation."));
                list.add(new ExerciseItem("Tricep Pushdowns", R.drawable.tricep_pushdown, "4 sets x 15 reps",
                        "Tricep pump.", "Triceps", "Bar",
                        "1. Elbows glued."));
                list.add(new ExerciseItem("Bicep Curls", R.drawable.bb_curls, "4 sets x 15 reps",
                        "Bicep pump.", "Biceps", "Barbell",
                        "1. Strict form."));
                break;
            default:
                focus = "Focus: Active Recovery";
                list.add(new ExerciseItem("Jogging",            R.drawable.jog,              "30 mins"));
                list.add(new ExerciseItem("Stretching",         R.drawable.stretching,          "20 mins"));
                list.add(new ExerciseItem("Yoga",               R.drawable.yoga,             "20 mins"));
                list.add(new ExerciseItem("Bodyweight Squats",  R.drawable.bodyweight_squat, "3 sets x 30 reps"));
                list.add(new ExerciseItem("Pushups",            R.drawable.pushup,          "3 sets x 30 reps"));
                break;
        }

        tvFocus.setText(focus);
        recyclerView.setAdapter(new ExerciseAdapter(this, list, programKey));
    }
}
