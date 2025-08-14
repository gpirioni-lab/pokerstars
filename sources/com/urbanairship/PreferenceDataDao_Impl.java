package com.urbanairship;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.k;
import androidx.room.m0;
import androidx.room.p0;
import androidx.room.s0;
import c3.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PreferenceDataDao_Impl extends PreferenceDataDao {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f36261a;

    /* renamed from: b  reason: collision with root package name */
    private final k<PreferenceData> f36262b;

    /* renamed from: c  reason: collision with root package name */
    private final s0 f36263c;

    /* renamed from: d  reason: collision with root package name */
    private final s0 f36264d;

    class a extends k<PreferenceData> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, PreferenceData preferenceData) {
            String str = preferenceData.f36259a;
            if (str == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, str);
            }
            String str2 = preferenceData.f36260b;
            if (str2 == null) {
                nVar.H0(2);
            } else {
                nVar.o0(2, str2);
            }
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `preferences` (`_id`,`value`) VALUES (?,?)";
        }
    }

    class b extends s0 {
        b(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM preferences WHERE (`_id` == ?)";
        }
    }

    class c extends s0 {
        c(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM preferences";
        }
    }

    public PreferenceDataDao_Impl(m0 m0Var) {
        this.f36261a = m0Var;
        this.f36262b = new a(m0Var);
        this.f36263c = new b(m0Var);
        this.f36264d = new c(m0Var);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    public void delete(String str) {
        this.f36261a.assertNotSuspendingTransaction();
        n acquire = this.f36263c.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f36261a.beginTransaction();
        try {
            acquire.v();
            this.f36261a.setTransactionSuccessful();
        } finally {
            this.f36261a.endTransaction();
            this.f36263c.release(acquire);
        }
    }

    public void deleteAll() {
        this.f36261a.assertNotSuspendingTransaction();
        n acquire = this.f36264d.acquire();
        this.f36261a.beginTransaction();
        try {
            acquire.v();
            this.f36261a.setTransactionSuccessful();
        } finally {
            this.f36261a.endTransaction();
            this.f36264d.release(acquire);
        }
    }

    public List<PreferenceData> getPreferences() {
        Cursor c10;
        String str;
        String str2;
        p0 d10 = p0.d("SELECT * FROM preferences", 0);
        this.f36261a.assertNotSuspendingTransaction();
        this.f36261a.beginTransaction();
        try {
            c10 = a3.b.c(this.f36261a, d10, false, (CancellationSignal) null);
            int e10 = a3.a.e(c10, "_id");
            int e11 = a3.a.e(c10, "value");
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(e10)) {
                    str = null;
                } else {
                    str = c10.getString(e10);
                }
                if (c10.isNull(e11)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(e11);
                }
                arrayList.add(new PreferenceData(str, str2));
            }
            this.f36261a.setTransactionSuccessful();
            c10.close();
            d10.release();
            this.f36261a.endTransaction();
            return arrayList;
        } catch (Throwable th2) {
            this.f36261a.endTransaction();
            throw th2;
        }
    }

    public List<String> queryKeys() {
        Cursor c10;
        String str;
        p0 d10 = p0.d("SELECT _id FROM preferences", 0);
        this.f36261a.assertNotSuspendingTransaction();
        this.f36261a.beginTransaction();
        try {
            c10 = a3.b.c(this.f36261a, d10, false, (CancellationSignal) null);
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    str = null;
                } else {
                    str = c10.getString(0);
                }
                arrayList.add(str);
            }
            this.f36261a.setTransactionSuccessful();
            c10.close();
            d10.release();
            this.f36261a.endTransaction();
            return arrayList;
        } catch (Throwable th2) {
            this.f36261a.endTransaction();
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.urbanairship.PreferenceData} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.urbanairship.PreferenceData queryValue(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "SELECT * FROM preferences WHERE (`_id` == ?)"
            r1 = 1
            androidx.room.p0 r0 = androidx.room.p0.d(r0, r1)
            if (r6 != 0) goto L_0x000d
            r0.H0(r1)
            goto L_0x0010
        L_0x000d:
            r0.o0(r1, r6)
        L_0x0010:
            androidx.room.m0 r6 = r5.f36261a
            r6.assertNotSuspendingTransaction()
            androidx.room.m0 r6 = r5.f36261a
            r6.beginTransaction()
            androidx.room.m0 r6 = r5.f36261a     // Catch:{ all -> 0x006a }
            r1 = 0
            r2 = 0
            android.database.Cursor r6 = a3.b.c(r6, r0, r1, r2)     // Catch:{ all -> 0x006a }
            java.lang.String r1 = "_id"
            int r1 = a3.a.e(r6, r1)     // Catch:{ all -> 0x0062 }
            java.lang.String r3 = "value"
            int r3 = a3.a.e(r6, r3)     // Catch:{ all -> 0x0062 }
            boolean r4 = r6.moveToFirst()     // Catch:{ all -> 0x0062 }
            if (r4 == 0) goto L_0x0051
            boolean r4 = r6.isNull(r1)     // Catch:{ all -> 0x0062 }
            if (r4 == 0) goto L_0x003c
            r1 = r2
            goto L_0x0040
        L_0x003c:
            java.lang.String r1 = r6.getString(r1)     // Catch:{ all -> 0x0062 }
        L_0x0040:
            boolean r4 = r6.isNull(r3)     // Catch:{ all -> 0x0062 }
            if (r4 == 0) goto L_0x0047
            goto L_0x004b
        L_0x0047:
            java.lang.String r2 = r6.getString(r3)     // Catch:{ all -> 0x0062 }
        L_0x004b:
            com.urbanairship.PreferenceData r3 = new com.urbanairship.PreferenceData     // Catch:{ all -> 0x0062 }
            r3.<init>(r1, r2)     // Catch:{ all -> 0x0062 }
            r2 = r3
        L_0x0051:
            androidx.room.m0 r1 = r5.f36261a     // Catch:{ all -> 0x0062 }
            r1.setTransactionSuccessful()     // Catch:{ all -> 0x0062 }
            r6.close()     // Catch:{ all -> 0x006a }
            r0.release()     // Catch:{ all -> 0x006a }
            androidx.room.m0 r6 = r5.f36261a
            r6.endTransaction()
            return r2
        L_0x0062:
            r1 = move-exception
            r6.close()     // Catch:{ all -> 0x006a }
            r0.release()     // Catch:{ all -> 0x006a }
            throw r1     // Catch:{ all -> 0x006a }
        L_0x006a:
            r6 = move-exception
            androidx.room.m0 r0 = r5.f36261a
            r0.endTransaction()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.PreferenceDataDao_Impl.queryValue(java.lang.String):com.urbanairship.PreferenceData");
    }

    public void upsert(PreferenceData preferenceData) {
        this.f36261a.assertNotSuspendingTransaction();
        this.f36261a.beginTransaction();
        try {
            this.f36262b.a(preferenceData);
            this.f36261a.setTransactionSuccessful();
        } finally {
            this.f36261a.endTransaction();
        }
    }
}
