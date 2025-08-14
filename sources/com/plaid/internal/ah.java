package com.plaid.internal;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.j;
import androidx.room.m0;
import androidx.room.p0;
import androidx.room.s0;
import c3.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

public final class ah implements zg {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f21505a;

    /* renamed from: b  reason: collision with root package name */
    public final j<bh> f21506b;

    /* renamed from: c  reason: collision with root package name */
    public final s0 f21507c;

    public class a implements Callable<List<bh>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p0 f21508a;

        public a(p0 p0Var) {
            this.f21508a = p0Var;
        }

        public Object call() {
            String str;
            String str2;
            byte[] bArr;
            Cursor c10 = a3.b.c(ah.this.f21505a, this.f21508a, false, (CancellationSignal) null);
            try {
                int e10 = a3.a.e(c10, "workflow_id");
                int e11 = a3.a.e(c10, TtmlNode.ATTR_ID);
                int e12 = a3.a.e(c10, "analytics_model");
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
                    if (c10.isNull(e12)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e12);
                    }
                    arrayList.add(new bh(str, str2, bArr));
                }
                return arrayList;
            } finally {
                c10.close();
                this.f21508a.release();
            }
        }
    }

    public class b extends j<bh> {
        public b(ah ahVar, m0 m0Var) {
            super(m0Var);
        }

        public void bind(n nVar, Object obj) {
            bh bhVar = (bh) obj;
            String str = bhVar.f21559a;
            if (str == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, str);
            }
            String str2 = bhVar.f21560b;
            if (str2 == null) {
                nVar.H0(2);
            } else {
                nVar.o0(2, str2);
            }
        }

        public String createQuery() {
            return "DELETE FROM `workflow_analytics` WHERE `workflow_id` = ? AND `id` = ?";
        }
    }

    public class c extends s0 {
        public c(ah ahVar, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "REPLACE INTO workflow_analytics (workflow_id, id, analytics_model) VALUES (?, ?, ?)";
        }
    }

    public class d extends s0 {
        public d(ah ahVar, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM workflow_analytics WHERE workflow_id=?";
        }
    }

    public class e extends s0 {
        public e(ah ahVar, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM workflow_analytics";
        }
    }

    public class f implements Callable<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Collection f21510a;

        public f(Collection collection) {
            this.f21510a = collection;
        }

        public Object call() {
            ah.this.f21505a.beginTransaction();
            try {
                ah.this.f21506b.handleMultiple(this.f21510a);
                ah.this.f21505a.setTransactionSuccessful();
                return Unit.f39065a;
            } finally {
                ah.this.f21505a.endTransaction();
            }
        }
    }

    public class g implements Callable<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f21512a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f21513b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ byte[] f21514c;

        public g(String str, String str2, byte[] bArr) {
            this.f21512a = str;
            this.f21513b = str2;
            this.f21514c = bArr;
        }

        public Object call() {
            n acquire = ah.this.f21507c.acquire();
            String str = this.f21512a;
            if (str == null) {
                acquire.H0(1);
            } else {
                acquire.o0(1, str);
            }
            String str2 = this.f21513b;
            if (str2 == null) {
                acquire.H0(2);
            } else {
                acquire.o0(2, str2);
            }
            byte[] bArr = this.f21514c;
            if (bArr == null) {
                acquire.H0(3);
            } else {
                acquire.y0(3, bArr);
            }
            ah.this.f21505a.beginTransaction();
            try {
                acquire.l0();
                ah.this.f21505a.setTransactionSuccessful();
                return Unit.f39065a;
            } finally {
                ah.this.f21505a.endTransaction();
                ah.this.f21507c.release(acquire);
            }
        }
    }

    public ah(m0 m0Var) {
        this.f21505a = m0Var;
        this.f21506b = new b(this, m0Var);
        this.f21507c = new c(this, m0Var);
        new d(this, m0Var);
        new e(this, m0Var);
    }

    public Object a(Collection<bh> collection, kotlin.coroutines.d<? super Unit> dVar) {
        return androidx.room.f.b(this.f21505a, true, new f(collection), dVar);
    }

    public Object a(String str, String str2, byte[] bArr, kotlin.coroutines.d<? super Unit> dVar) {
        return androidx.room.f.b(this.f21505a, true, new g(str, str2, bArr), dVar);
    }

    public Object a(kotlin.coroutines.d<? super List<bh>> dVar) {
        p0 d10 = p0.d("SELECT * FROM workflow_analytics", 0);
        return androidx.room.f.a(this.f21505a, false, a3.b.a(), new a(d10), dVar);
    }
}
