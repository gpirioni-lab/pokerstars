package com.urbanairship;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.room.l0;
import androidx.room.m0;
import c3.j;
import java.io.File;
import z2.b;

public abstract class PreferenceDataDatabase extends m0 {

    /* renamed from: d  reason: collision with root package name */
    static final b f36268d = new a(1, 2);

    class a extends b {
        a(int i10, int i11) {
            super(i10, i11);
        }

        public void migrate(j jVar) {
            jVar.q("CREATE TABLE preferences_new (_id TEXT PRIMARY KEY NOT NULL, value TEXT);");
            jVar.q("INSERT INTO preferences_new (_id, value) SELECT _id, value FROM preferences");
            jVar.q("DROP TABLE preferences");
            jVar.q("ALTER TABLE preferences_new RENAME TO preferences");
        }
    }

    public static PreferenceDataDatabase createDatabase(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions) {
        return l0.a(context, PreferenceDataDatabase.class, new File(new File(androidx.core.content.a.getNoBackupFilesDir(context), "com.urbanairship.databases"), airshipConfigOptions.appKey + "_" + "ua_preferences.db").getAbsolutePath()).b(f36268d).f().d();
    }

    @VisibleForTesting
    public static PreferenceDataDatabase createInMemoryDatabase(@NonNull Context context) {
        return l0.c(context, PreferenceDataDatabase.class).c().d();
    }

    public boolean exists(@NonNull Context context) {
        if (getOpenHelper().getDatabaseName() == null || context.getDatabasePath(getOpenHelper().getDatabaseName()).exists()) {
            return true;
        }
        return false;
    }

    public abstract PreferenceDataDao getDao();
}
