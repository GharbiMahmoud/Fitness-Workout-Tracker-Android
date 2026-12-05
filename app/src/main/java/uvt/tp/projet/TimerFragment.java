package uvt.tp.projet;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;

import java.util.Locale;

public class TimerFragment extends Fragment {

    private TextView tvTimer;
    private MaterialButton btnStart, btnStop, btnReset;

    private Handler handler = new Handler();
    private long startTime = 0L;
    private long timeInMilliseconds = 0L;
    private long timeSwapBuff = 0L;
    private long updatedTime = 0L;
    private boolean isRunning = false;

    private Runnable updateTimerThread = new Runnable() {
        public void run() {
            timeInMilliseconds = SystemClock.uptimeMillis() - startTime;
            updatedTime = timeSwapBuff + timeInMilliseconds;

            int secs = (int) (updatedTime / 1000);
            int mins = secs / 60;
            secs = secs % 60;
            int milliseconds = (int) (updatedTime % 1000) / 10;
            
            tvTimer.setText(String.format(Locale.getDefault(), "%02d:%02d.%02d", mins, secs, milliseconds));
            handler.postDelayed(this, 10);
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_timer, container, false);

        tvTimer = view.findViewById(R.id.tvTimer);
        btnStart = view.findViewById(R.id.btnStart);
        btnStop = view.findViewById(R.id.btnStop);
        btnReset = view.findViewById(R.id.btnReset);

        btnStart.setOnClickListener(v -> {
            if (!isRunning) {
                startTime = SystemClock.uptimeMillis();
                handler.postDelayed(updateTimerThread, 0);
                isRunning = true;
                
                btnStart.setVisibility(View.GONE);
                btnStop.setVisibility(View.VISIBLE);
                btnStop.setText("STOP");
                btnStop.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5252")));
            }
        });

        btnStop.setOnClickListener(v -> {
            if (isRunning) {
                // Action: STOP (Pause)
                timeSwapBuff += timeInMilliseconds;
                handler.removeCallbacks(updateTimerThread);
                isRunning = false;
                btnStop.setText("CONTINUE");
                btnStop.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#5C5CFF"))); // Change to blue
            } else {
                // Action: CONTINUE (Resume)
                startTime = SystemClock.uptimeMillis();
                handler.postDelayed(updateTimerThread, 0);
                isRunning = true;
                btnStop.setText("STOP");
                btnStop.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5252"))); // Change back to red
            }
        });

        btnReset.setOnClickListener(v -> {
            startTime = 0L;
            timeInMilliseconds = 0L;
            timeSwapBuff = 0L;
            updatedTime = 0L;
            isRunning = false;
            handler.removeCallbacks(updateTimerThread);
            tvTimer.setText("00:00.00");
            
            btnStart.setVisibility(View.VISIBLE);
            btnStop.setVisibility(View.GONE);
            btnStop.setText("STOP");
            btnStop.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5252")));
        });

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacks(updateTimerThread);
    }

    @Override
    public void onPause() {
        super.onPause();
        // Optionnel: On peut choisir de laisser le timer tourner en arrière-plan ou l'arrêter.
    }
}