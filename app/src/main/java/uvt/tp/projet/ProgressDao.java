package uvt.tp.projet;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/**
 * Data Access Object (DAO) for the Progress table.
 * Contains methods for performing CRUD operations on progress data.
 */
@Dao
public interface ProgressDao {
    
    /**
     * Inserts a new progress entry into the database.
     * @param entry The entry to be saved.
     */
    @Insert
    void insert(ProgressEntry entry);

    /**
     * Retrieves all progress entries from the database, ordered by time.
     * @return A list of progress entries.
     */
    @Query("SELECT * FROM progress_table ORDER BY timestamp ASC")
    List<ProgressEntry> getAllProgress();

    /**
     * Deletes the most recent entry from the progress table.
     * Typically used for undoing the last logged value.
     */
    @Query("DELETE FROM progress_table WHERE id = (SELECT MAX(id) FROM progress_table)")
    void deleteLastEntry();
}