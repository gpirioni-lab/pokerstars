package com.urbanairship.analytics.data;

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

public final class AnalyticsDatabase_Impl extends AnalyticsDatabase {

    /* renamed from: f  reason: collision with root package name */
    private volatile EventDao f36499f;

    class a extends o0.b {
        a(int i10) {
            super(i10);
        }

        public void createAllTables(j jVar) {
            jVar.q("CREATE TABLE IF NOT EXISTS `events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `type` TEXT, `eventId` TEXT, `time` TEXT, `data` TEXT, `sessionId` TEXT, `eventSize` INTEGER NOT NULL)");
            jVar.q("CREATE UNIQUE INDEX IF NOT EXISTS `index_events_eventId` ON `events` (`eventId`)");
            jVar.q("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            jVar.q("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '207c96f5c0531578ea783ce59c607d01')");
        }

        public void dropAllTables(j jVar) {
            jVar.q("DROP TABLE IF EXISTS `events`");
            if (AnalyticsDatabase_Impl.this.mCallbacks != null) {
                int size = AnalyticsDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) AnalyticsDatabase_Impl.this.mCallbacks.get(i10)).b(jVar);
                }
            }
        }

        public void onCreate(j jVar) {
            if (AnalyticsDatabase_Impl.this.mCallbacks != null) {
                int size = AnalyticsDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) AnalyticsDatabase_Impl.this.mCallbacks.get(i10)).a(jVar);
                }
            }
        }

        public void onOpen(j jVar) {
            j unused = AnalyticsDatabase_Impl.this.mDatabase = jVar;
            AnalyticsDatabase_Impl.this.internalInitInvalidationTracker(jVar);
            if (AnalyticsDatabase_Impl.this.mCallbacks != null) {
                int size = AnalyticsDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) AnalyticsDatabase_Impl.this.mCallbacks.get(i10)).c(jVar);
                }
            }
        }

        public void onPostMigrate(j jVar) {
        }

        public void onPreMigrate(j jVar) {
            b.b(jVar);
        }

        public o0.c onValidateSchema(j jVar) {
            HashMap hashMap = new HashMap(7);
            hashMap.put(TtmlNode.ATTR_ID, new e.a(TtmlNode.ATTR_ID, "INTEGER", true, 1, (String) null, 1));
            hashMap.put(SessionDescription.ATTR_TYPE, new e.a(SessionDescription.ATTR_TYPE, "TEXT", false, 0, (String) null, 1));
            hashMap.put("eventId", new e.a("eventId", "TEXT", false, 0, (String) null, 1));
            hashMap.put("time", new e.a("time", "TEXT", false, 0, (String) null, 1));
            hashMap.put("data", new e.a("data", "TEXT", false, 0, (String) null, 1));
            hashMap.put("sessionId", new e.a("sessionId", "TEXT", false, 0, (String) null, 1));
            hashMap.put("eventSize", new e.a("eventSize", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new e.C0006e("index_events_eventId", true, Arrays.asList(new String[]{"eventId"}), Arrays.asList(new String[]{"ASC"})));
            e eVar = new e("events", hashMap, hashSet, hashSet2);
            e a10 = e.a(jVar, "events");
            if (eVar.equals(a10)) {
                return new o0.c(true, (String) null);
            }
            return new o0.c(false, "events(com.urbanairship.analytics.data.EventEntity).\n Expected:\n" + eVar + "\n Found:\n" + a10);
        }
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        j writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.q("DELETE FROM `events`");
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
        return new q(this, new HashMap(0), new HashMap(0), "events");
    }

    /* access modifiers changed from: protected */
    public k createOpenHelper(h hVar) {
        return hVar.f6622c.create(k.b.a(hVar.f6620a).d(hVar.f6621b).c(new o0(hVar, new a(3), "207c96f5c0531578ea783ce59c607d01", "93e1ac461cee9254319cdc372fa539bf")).b());
    }

    public List<z2.b> getAutoMigrations(@NonNull Map<Class<? extends z2.a>, z2.a> map) {
        return Arrays.asList(new z2.b[0]);
    }

    public EventDao getEventDao() {
        EventDao eventDao;
        if (this.f36499f != null) {
            return this.f36499f;
        }
        synchronized (this) {
            if (this.f36499f == null) {
                this.f36499f = new EventDao_Impl(this);
            }
            eventDao = this.f36499f;
        }
        return eventDao;
    }

    public Set<Class<? extends z2.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(EventDao.class, EventDao_Impl.getRequiredConverters());
        return hashMap;
    }
}
