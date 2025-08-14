package mg;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import java.io.File;
import java.util.HashMap;
import qg.i;

public class a extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    private static final String f39336a = a.class.getName();

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<String, a> f39337b = new HashMap<>();

    private a(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @NonNull
    public static synchronized a a(@NonNull Context context, @NonNull String str) {
        synchronized (a.class) {
            if (f39337b.containsKey(str)) {
                a aVar = f39337b.get(str);
                return aVar;
            }
            String str2 = "snowplowEvents-" + str.replaceAll("[^a-zA-Z0-9_]+", "-") + ".sqlite";
            b(context, str2);
            a aVar2 = new a(context.getApplicationContext(), str2);
            f39337b.put(str, aVar2);
            return aVar2;
        }
    }

    private static boolean b(@NonNull Context context, String str) {
        File databasePath = context.getDatabasePath("snowplowEvents.sqlite");
        File databasePath2 = context.getDatabasePath("snowplowEvents.sqlite-wal");
        File databasePath3 = context.getDatabasePath("snowplowEvents.sqlite-shm");
        File parentFile = databasePath.getParentFile();
        File file = new File(parentFile, str);
        File file2 = new File(parentFile, str + "-wal");
        File file3 = new File(parentFile, str + "-shm");
        if (!databasePath.renameTo(file) || !databasePath2.renameTo(file2) || !databasePath3.renameTo(file3)) {
            return false;
        }
        return true;
    }

    public void onCreate(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS 'events' (id INTEGER PRIMARY KEY, eventData BLOB, dateCreated TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
    }

    public void onUpgrade(@NonNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        i.a(f39336a, "Upgrade not implemented, resetting database...", new Object[0]);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'events'");
        onCreate(sQLiteDatabase);
    }
}
