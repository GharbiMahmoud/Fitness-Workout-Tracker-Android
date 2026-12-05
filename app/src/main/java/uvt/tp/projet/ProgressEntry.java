package uvt.tp.projet;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entity class representing a single progress entry in the database.
 * Each entry records a performance value at a specific point in time.
 */
@Entity(tableName = "progress_table")
public class ProgressEntry {
    
    // Primary key for the database table, automatically incremented
    @PrimaryKey(autoGenerate = true)
    public int id;

    // The date and time (in milliseconds) when the entry was recorded
    public long timestamp; 
    
    // The metric value (e.g., weight lifted, body weight, etc.)
    public float value;    

    /**
     * Constructor for creating a new ProgressEntry.
     * @param value The numerical performance value.
     * @param timestamp The time of the entry.
     */
    public ProgressEntry(float value, long timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }
}