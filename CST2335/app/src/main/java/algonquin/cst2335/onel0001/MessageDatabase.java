package algonquin.cst2335.onel0001;

import androidx.room.Database;
import androidx.room.RoomDatabase;

/*
 * Room database that stores ChatMessage rows and exposes them through ChatMessageDAO.
 * Bump `version` whenever the ChatMessage schema changes (column added/removed).
 */

@Database(entities = {ChatMessage.class}, version = 1)
public abstract class MessageDatabase extends RoomDatabase {
    public abstract ChatMessageDAO cmDAO();
}
