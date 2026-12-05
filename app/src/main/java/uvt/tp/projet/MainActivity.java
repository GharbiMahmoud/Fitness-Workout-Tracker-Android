package uvt.tp.projet;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * The main activity of the application, serving as a container for different fragments.
 * Manages the bottom navigation and the toolbar title.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable edge-to-edge UI and handle system bar insets
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // Apply padding for top and sides, but not bottom to allow BottomNav to sit flush
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        // Setup the top Toolbar
        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        // Initialize Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        
        // Set the initial fragment to show when the app starts
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new TrainingFragment())
                    .commit();
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("CHOOSE YOUR PROGRAM");
            }
        }

        // Handle navigation item clicks to switch between fragments
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            String title = "";
            int itemId = item.getItemId();

            if (itemId == R.id.nav_training) {
                selectedFragment = new TrainingFragment();
                title = "CHOOSE YOUR PROGRAM";
            } else if (itemId == R.id.nav_custom) {
                selectedFragment = new CustomFragment();
                title = "CUSTOM WORKOUTS";
            } else if (itemId == R.id.nav_timer) {
                selectedFragment = new TimerFragment();
                title = "STOPWATCH";
            } else if (itemId == R.id.nav_stats) {
                selectedFragment = new StatsFragment();
                title = "PROGRESS CHARTS";
            }

            // Perform fragment transaction to replace the content
            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
                // Update the toolbar title based on the selected fragment
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle(title);
                }
            }
            return true;
        });
    }
}