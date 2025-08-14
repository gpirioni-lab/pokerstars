package com.plaid.internal;

import androidx.room.f;
import androidx.room.m0;
import androidx.room.p0;
import androidx.room.s0;
import c3.n;
import java.util.concurrent.Callable;
import kotlin.Unit;

public final class va implements ua {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f23453a;

    /* renamed from: b  reason: collision with root package name */
    public final s0 f23454b;

    public class a extends s0 {
        public a(va vaVar, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "REPLACE INTO workflow_pane (workflow_id, id, model) VALUES (?, ?, ?)";
        }
    }

    public class b extends s0 {
        public b(va vaVar, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM workflow_pane";
        }
    }

    public class c implements Callable<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f23455a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f23456b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ byte[] f23457c;

        public c(String str, String str2, byte[] bArr) {
            this.f23455a = str;
            this.f23456b = str2;
            this.f23457c = bArr;
        }

        public Object call() {
            n acquire = va.this.f23454b.acquire();
            String str = this.f23455a;
            if (str == null) {
                acquire.H0(1);
            } else {
                acquire.o0(1, str);
            }
            String str2 = this.f23456b;
            if (str2 == null) {
                acquire.H0(2);
            } else {
                acquire.o0(2, str2);
            }
            byte[] bArr = this.f23457c;
            if (bArr == null) {
                acquire.H0(3);
            } else {
                acquire.y0(3, bArr);
            }
            va.this.f23453a.beginTransaction();
            try {
                acquire.l0();
                va.this.f23453a.setTransactionSuccessful();
                return Unit.f39065a;
            } finally {
                va.this.f23453a.endTransaction();
                va.this.f23454b.release(acquire);
            }
        }
    }

    public class d implements Callable<wa> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p0 f23459a;

        public d(p0 p0Var) {
            this.f23459a = p0Var;
        }

        /* JADX WARNING: type inference failed for: r4v2, types: [com.plaid.internal.wa] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object call() {
            /*
                r6 = this;
                com.plaid.internal.va r0 = com.plaid.internal.va.this
                androidx.room.m0 r0 = r0.f23453a
                androidx.room.p0 r1 = r6.f23459a
                r2 = 0
                r3 = 0
                android.database.Cursor r0 = a3.b.c(r0, r1, r2, r3)
                java.lang.String r1 = "workflow_id"
                int r1 = a3.a.e(r0, r1)     // Catch:{ all -> 0x0056 }
                java.lang.String r2 = "id"
                int r2 = a3.a.e(r0, r2)     // Catch:{ all -> 0x0056 }
                java.lang.String r4 = "model"
                int r4 = a3.a.e(r0, r4)     // Catch:{ all -> 0x0056 }
                boolean r5 = r0.moveToFirst()     // Catch:{ all -> 0x0056 }
                if (r5 == 0) goto L_0x004d
                boolean r5 = r0.isNull(r1)     // Catch:{ all -> 0x0056 }
                if (r5 == 0) goto L_0x002c
                r1 = r3
                goto L_0x0030
            L_0x002c:
                java.lang.String r1 = r0.getString(r1)     // Catch:{ all -> 0x0056 }
            L_0x0030:
                boolean r5 = r0.isNull(r2)     // Catch:{ all -> 0x0056 }
                if (r5 == 0) goto L_0x0038
                r2 = r3
                goto L_0x003c
            L_0x0038:
                java.lang.String r2 = r0.getString(r2)     // Catch:{ all -> 0x0056 }
            L_0x003c:
                boolean r5 = r0.isNull(r4)     // Catch:{ all -> 0x0056 }
                if (r5 == 0) goto L_0x0043
                goto L_0x0047
            L_0x0043:
                byte[] r3 = r0.getBlob(r4)     // Catch:{ all -> 0x0056 }
            L_0x0047:
                com.plaid.internal.wa r4 = new com.plaid.internal.wa     // Catch:{ all -> 0x0056 }
                r4.<init>(r1, r2, r3)     // Catch:{ all -> 0x0056 }
                r3 = r4
            L_0x004d:
                r0.close()
                androidx.room.p0 r0 = r6.f23459a
                r0.release()
                return r3
            L_0x0056:
                r1 = move-exception
                r0.close()
                androidx.room.p0 r0 = r6.f23459a
                r0.release()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.va.d.call():java.lang.Object");
        }
    }

    public va(m0 m0Var) {
        this.f23453a = m0Var;
        this.f23454b = new a(this, m0Var);
        new b(this, m0Var);
    }

    public Object a(String str, String str2, byte[] bArr, kotlin.coroutines.d<? super Unit> dVar) {
        return f.b(this.f23453a, true, new c(str, str2, bArr), dVar);
    }

    public Object a(String str, String str2, kotlin.coroutines.d<? super wa> dVar) {
        p0 d10 = p0.d("SELECT * FROM workflow_pane WHERE workflow_id=? AND id=?", 2);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        if (str2 == null) {
            d10.H0(2);
        } else {
            d10.o0(2, str2);
        }
        return f.a(this.f23453a, false, a3.b.a(), new d(d10), dVar);
    }
}
