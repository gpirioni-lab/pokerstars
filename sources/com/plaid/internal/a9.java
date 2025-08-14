package com.plaid.internal;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.m0;
import androidx.room.p0;
import androidx.room.s0;
import c3.n;
import java.util.concurrent.Callable;
import kotlin.Unit;

public final class a9 implements z8 {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f21478a;

    /* renamed from: b  reason: collision with root package name */
    public final s0 f21479b;

    /* renamed from: c  reason: collision with root package name */
    public final s0 f21480c;

    public class a extends s0 {
        public a(a9 a9Var, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "REPLACE INTO workflow_local_key_values (pane_id, `key`, string) VALUES (?, ?, ?)";
        }
    }

    public class b extends s0 {
        public b(a9 a9Var, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "REPLACE INTO workflow_local_key_values (pane_id, `key`, byte_array) VALUES (?, ?, ?)";
        }
    }

    public class c extends s0 {
        public c(a9 a9Var, m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM workflow_local_key_values WHERE pane_id=?";
        }
    }

    public class d implements Callable<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f21481a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f21482b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f21483c;

        public d(String str, String str2, String str3) {
            this.f21481a = str;
            this.f21482b = str2;
            this.f21483c = str3;
        }

        public Object call() {
            n acquire = a9.this.f21479b.acquire();
            String str = this.f21481a;
            if (str == null) {
                acquire.H0(1);
            } else {
                acquire.o0(1, str);
            }
            String str2 = this.f21482b;
            if (str2 == null) {
                acquire.H0(2);
            } else {
                acquire.o0(2, str2);
            }
            String str3 = this.f21483c;
            if (str3 == null) {
                acquire.H0(3);
            } else {
                acquire.o0(3, str3);
            }
            a9.this.f21478a.beginTransaction();
            try {
                acquire.l0();
                a9.this.f21478a.setTransactionSuccessful();
                return Unit.f39065a;
            } finally {
                a9.this.f21478a.endTransaction();
                a9.this.f21479b.release(acquire);
            }
        }
    }

    public class e implements Callable<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f21485a;

        public e(String str) {
            this.f21485a = str;
        }

        public Object call() {
            n acquire = a9.this.f21480c.acquire();
            String str = this.f21485a;
            if (str == null) {
                acquire.H0(1);
            } else {
                acquire.o0(1, str);
            }
            a9.this.f21478a.beginTransaction();
            try {
                acquire.v();
                a9.this.f21478a.setTransactionSuccessful();
                return Unit.f39065a;
            } finally {
                a9.this.f21478a.endTransaction();
                a9.this.f21480c.release(acquire);
            }
        }
    }

    public class f implements Callable<String> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p0 f21487a;

        public f(p0 p0Var) {
            this.f21487a = p0Var;
        }

        public Object call() {
            String str = null;
            Cursor c10 = a3.b.c(a9.this.f21478a, this.f21487a, false, (CancellationSignal) null);
            try {
                if (c10.moveToFirst()) {
                    if (!c10.isNull(0)) {
                        str = c10.getString(0);
                    }
                }
                return str;
            } finally {
                c10.close();
                this.f21487a.release();
            }
        }
    }

    public a9(m0 m0Var) {
        this.f21478a = m0Var;
        this.f21479b = new a(this, m0Var);
        new b(this, m0Var);
        this.f21480c = new c(this, m0Var);
    }

    public Object a(String str, String str2, String str3, kotlin.coroutines.d<? super Unit> dVar) {
        return androidx.room.f.b(this.f21478a, true, new d(str, str2, str3), dVar);
    }

    public Object a(String str, kotlin.coroutines.d<? super Unit> dVar) {
        return androidx.room.f.b(this.f21478a, true, new e(str), dVar);
    }

    public Object a(String str, String str2, kotlin.coroutines.d<? super String> dVar) {
        p0 d10 = p0.d("SELECT string FROM workflow_local_key_values WHERE pane_id=? AND `key`=?", 2);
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
        return androidx.room.f.a(this.f21478a, false, a3.b.a(), new f(d10), dVar);
    }
}
