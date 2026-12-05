package uvt.tp.projet;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ViewHolder> {

    public interface OnSelectionChangedListener {
        void onSelectionChanged(int count);
    }

    private Context context;
    private List<ExerciseItem> exercises;
    private String programKey;
    private SharedPreferences prefs;
    private OnSelectionChangedListener selectionListener;

    public ExerciseAdapter(Context context, List<ExerciseItem> exercises, String programKey) {
        this.context = context;
        this.exercises = exercises;
        this.programKey = programKey;
        this.prefs = context.getSharedPreferences("WorkoutLogs", Context.MODE_PRIVATE);
    }

    public void setOnSelectionChangedListener(OnSelectionChangedListener listener) {
        this.selectionListener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_exercise, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ExerciseItem item = exercises.get(position);
        String exerciseKey = programKey + "_" + item.getName();

        // Exercise info
        holder.tvName.setText(item.getName());
        holder.tvSets.setText(item.getSets());

        // UI Mode: Custom Selection vs Logging
        if ("Custom".equals(programKey)) {
            // Selection mode
            holder.cbSelect.setVisibility(View.VISIBLE);
            holder.btnExpand.setVisibility(View.GONE);
            holder.expandPanel.setVisibility(View.GONE);

            holder.cbSelect.setChecked(item.isSelected());
            
            View.OnClickListener toggleAction = v -> toggleSelection(item, holder.getAdapterPosition());
            holder.cbSelect.setOnClickListener(toggleAction);
            holder.itemView.setOnClickListener(toggleAction);
        } else {
            // Logging mode (Beginner, Intermediate, Advanced)
            holder.cbSelect.setVisibility(View.GONE);
            holder.btnExpand.setVisibility(View.VISIBLE);
            
            // Manage expansion state
            boolean isExpanded = item.isExpanded();
            holder.expandPanel.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
            holder.btnExpand.setRotation(isExpanded ? 180 : 0);

            holder.btnExpand.setOnClickListener(v -> {
                item.setExpanded(!item.isExpanded());
                notifyItemChanged(holder.getAdapterPosition());
            });

            holder.itemView.setOnClickListener(null); // Disable whole item click in logging mode

            // Logging logic
            loadSets(holder.setsContainer, exerciseKey);

            holder.btnAddSet.setOnClickListener(v -> {
                String kg = holder.etKg.getText().toString();
                String reps = holder.etReps.getText().toString();

                if (!kg.isEmpty() && !reps.isEmpty()) {
                    saveSet(exerciseKey, kg, reps);
                    loadSets(holder.setsContainer, exerciseKey);
                    holder.etKg.setText("");
                    holder.etReps.setText("");
                } else {
                    Toast.makeText(context, "Enter KG and Reps", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Thumbnail
        Glide.with(context)
                .load(item.getImageRes())
                .centerCrop()
                .into(holder.ivExercise);

        // Click on image to show details popup
        holder.ivExercise.setOnClickListener(v -> showExerciseDetails(item));
    }

    private void toggleSelection(ExerciseItem item, int position) {
        item.setSelected(!item.isSelected());
        notifyItemChanged(position);
        if (selectionListener != null) {
            int count = 0;
            for (ExerciseItem ex : exercises) {
                if (ex.isSelected()) count++;
            }
            selectionListener.onSelectionChanged(count);
        }
    }

    private void showExerciseDetails(ExerciseItem item) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_exercise_details, null);
        
        ImageView ivDetail = view.findViewById(R.id.ivDialogExercise);
        TextView tvName = view.findViewById(R.id.tvDialogExerciseName);
        TextView tvFocus = view.findViewById(R.id.tvDialogFocus);
        TextView tvEquip = view.findViewById(R.id.tvDialogEquipment);
        TextView tvPrep = view.findViewById(R.id.tvDialogPreparation);
        FloatingActionButton btnToggle = view.findViewById(R.id.btnToggleAnim);
        Button btnDone = view.findViewById(R.id.btnDialogDone);

        tvName.setText(item.getName());
        tvFocus.setText(item.getFocusArea().isEmpty() ? "N/A" : item.getFocusArea());
        tvEquip.setText(item.getEquipment().isEmpty() ? "N/A" : item.getEquipment());
        tvPrep.setText(item.getPreparation().isEmpty() ? "Instructions soon..." : item.getPreparation());

        // Initial image (static)
        Glide.with(context).asBitmap().load(item.getImageRes()).into(ivDetail);

        btnToggle.setOnClickListener(v -> {
            // Reload with animation (GIF support)
            Glide.with(context).asGif().load(item.getImageRes()).into(ivDetail);
            btnToggle.setVisibility(View.GONE);
        });

        btnDone.setOnClickListener(v -> dialog.dismiss());

        dialog.setContentView(view);
        dialog.show();
    }

    private void saveSet(String key, String kg, String reps) {
        try {
            String existing = prefs.getString(key, "[]");
            JSONArray array = new JSONArray(existing);
            JSONObject entry = new JSONObject();
            entry.put("kg", kg);
            entry.put("reps", reps);
            array.put(entry);
            prefs.edit().putString(key, array.toString()).apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void loadSets(LinearLayout container, String key) {
        container.removeAllViews();
        try {
            String existing = prefs.getString(key, "[]");
            JSONArray array = new JSONArray(existing);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String kg   = obj.getString("kg");
                String reps = obj.getString("reps");
                addSetRow(container, i + 1, kg, reps);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void addSetRow(LinearLayout container, int setNumber, String kg, String reps) {
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        row.setPadding(0, 8, 0, 8);

        TextView tvSet  = makeCell(String.valueOf(setNumber), "#4CAF50");
        TextView tvKg   = makeCell(kg + " kg", "#FFFFFF");
        TextView tvReps = makeCell(reps + " reps", "#FFFFFF");

        row.addView(tvSet);
        row.addView(tvKg);
        row.addView(tvReps);
        container.addView(row);
    }

    private TextView makeCell(String text, String color) {
        TextView tv = new TextView(context);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        tv.setLayoutParams(params);
        tv.setText(text);
        tv.setTextColor(android.graphics.Color.parseColor(color));
        tv.setGravity(android.view.Gravity.CENTER);
        tv.setTextSize(14);
        return tv;
    }

    @Override
    public int getItemCount() { return exercises.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivExercise;
        TextView tvName, tvSets;
        CheckBox cbSelect;
        ImageButton btnExpand;
        LinearLayout expandPanel, setsContainer;
        EditText etKg, etReps;
        Button btnAddSet;

        ViewHolder(View itemView) {
            super(itemView);
            ivExercise    = itemView.findViewById(R.id.ivExercise);
            tvName        = itemView.findViewById(R.id.tvExerciseName);
            tvSets        = itemView.findViewById(R.id.tvExerciseSets);
            cbSelect      = itemView.findViewById(R.id.cbSelect);
            btnExpand     = itemView.findViewById(R.id.btnExpand);
            expandPanel   = itemView.findViewById(R.id.expandPanel);
            setsContainer = itemView.findViewById(R.id.setsContainer);
            etKg          = itemView.findViewById(R.id.etKg);
            etReps        = itemView.findViewById(R.id.etReps);
            btnAddSet     = itemView.findViewById(R.id.btnAddSet);
        }
    }
}