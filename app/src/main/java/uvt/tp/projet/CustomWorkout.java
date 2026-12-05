package uvt.tp.projet;

import java.util.List;

public class CustomWorkout {
    private String name;
    private List<ExerciseItem> exercises;

    public CustomWorkout(String name, List<ExerciseItem> exercises) {
        this.name = name;
        this.exercises = exercises;
    }

    public String getName() { return name; }
    public List<ExerciseItem> getExercises() { return exercises; }
}