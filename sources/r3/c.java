package r3;

import a3.b;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.k;
import androidx.room.m0;
import androidx.room.p0;
import c3.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f14206a;

    /* renamed from: b  reason: collision with root package name */
    private final k<a> f14207b;

    class a extends k<a> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, a aVar) {
            if (aVar.b() == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, aVar.b());
            }
            if (aVar.a() == null) {
                nVar.H0(2);
            } else {
                nVar.o0(2, aVar.a());
            }
        }

        public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public c(m0 m0Var) {
        this.f14206a = m0Var;
        this.f14207b = new a(m0Var);
    }

    public static List<Class<?>> e() {
        return Collections.emptyList();
    }

    public List<String> a(String str) {
        String str2;
        p0 d10 = p0.d("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f14206a.assertNotSuspendingTransaction();
        Cursor c10 = b.c(this.f14206a, d10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(0);
                }
                arrayList.add(str2);
            }
            return arrayList;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public boolean b(String str) {
        boolean z10 = true;
        p0 d10 = p0.d("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f14206a.assertNotSuspendingTransaction();
        boolean z11 = false;
        Cursor c10 = b.c(this.f14206a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                if (c10.getInt(0) == 0) {
                    z10 = false;
                }
                z11 = z10;
            }
            return z11;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public boolean c(String str) {
        boolean z10 = true;
        p0 d10 = p0.d("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f14206a.assertNotSuspendingTransaction();
        boolean z11 = false;
        Cursor c10 = b.c(this.f14206a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                if (c10.getInt(0) == 0) {
                    z10 = false;
                }
                z11 = z10;
            }
            return z11;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public void d(a aVar) {
        this.f14206a.assertNotSuspendingTransaction();
        this.f14206a.beginTransaction();
        try {
            this.f14207b.a(aVar);
            this.f14206a.setTransactionSuccessful();
        } finally {
            this.f14206a.endTransaction();
        }
    }
}
