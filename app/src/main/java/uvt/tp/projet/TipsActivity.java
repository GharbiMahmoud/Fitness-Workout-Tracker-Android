package uvt.tp.projet;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class TipsActivity extends AppCompatActivity {

    ListView listViewTips;
    RadioGroup radioGroup;
    RadioButton rbNutrition, rbEntrainement;

    List<TipItem> nutritionList = new ArrayList<>();
    List<TipItem> entrainementList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tips);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.tipsToolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        listViewTips   = findViewById(R.id.listViewTips);
        radioGroup     = findViewById(R.id.radioGroup);
        rbNutrition    = findViewById(R.id.rbNutrition);
        rbEntrainement = findViewById(R.id.rbEntrainement);

        // --- Nutrition ---
        nutritionList.add(new TipItem(
                "Sufficient Protein",
                "Consume 1.6 to 2.2g of protein per kg of body weight to promote muscle growth.",
                R.drawable.nutrition_proteines
        ));
        nutritionList.add(new TipItem(
                "Hydration",
                "Drink at least 2 to 3 liters of water per day, especially on training days.",
                R.drawable.hydratation
        ));
        nutritionList.add(new TipItem(
                "Carbs for Energy",
                "Don't cut out carbs. Prefer rice, oats, and sweet potatoes.",
                R.drawable.nutrition_glucides
        ));
        nutritionList.add(new TipItem(
                "Pre-workout Meal",
                "Eat 1h30 before your session: complex carbs + lean protein.",
                R.drawable.pre_workout_meal
        ));
        nutritionList.add(new TipItem(
                "Post-workout Meal",
                "Within 30 to 60 min after the session, take protein + carbs.",
                R.drawable.post_workout_meal
        ));
        nutritionList.add(new TipItem(
                "Caloric Deficit/Surplus",
                "Muscle: slight surplus of 200-300 kcal. Fat loss: deficit of 300-500 kcal.",
                R.drawable.calories
        ));

        // --- Training ---
        entrainementList.add(new TipItem(
                "Progressive Overload",
                "Increase loads gradually by 2.5 to 5 kg per week.",
                R.drawable.progressivite
        ));
        entrainementList.add(new TipItem(
                "Rest Between Sets",
                "Strength: 2 to 3 min rest. Hypertrophy: 60 to 90 seconds.",
                R.drawable.repos_series
        ));
        entrainementList.add(new TipItem(
                "Form Before Weight",
                "Master the movement before increasing weight to avoid injury.",
                R.drawable.bonne_forme
        ));
        entrainementList.add(new TipItem(
                "Rest Days",
                "Muscle is built during rest. Sleep 7 to 9 hours and respect off days.",
                R.drawable.jours_repos
        ));
        entrainementList.add(new TipItem(
                "Warm-up",
                "Always do 5 to 10 minutes of warm-up before your session.",
                R.drawable.echauffement
        ));
        entrainementList.add(new TipItem(
                "Consistency",
                "3 times a week all year beats 6 times for 2 months.",
                R.drawable.consistance
        ));

        showList(nutritionList);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbNutrition) {
                showList(nutritionList);
            } else if (checkedId == R.id.rbEntrainement) {
                showList(entrainementList);
            }
        });
    }

    private void showList(List<TipItem> list) {
        TipAdapter adapter = new TipAdapter(this, list);
        listViewTips.setAdapter(adapter);
    }
}