package uvt.tp.projet;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

public class TrainingFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_training, container, false);

        // Cards
        ConstraintLayout cardBeginner  = view.findViewById(R.id.cardBeginner);
        ConstraintLayout cardInterm    = view.findViewById(R.id.cardInterm5);
        ConstraintLayout cardAdvanced  = view.findViewById(R.id.cardAdvanced6);
        ConstraintLayout cardNutrition = view.findViewById(R.id.cardNutrition);

        // Buttons
        Button btnBeginner  = view.findViewById(R.id.btnStartBeginner);
        Button btnInterm    = view.findViewById(R.id.btnStartInterm);
        Button btnAdvanced  = view.findViewById(R.id.btnStartAdvanced);
        Button btnTips      = view.findViewById(R.id.btnViewTips);

        // Card clicks
        cardBeginner.setOnClickListener(v -> startActivity(new Intent(getActivity(), BeginnerActivity.class)));
        cardInterm.setOnClickListener(v -> startActivity(new Intent(getActivity(), IntermediateActivity.class)));
        cardAdvanced.setOnClickListener(v -> startActivity(new Intent(getActivity(), AdvancedActivity.class)));
        cardNutrition.setOnClickListener(v -> startActivity(new Intent(getActivity(), TipsActivity.class)));

        // Button clicks
        btnBeginner.setOnClickListener(v -> startActivity(new Intent(getActivity(), BeginnerActivity.class)));
        btnInterm.setOnClickListener(v -> startActivity(new Intent(getActivity(), IntermediateActivity.class)));
        btnAdvanced.setOnClickListener(v -> startActivity(new Intent(getActivity(), AdvancedActivity.class)));
        btnTips.setOnClickListener(v -> startActivity(new Intent(getActivity(), TipsActivity.class)));

        return view;
    }
}