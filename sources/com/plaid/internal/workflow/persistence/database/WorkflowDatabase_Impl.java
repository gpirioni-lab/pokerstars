package com.plaid.internal.workflow.persistence.database;

import a3.b;
import a3.e;
import androidx.annotation.NonNull;
import androidx.room.h;
import androidx.room.m0;
import androidx.room.o0;
import androidx.room.q;
import c3.j;
import c3.k;
import com.plaid.internal.a9;
import com.plaid.internal.ah;
import com.plaid.internal.ua;
import com.plaid.internal.va;
import com.plaid.internal.z8;
import com.plaid.internal.zg;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class WorkflowDatabase_Impl extends WorkflowDatabase {

    /* renamed from: a  reason: collision with root package name */
    public volatile ua f23590a;

    /* renamed from: b  reason: collision with root package name */
    public volatile z8 f23591b;

    /* renamed from: c  reason: collision with root package name */
    public volatile zg f23592c;

    public class a extends o0.b {
        public a(int i10) {
            super(i10);
        }

        public void createAllTables(j jVar) {
            jVar.q("CREATE TABLE IF NOT EXISTS `workflow_pane` (`workflow_id` TEXT NOT NULL, `id` TEXT NOT NULL, `model` BLOB NOT NULL, PRIMARY KEY(`workflow_id`, `id`))");
            jVar.q("CREATE TABLE IF NOT EXISTS `workflow_local_key_values` (`pane_id` TEXT NOT NULL, `key` TEXT NOT NULL, `string` TEXT, `byte_array` BLOB, PRIMARY KEY(`pane_id`, `key`))");
            jVar.q("CREATE TABLE IF NOT EXISTS `workflow_analytics` (`workflow_id` TEXT NOT NULL, `id` TEXT NOT NULL, `analytics_model` BLOB NOT NULL, PRIMARY KEY(`workflow_id`, `id`))");
            jVar.q("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            jVar.q("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'bbbb42d6a8058409381c7dda80a54606')");
        }

        public void dropAllTables(j jVar) {
            jVar.q("DROP TABLE IF EXISTS `workflow_pane`");
            jVar.q("DROP TABLE IF EXISTS `workflow_local_key_values`");
            jVar.q("DROP TABLE IF EXISTS `workflow_analytics`");
            if (WorkflowDatabase_Impl.this.mCallbacks != null) {
                int size = WorkflowDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) WorkflowDatabase_Impl.this.mCallbacks.get(i10)).b(jVar);
                }
            }
        }

        public void onCreate(j jVar) {
            if (WorkflowDatabase_Impl.this.mCallbacks != null) {
                int size = WorkflowDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) WorkflowDatabase_Impl.this.mCallbacks.get(i10)).a(jVar);
                }
            }
        }

        public void onOpen(j jVar) {
            j unused = WorkflowDatabase_Impl.this.mDatabase = jVar;
            WorkflowDatabase_Impl.this.internalInitInvalidationTracker(jVar);
            if (WorkflowDatabase_Impl.this.mCallbacks != null) {
                int size = WorkflowDatabase_Impl.this.mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((m0.b) WorkflowDatabase_Impl.this.mCallbacks.get(i10)).c(jVar);
                }
            }
        }

        public void onPostMigrate(j jVar) {
        }

        public void onPreMigrate(j jVar) {
            b.b(jVar);
        }

        public o0.c onValidateSchema(j jVar) {
            j jVar2 = jVar;
            HashMap hashMap = new HashMap(3);
            hashMap.put("workflow_id", new e.a("workflow_id", "TEXT", true, 1, (String) null, 1));
            hashMap.put(TtmlNode.ATTR_ID, new e.a(TtmlNode.ATTR_ID, "TEXT", true, 2, (String) null, 1));
            hashMap.put("model", new e.a("model", "BLOB", true, 0, (String) null, 1));
            e eVar = new e("workflow_pane", hashMap, new HashSet(0), new HashSet(0));
            e a10 = e.a(jVar2, "workflow_pane");
            if (!eVar.equals(a10)) {
                return new o0.c(false, "workflow_pane(com.plaid.internal.workflow.persistence.database.model.PaneEntity).\n Expected:\n" + eVar + "\n Found:\n" + a10);
            }
            HashMap hashMap2 = new HashMap(4);
            hashMap2.put("pane_id", new e.a("pane_id", "TEXT", true, 1, (String) null, 1));
            hashMap2.put("key", new e.a("key", "TEXT", true, 2, (String) null, 1));
            hashMap2.put("string", new e.a("string", "TEXT", false, 0, (String) null, 1));
            hashMap2.put("byte_array", new e.a("byte_array", "BLOB", false, 0, (String) null, 1));
            e eVar2 = new e("workflow_local_key_values", hashMap2, new HashSet(0), new HashSet(0));
            e a11 = e.a(jVar2, "workflow_local_key_values");
            if (!eVar2.equals(a11)) {
                return new o0.c(false, "workflow_local_key_values(com.plaid.internal.workflow.persistence.database.model.LocalKeyValuesEntity).\n Expected:\n" + eVar2 + "\n Found:\n" + a11);
            }
            HashMap hashMap3 = new HashMap(3);
            hashMap3.put("workflow_id", new e.a("workflow_id", "TEXT", true, 1, (String) null, 1));
            hashMap3.put(TtmlNode.ATTR_ID, new e.a(TtmlNode.ATTR_ID, "TEXT", true, 2, (String) null, 1));
            hashMap3.put("analytics_model", new e.a("analytics_model", "BLOB", true, 0, (String) null, 1));
            e eVar3 = new e("workflow_analytics", hashMap3, new HashSet(0), new HashSet(0));
            e a12 = e.a(jVar2, "workflow_analytics");
            if (eVar3.equals(a12)) {
                return new o0.c(true, (String) null);
            }
            return new o0.c(false, "workflow_analytics(com.plaid.internal.workflow.persistence.database.model.WorkflowAnalyticsEntity).\n Expected:\n" + eVar3 + "\n Found:\n" + a12);
        }
    }

    public void clearAllTables() {
        assertNotMainThread();
        j writableDatabase = getOpenHelper().getWritableDatabase();
        try {
            beginTransaction();
            writableDatabase.q("DELETE FROM `workflow_pane`");
            writableDatabase.q("DELETE FROM `workflow_local_key_values`");
            writableDatabase.q("DELETE FROM `workflow_analytics`");
            setTransactionSuccessful();
        } finally {
            endTransaction();
            writableDatabase.B0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.K0()) {
                writableDatabase.q("VACUUM");
            }
        }
    }

    public q createInvalidationTracker() {
        return new q(this, new HashMap(0), new HashMap(0), "workflow_pane", "workflow_local_key_values", "workflow_analytics");
    }

    public k createOpenHelper(h hVar) {
        return hVar.f6622c.create(k.b.a(hVar.f6620a).d(hVar.f6621b).c(new o0(hVar, new a(3), "bbbb42d6a8058409381c7dda80a54606", "b05e367cc67e6caaadf5a14d5c557670")).b());
    }

    public List<z2.b> getAutoMigrations(@NonNull Map<Class<? extends z2.a>, z2.a> map) {
        return Arrays.asList(new z2.b[0]);
    }

    public Set<Class<? extends z2.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(ua.class, Collections.emptyList());
        hashMap.put(z8.class, Collections.emptyList());
        hashMap.put(zg.class, Collections.emptyList());
        return hashMap;
    }

    public zg c() {
        zg zgVar;
        if (this.f23592c != null) {
            return this.f23592c;
        }
        synchronized (this) {
            if (this.f23592c == null) {
                this.f23592c = new ah(this);
            }
            zgVar = this.f23592c;
        }
        return zgVar;
    }

    public z8 a() {
        z8 z8Var;
        if (this.f23591b != null) {
            return this.f23591b;
        }
        synchronized (this) {
            if (this.f23591b == null) {
                this.f23591b = new a9(this);
            }
            z8Var = this.f23591b;
        }
        return z8Var;
    }

    public ua b() {
        ua uaVar;
        if (this.f23590a != null) {
            return this.f23590a;
        }
        synchronized (this) {
            if (this.f23590a == null) {
                this.f23590a = new va(this);
            }
            uaVar = this.f23590a;
        }
        return uaVar;
    }
}
