package androidx.work.impl;

import a3.e;
import androidx.annotation.NonNull;
import androidx.room.h;
import androidx.room.m0;
import androidx.room.o0;
import androidx.work.impl.model.RawWorkInfoDao_Impl;
import androidx.work.impl.model.WorkSpecDao_Impl;
import c3.j;
import c3.k;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r3.b;
import r3.c;
import r3.e;
import r3.f;
import r3.g;
import r3.i;
import r3.n;
import r3.o;
import r3.q;
import r3.r;
import r3.t;
import r3.w;
import r3.x;

public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: e  reason: collision with root package name */
    private volatile t f7405e;

    /* renamed from: f  reason: collision with root package name */
    private volatile b f7406f;

    /* renamed from: g  reason: collision with root package name */
    private volatile w f7407g;

    /* renamed from: h  reason: collision with root package name */
    private volatile i f7408h;

    /* renamed from: i  reason: collision with root package name */
    private volatile n f7409i;

    /* renamed from: j  reason: collision with root package name */
    private volatile q f7410j;

    /* renamed from: k  reason: collision with root package name */
    private volatile e f7411k;

    class a extends o0.b {
        a(int i10) {
            super(i10);
        }

        public void createAllTables(j jVar) {
            jVar.q("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            jVar.q("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            jVar.q("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            jVar.q("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            jVar.q("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            jVar.q("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            jVar.q("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            jVar.q("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            jVar.q("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            jVar.q("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            jVar.q("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            jVar.q("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            jVar.q("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            jVar.q("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            jVar.q("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        }

        public void dropAllTables(j jVar) {
            jVar.q("DROP TABLE IF EXISTS `Dependency`");
            jVar.q("DROP TABLE IF EXISTS `WorkSpec`");
            jVar.q("DROP TABLE IF EXISTS `WorkTag`");
            jVar.q("DROP TABLE IF EXISTS `SystemIdInfo`");
            jVar.q("DROP TABLE IF EXISTS `WorkName`");
            jVar.q("DROP TABLE IF EXISTS `WorkProgress`");
            jVar.q("DROP TABLE IF EXISTS `Preference`");
            if (WorkDatabase_Impl.this.mCallbacks != null) {
                int size = WorkDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) WorkDatabase_Impl.this.mCallbacks.get(i10)).b(jVar);
                }
            }
        }

        public void onCreate(j jVar) {
            if (WorkDatabase_Impl.this.mCallbacks != null) {
                int size = WorkDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) WorkDatabase_Impl.this.mCallbacks.get(i10)).a(jVar);
                }
            }
        }

        public void onOpen(j jVar) {
            j unused = WorkDatabase_Impl.this.mDatabase = jVar;
            jVar.q("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(jVar);
            if (WorkDatabase_Impl.this.mCallbacks != null) {
                int size = WorkDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) WorkDatabase_Impl.this.mCallbacks.get(i10)).c(jVar);
                }
            }
        }

        public void onPostMigrate(j jVar) {
        }

        public void onPreMigrate(j jVar) {
            a3.b.b(jVar);
        }

        public o0.c onValidateSchema(j jVar) {
            j jVar2 = jVar;
            HashMap hashMap = new HashMap(2);
            hashMap.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 1, (String) null, 1));
            hashMap.put("prerequisite_id", new e.a("prerequisite_id", "TEXT", true, 2, (String) null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{TtmlNode.ATTR_ID})));
            hashSet.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{TtmlNode.ATTR_ID})));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new e.C0006e("index_Dependency_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
            hashSet2.add(new e.C0006e("index_Dependency_prerequisite_id", false, Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"ASC"})));
            a3.e eVar = new a3.e("Dependency", hashMap, hashSet, hashSet2);
            a3.e a10 = a3.e.a(jVar2, "Dependency");
            if (!eVar.equals(a10)) {
                return new o0.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + a10);
            }
            HashMap hashMap2 = new HashMap(27);
            hashMap2.put(TtmlNode.ATTR_ID, new e.a(TtmlNode.ATTR_ID, "TEXT", true, 1, (String) null, 1));
            hashMap2.put(RemoteConfigConstants.ResponseFieldKey.STATE, new e.a(RemoteConfigConstants.ResponseFieldKey.STATE, "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("worker_class_name", new e.a("worker_class_name", "TEXT", true, 0, (String) null, 1));
            hashMap2.put("input_merger_class_name", new e.a("input_merger_class_name", "TEXT", false, 0, (String) null, 1));
            hashMap2.put("input", new e.a("input", "BLOB", true, 0, (String) null, 1));
            hashMap2.put("output", new e.a("output", "BLOB", true, 0, (String) null, 1));
            hashMap2.put("initial_delay", new e.a("initial_delay", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("interval_duration", new e.a("interval_duration", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("flex_duration", new e.a("flex_duration", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("run_attempt_count", new e.a("run_attempt_count", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("backoff_policy", new e.a("backoff_policy", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("backoff_delay_duration", new e.a("backoff_delay_duration", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("last_enqueue_time", new e.a("last_enqueue_time", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("minimum_retention_duration", new e.a("minimum_retention_duration", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("schedule_requested_at", new e.a("schedule_requested_at", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("run_in_foreground", new e.a("run_in_foreground", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("out_of_quota_policy", new e.a("out_of_quota_policy", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("period_count", new e.a("period_count", "INTEGER", true, 0, SessionDescription.SUPPORTED_SDP_VERSION, 1));
            hashMap2.put("generation", new e.a("generation", "INTEGER", true, 0, SessionDescription.SUPPORTED_SDP_VERSION, 1));
            hashMap2.put("required_network_type", new e.a("required_network_type", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("requires_charging", new e.a("requires_charging", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("requires_device_idle", new e.a("requires_device_idle", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("requires_battery_not_low", new e.a("requires_battery_not_low", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("requires_storage_not_low", new e.a("requires_storage_not_low", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("trigger_content_update_delay", new e.a("trigger_content_update_delay", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("trigger_max_content_delay", new e.a("trigger_max_content_delay", "INTEGER", true, 0, (String) null, 1));
            hashMap2.put("content_uri_triggers", new e.a("content_uri_triggers", "BLOB", true, 0, (String) null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new e.C0006e("index_WorkSpec_schedule_requested_at", false, Arrays.asList(new String[]{"schedule_requested_at"}), Arrays.asList(new String[]{"ASC"})));
            hashSet4.add(new e.C0006e("index_WorkSpec_last_enqueue_time", false, Arrays.asList(new String[]{"last_enqueue_time"}), Arrays.asList(new String[]{"ASC"})));
            a3.e eVar2 = new a3.e("WorkSpec", hashMap2, hashSet3, hashSet4);
            a3.e a11 = a3.e.a(jVar2, "WorkSpec");
            if (!eVar2.equals(a11)) {
                return new o0.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + a11);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("tag", new e.a("tag", "TEXT", true, 1, (String) null, 1));
            hashMap3.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 2, (String) null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{TtmlNode.ATTR_ID})));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new e.C0006e("index_WorkTag_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
            a3.e eVar3 = new a3.e("WorkTag", hashMap3, hashSet5, hashSet6);
            a3.e a12 = a3.e.a(jVar2, "WorkTag");
            if (!eVar3.equals(a12)) {
                return new o0.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + a12);
            }
            HashMap hashMap4 = new HashMap(3);
            hashMap4.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 1, (String) null, 1));
            hashMap4.put("generation", new e.a("generation", "INTEGER", true, 2, SessionDescription.SUPPORTED_SDP_VERSION, 1));
            hashMap4.put("system_id", new e.a("system_id", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{TtmlNode.ATTR_ID})));
            a3.e eVar4 = new a3.e("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
            a3.e a13 = a3.e.a(jVar2, "SystemIdInfo");
            if (!eVar4.equals(a13)) {
                return new o0.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + a13);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put(AppMeasurementSdk.ConditionalUserProperty.NAME, new e.a(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT", true, 1, (String) null, 1));
            hashMap5.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 2, (String) null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{TtmlNode.ATTR_ID})));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new e.C0006e("index_WorkName_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
            a3.e eVar5 = new a3.e("WorkName", hashMap5, hashSet8, hashSet9);
            a3.e a14 = a3.e.a(jVar2, "WorkName");
            if (!eVar5.equals(a14)) {
                return new o0.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + a14);
            }
            HashMap hashMap6 = new HashMap(2);
            hashMap6.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 1, (String) null, 1));
            hashMap6.put("progress", new e.a("progress", "BLOB", true, 0, (String) null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{TtmlNode.ATTR_ID})));
            a3.e eVar6 = new a3.e("WorkProgress", hashMap6, hashSet10, new HashSet(0));
            a3.e a15 = a3.e.a(jVar2, "WorkProgress");
            if (!eVar6.equals(a15)) {
                return new o0.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + a15);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put("key", new e.a("key", "TEXT", true, 1, (String) null, 1));
            hashMap7.put("long_value", new e.a("long_value", "INTEGER", false, 0, (String) null, 1));
            a3.e eVar7 = new a3.e("Preference", hashMap7, new HashSet(0), new HashSet(0));
            a3.e a16 = a3.e.a(jVar2, "Preference");
            if (eVar7.equals(a16)) {
                return new o0.c(true, (String) null);
            }
            return new o0.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + a16);
        }
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        j writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.q("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.q("DELETE FROM `Dependency`");
            writableDatabase.q("DELETE FROM `WorkSpec`");
            writableDatabase.q("DELETE FROM `WorkTag`");
            writableDatabase.q("DELETE FROM `SystemIdInfo`");
            writableDatabase.q("DELETE FROM `WorkName`");
            writableDatabase.q("DELETE FROM `WorkProgress`");
            writableDatabase.q("DELETE FROM `Preference`");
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
    public androidx.room.q createInvalidationTracker() {
        return new androidx.room.q(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    /* access modifiers changed from: protected */
    public k createOpenHelper(h hVar) {
        return hVar.f6622c.create(k.b.a(hVar.f6620a).d(hVar.f6621b).c(new o0(hVar, new a(16), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e")).b());
    }

    public b d() {
        b bVar;
        if (this.f7406f != null) {
            return this.f7406f;
        }
        synchronized (this) {
            if (this.f7406f == null) {
                this.f7406f = new c(this);
            }
            bVar = this.f7406f;
        }
        return bVar;
    }

    public r3.e e() {
        r3.e eVar;
        if (this.f7411k != null) {
            return this.f7411k;
        }
        synchronized (this) {
            if (this.f7411k == null) {
                this.f7411k = new f(this);
            }
            eVar = this.f7411k;
        }
        return eVar;
    }

    public i f() {
        i iVar;
        if (this.f7408h != null) {
            return this.f7408h;
        }
        synchronized (this) {
            if (this.f7408h == null) {
                this.f7408h = new r3.j(this);
            }
            iVar = this.f7408h;
        }
        return iVar;
    }

    public n g() {
        n nVar;
        if (this.f7409i != null) {
            return this.f7409i;
        }
        synchronized (this) {
            if (this.f7409i == null) {
                this.f7409i = new o(this);
            }
            nVar = this.f7409i;
        }
        return nVar;
    }

    public List<z2.b> getAutoMigrations(@NonNull Map<Class<? extends z2.a>, z2.a> map) {
        return Arrays.asList(new z2.b[]{new c0(), new d0()});
    }

    public Set<Class<? extends z2.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(t.class, WorkSpecDao_Impl.w());
        hashMap.put(b.class, c.e());
        hashMap.put(w.class, x.d());
        hashMap.put(i.class, r3.j.h());
        hashMap.put(n.class, o.c());
        hashMap.put(q.class, r.a());
        hashMap.put(r3.e.class, f.c());
        hashMap.put(g.class, RawWorkInfoDao_Impl.a());
        return hashMap;
    }

    public q h() {
        q qVar;
        if (this.f7410j != null) {
            return this.f7410j;
        }
        synchronized (this) {
            if (this.f7410j == null) {
                this.f7410j = new r(this);
            }
            qVar = this.f7410j;
        }
        return qVar;
    }

    public t i() {
        t tVar;
        if (this.f7405e != null) {
            return this.f7405e;
        }
        synchronized (this) {
            if (this.f7405e == null) {
                this.f7405e = new WorkSpecDao_Impl(this);
            }
            tVar = this.f7405e;
        }
        return tVar;
    }

    public w j() {
        w wVar;
        if (this.f7407g != null) {
            return this.f7407g;
        }
        synchronized (this) {
            if (this.f7407g == null) {
                this.f7407g = new x(this);
            }
            wVar = this.f7407g;
        }
        return wVar;
    }
}
