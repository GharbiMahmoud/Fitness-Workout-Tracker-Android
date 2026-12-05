package uvt.tp.projet;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Room Database class for the application.
 * Defines the database configuration and serves as the main access point to the persisted data.
 */
@Database(entities = {ProgressEntry.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    
    // Singleton instance of the database
    private static AppDatabase instance;

    /**
     * @return The Data Access Object (DAO) for progress entries.
     */
    public abstract ProgressDao progressDao();

    /**
     * Gets the singleton instance of AppDatabase.
     * @param context Application context.
     * @return The AppDatabase instance.
     */
    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            // Initialize the database if it hasn't been created yet
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "fitness_db")
                    .allowMainThreadQueries() // Allowed for simplicity in this project; use background threads for production
                    .build();
        }
        return instance;
    }
}