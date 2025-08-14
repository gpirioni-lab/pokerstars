package com.urbanairship;

import a3.b;
import a3.e;
import androidx.annotation.NonNull;
import androidx.room.h;
import androidx.room.m0;
import androidx.room.o0;
import androidx.room.q;
import c3.j;
import c3.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PreferenceDataDatabase_Impl extends PreferenceDataDatabase {

    /* renamed from: e  reason: collision with root package name */
    private volatile PreferenceDataDao f36269e;

    class a extends o0.b {
        a(int i10) {
            super(i10);
        }

        public void createAllTables(j jVar) {
            jVar.q("CREATE TABLE IF NOT EXISTS `preferences` (`_id` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`_id`))");
            jVar.q("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            jVar.q("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1146f4c5ff2c986072906aee3af2535f')");
        }

        public void dropAllTables(j jVar) {
            jVar.q("DROP TABLE IF EXISTS `preferences`");
            if (PreferenceDataDatabase_Impl.this.mCallbacks != null) {
                int size = PreferenceDataDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) PreferenceDataDatabase_Impl.this.mCallbacks.get(i10)).b(jVar);
                }
            }
        }

        public void onCreate(j jVar) {
            if (PreferenceDataDatabase_Impl.this.mCallbacks != null) {
                int size = PreferenceDataDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) PreferenceDataDatabase_Impl.this.mCallbacks.get(i10)).a(jVar);
                }
            }
        }

        public void onOpen(j jVar) {
            j unused = PreferenceDataDatabase_Impl.this.mDatabase = jVar;
            PreferenceDataDatabase_Impl.this.internalInitInvalidationTracker(jVar);
            if (PreferenceDataDatabase_Impl.this.mCallbacks != null) {
                int size = PreferenceDataDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) PreferenceDataDatabase_Impl.this.mCallbacks.get(i10)).c(jVar);
                }
            }
        }

        public void onPostMigrate(j jVar) {
        }

        public void onPreMigrate(j jVar) {
            b.b(jVar);
        }

        public o0.c onValidateSchema(j jVar) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("_id", new e.a("_id", "TEXT", true, 1, (String) null, 1));
            hashMap.put("value", new e.a("value", "TEXT", false, 0, (String) null, 1));
            e eVar = new e("preferences", hashMap, new HashSet(0), new HashSet(0));
            e a10 = e.a(jVar, "preferences");
            if (eVar.equals(a10)) {
                return new o0.c(true, (String) null);
            }
            return new o0.c(false, "preferences(com.urbanairship.PreferenceData).\n Expected:\n" + eVar + "\n Found:\n" + a10);
        }
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        j writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.q("DELETE FROM `preferences`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.B0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.K0()) {
                writableDatabase.q("VACUUM");
            }
        }
    }

    /* access modifiers changed from: protected */
    public q createInvalidationTracker() {
        return new q(this, new HashMap(0), new HashMap(0), "preferences");
    }

    /* access modifiers changed from: protected */
    public k createOpenHelper(h hVar) {
        return hVar.f6622c.create(k.b.a(hVar.f6620a).d(hVar.f6621b).c(new o0(hVar, new a(2), "1146f4c5ff2c986072906aee3af2535f", "4bfc112e4986489ec8dd7db647ee82f8")).b());
    }

    public List<z2.b> getAutoMigrations(@NonNull Map<Class<? extends z2.a>, z2.a> map) {
        return Arrays.asList(new z2.b[0]);
    }

    public PreferenceDataDao getDao() {
        PreferenceDataDao preferenceDataDao;
        if (this.f36269e != null) {
            return this.f36269e;
        }
        synchronized (this) {
            if (this.f36269e == null) {
                this.f36269e = new PreferenceDataDao_Impl(this);
            }
            preferenceDataDao = this.f36269e;
        }
        return preferenceDataDao;
    }

    public Set<Class<? extends z2.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(PreferenceDataDao.class, PreferenceDataDao_Impl.getRequiredConverters());
        return hashMap;
    }
}
