package uvt.tp.projet;

public class ExerciseItem {
    private String name;
    private int imageRes;
    private String sets;
    private String description;
    private String focusArea;
    private String equipment;
    private String preparation;
    private boolean isSelected;
    private boolean isExpanded;

    public ExerciseItem(String name, int imageRes, String sets) {
        this(name, imageRes, sets, "", "", "", "");
    }

    public ExerciseItem(String name, int imageRes, String sets, String description, String focusArea, String equipment, String preparation) {
        this.name = name;
        this.imageRes = imageRes;
        this.sets = sets;
        this.description = description;
        this.focusArea = focusArea;
        this.equipment = equipment;
        this.preparation = preparation;
        this.isSelected = false;
    }

    public String getName() { return name; }
    public int getImageRes() { return imageRes; }
    public String getSets() { return sets; }
    public String getDescription() { return description; }
    public String getFocusArea() { return focusArea; }
    public String getEquipment() { return equipment; }
    public String getPreparation() { return preparation; }

    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }

    public boolean isExpanded() { return isExpanded; }
    public void setExpanded(boolean expanded) { isExpanded = expanded; }
}