package com.urbanairship.analytics.data;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.room.l0;
import androidx.room.m0;
import androidx.sqlite.db.framework.e;
import c3.j;
import c3.k;
import com.urbanairship.UALog;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.db.RetryingSQLiteOpenHelper;
import java.io.File;

public abstract class AnalyticsDatabase extends m0 {

    /* renamed from: d  reason: collision with root package name */
    static final z2.b f36497d = new a(1, 2);

    /* renamed from: e  reason: collision with root package name */
    static final z2.b f36498e = new b(2, 3);

    class a extends z2.b {
        a(int i10, int i11) {
            super(i10, i11);
        }

        public void migrate(@NonNull j jVar) {
            jVar.q("CREATE TABLE events_new (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, type TEXT, eventId TEXT, time TEXT, data TEXT, sessionId TEXT, eventSize INTEGER NOT NULL);");
            jVar.q("INSERT INTO events_new (id, type, eventId, time, data, sessionId, eventSize) SELECT _id, type, event_id, time, data, session_id, event_size FROM events");
            jVar.q("DROP TABLE events");
            jVar.q("ALTER TABLE events_new RENAME TO events");
        }
    }

    class b extends z2.b {
        b(int i10, int i11) {
            super(i10, i11);
        }

        public void migrate(@NonNull j jVar) {
            jVar.q("DELETE FROM events WHERE id NOT IN (SELECT MIN(id) FROM events GROUP BY eventId)");
            jVar.q("CREATE UNIQUE INDEX IF NOT EXISTS `index_events_eventId` ON `events` (`eventId`)");
        }
    }

    private static String a(@NonNull Context context, @NonNull AirshipRuntimeConfig airshipRuntimeConfig) {
        File file = new File(androidx.core.content.a.getNoBackupFilesDir(context), "com.urbanairship.databases");
        File file2 = new File(file, airshipRuntimeConfig.getConfigOptions().appKey + "_" + "ua_analytics.db");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(airshipRuntimeConfig.getConfigOptions().appKey);
        sb2.append("_analytics");
        File file3 = new File(androidx.core.content.a.getNoBackupFilesDir(context), sb2.toString());
        if (file2.exists() && !file3.exists() && !file2.renameTo(file3)) {
            UALog.w("Failed to move analytics db: %s -> %s", file2.getPath(), file3.getPath());
        }
        return file3.getAbsolutePath();
    }

    public static AnalyticsDatabase createDatabase(@NonNull Context context, @NonNull AirshipRuntimeConfig airshipRuntimeConfig) {
        String a10 = a(context, airshipRuntimeConfig);
        return l0.a(context, AnalyticsDatabase.class, a10).g(new RetryingSQLiteOpenHelper.Factory(new e(), true)).b(f36497d, f36498e).e().d();
    }

    @VisibleForTesting
    public static AnalyticsDatabase createInMemoryDatabase(@NonNull Context context) {
        return l0.c(context, AnalyticsDatabase.class).c().d();
    }

    public boolean exists(Context context) {
        k openHelper = getOpenHelper();
        if (openHelper.getDatabaseName() == null || context.getDatabasePath(openHelper.getDatabaseName()).exists()) {
            return true;
        }
        return false;
    }

    public abstract EventDao getEventDao();
}
