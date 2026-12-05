package uvt.tp.projet;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Fragment that displays progress statistics using a line chart.
 * Users can log new performance values and undo their last entry.
 */
public class StatsFragment extends Fragment {

    // UI and Database components
    private LineChart lineChart;
    private EditText etValue;
    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_stats, container, false);

        // Initialize UI components
        lineChart = view.findViewById(R.id.lineChart);
        etValue = view.findViewById(R.id.etValue);
        Button btnAdd = view.findViewById(R.id.btnAdd);
        Button btnUndo = view.findViewById(R.id.btnUndo);

        // Initialize the database instance
        db = AppDatabase.getInstance(getContext());

        // Load existing data from the database on start and display in the chart
        refreshChart();

        // Handle 'Add' button click to log new progress
        btnAdd.setOnClickListener(v -> {
            String input = etValue.getText().toString();
            if (!input.isEmpty()) {
                float val = Float.parseFloat(input);

                // Save the new entry to the Room Database with the current timestamp
                db.progressDao().insert(new ProgressEntry(val, System.currentTimeMillis()));

                // Update the chart to include the new data
                refreshChart();
                etValue.setText("");
                Toast.makeText(getContext(), "Progress Saved!", Toast.LENGTH_SHORT).show();
            }
        });

        // Handle 'Undo' button click to remove the most recent entry
        btnUndo.setOnClickListener(v -> {
            // 1. Delete the last entry from the database
            db.progressDao().deleteLastEntry();

            // 2. Refresh the UI to reflect changes
            refreshChart();

            // 3. Clear chart if no data remains
            List<ProgressEntry> remaining = db.progressDao().getAllProgress();
            if (remaining.isEmpty()) {
                lineChart.clear();
                lineChart.setNoDataText("No data available");
            }

            Toast.makeText(getContext(), "Last entry removed", Toast.LENGTH_SHORT).show();
        });

        // Apply visual styling to the chart
        lineChart.getDescription().setEnabled(false);
        lineChart.setNoDataText("Add your first progress entry to see the chart!");

        return view;
    }

    /**
     * Fetches all progress entries from the database and updates the line chart.
     */
    private void refreshChart() {
        List<ProgressEntry> entriesFromDb = db.progressDao().getAllProgress();
        List<Entry> chartEntries = new ArrayList<>();

        // Convert database entries into MPAndroidChart Entry objects
        for (int i = 0; i < entriesFromDb.size(); i++) {
            // X-axis: entry sequence (1, 2, 3...), Y-axis: the recorded value (e.g., weight)
            chartEntries.add(new Entry(i + 1, entriesFromDb.get(i).value));
        }

        // If there is data to display, configure and set the LineDataSet
        if (chartEntries.size() > 0) {
            LineDataSet dataSet = new LineDataSet(chartEntries, "Weight Progression");
            
            // Customizing line and point appearance
            dataSet.setColor(Color.BLUE);
            dataSet.setCircleColor(Color.BLUE);
            dataSet.setLineWidth(3f);
            dataSet.setCircleRadius(5f);
            dataSet.setDrawValues(true);
            dataSet.setValueTextSize(10f);

            LineData lineData = new LineData(dataSet);
            lineChart.setData(lineData);
            
            // Animate and refresh the chart view
            lineChart.animateX(500);
            lineChart.invalidate();
        }
    }
}