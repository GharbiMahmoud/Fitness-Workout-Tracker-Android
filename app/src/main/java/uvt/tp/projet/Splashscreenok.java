package uvt.tp.projet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Splash screen activity that appears when the app is launched.
 * Features animations for the logo and app name, then transitions to the MainActivity.
 */
public class Splashscreenok extends AppCompatActivity {

    // Animation and UI variables
    private Animation up, down;
    private ImageView imageView;
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Enable edge-to-edge display and handle system bar insets
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splashscreenok);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize and start the 'up' animation for the splash image
        imageView = findViewById(R.id.appsplash);
        up = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.up);
        imageView.setAnimation(up);

        // Initialize and start the 'down' animation for the app name text
        textView = findViewById(R.id.appname);
        down = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.down);
        textView.setAnimation(down);

        // Delay for 3 seconds before navigating to the MainActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Launch MainActivity and close the splash screen
                Intent intent = new Intent(Splashscreenok.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 3000);
    }
}