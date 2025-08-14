package r3;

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
import r3.i;

public final class j implements i {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f14217a;

    /* renamed from: b  reason: collision with root package name */
    private final k<h> f14218b;

    /* renamed from: c  reason: collision with root package name */
    private final s0 f14219c;

    /* renamed from: d  reason: collision with root package name */
    private final s0 f14220d;

    class a extends k<h> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, h hVar) {
            String str = hVar.f14214a;
            if (str == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, str);
            }
            nVar.w0(2, (long) hVar.a());
            nVar.w0(3, (long) hVar.f14216c);
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }
    }

    class b extends s0 {
        b(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    class c extends s0 {
        c(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public j(m0 m0Var) {
        this.f14217a = m0Var;
        this.f14218b = new a(m0Var);
        this.f14219c = new b(m0Var);
        this.f14220d = new c(m0Var);
    }

    public static List<Class<?>> h() {
        return Collections.emptyList();
    }

    public h a(l lVar) {
        return i.a.a(this, lVar);
    }

    public void b(h hVar) {
        this.f14217a.assertNotSuspendingTransaction();
        this.f14217a.beginTransaction();
        try {
            this.f14218b.a(hVar);
            this.f14217a.setTransactionSuccessful();
        } finally {
            this.f14217a.endTransaction();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: r3.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r1v1 */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r3.h c(java.lang.String r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?"
            r1 = 2
            androidx.room.p0 r0 = androidx.room.p0.d(r0, r1)
            r2 = 1
            if (r6 != 0) goto L_0x000e
            r0.H0(r2)
            goto L_0x0011
        L_0x000e:
            r0.o0(r2, r6)
        L_0x0011:
            long r6 = (long) r7
            r0.w0(r1, r6)
            androidx.room.m0 r6 = r5.f14217a
            r6.assertNotSuspendingTransaction()
            androidx.room.m0 r6 = r5.f14217a
            r7 = 0
            r1 = 0
            android.database.Cursor r6 = a3.b.c(r6, r0, r7, r1)
            java.lang.String r7 = "work_spec_id"
            int r7 = a3.a.e(r6, r7)     // Catch:{ all -> 0x005a }
            java.lang.String r2 = "generation"
            int r2 = a3.a.e(r6, r2)     // Catch:{ all -> 0x005a }
            java.lang.String r3 = "system_id"
            int r3 = a3.a.e(r6, r3)     // Catch:{ all -> 0x005a }
            boolean r4 = r6.moveToFirst()     // Catch:{ all -> 0x005a }
            if (r4 == 0) goto L_0x0053
            boolean r4 = r6.isNull(r7)     // Catch:{ all -> 0x005a }
            if (r4 == 0) goto L_0x0041
            goto L_0x0045
        L_0x0041:
            java.lang.String r1 = r6.getString(r7)     // Catch:{ all -> 0x005a }
        L_0x0045:
            int r7 = r6.getInt(r2)     // Catch:{ all -> 0x005a }
            int r2 = r6.getInt(r3)     // Catch:{ all -> 0x005a }
            r3.h r3 = new r3.h     // Catch:{ all -> 0x005a }
            r3.<init>(r1, r7, r2)     // Catch:{ all -> 0x005a }
            r1 = r3
        L_0x0053:
            r6.close()
            r0.release()
            return r1
        L_0x005a:
            r7 = move-exception
            r6.close()
            r0.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.j.c(java.lang.String, int):r3.h");
    }

    public List<String> d() {
        String str;
        p0 d10 = p0.d("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f14217a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f14217a, d10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    str = null;
                } else {
                    str = c10.getString(0);
                }
                arrayList.add(str);
            }
            return arrayList;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public void e(String str, int i10) {
        this.f14217a.assertNotSuspendingTransaction();
        n acquire = this.f14219c.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        acquire.w0(2, (long) i10);
        this.f14217a.beginTransaction();
        try {
            acquire.v();
            this.f14217a.setTransactionSuccessful();
        } finally {
            this.f14217a.endTransaction();
            this.f14219c.release(acquire);
        }
    }

    public void f(String str) {
        this.f14217a.assertNotSuspendingTransaction();
        n acquire = this.f14220d.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f14217a.beginTransaction();
        try {
            acquire.v();
            this.f14217a.setTransactionSuccessful();
        } finally {
            this.f14217a.endTransaction();
            this.f14220d.release(acquire);
        }
    }

    public void g(l lVar) {
        i.a.b(this, lVar);
    }
}
