package r3;

import a3.b;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.k;
import androidx.room.m0;
import androidx.room.p0;
import c3.n;
import java.util.Collections;
import java.util.List;

public final class f implements e {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f14211a;

    /* renamed from: b  reason: collision with root package name */
    private final k<d> f14212b;

    class a extends k<d> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, d dVar) {
            if (dVar.a() == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, dVar.a());
            }
            if (dVar.b() == null) {
                nVar.H0(2);
            } else {
                nVar.w0(2, dVar.b().longValue());
            }
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    public f(m0 m0Var) {
        this.f14211a = m0Var;
        this.f14212b = new a(m0Var);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    public void a(d dVar) {
        this.f14211a.assertNotSuspendingTransaction();
        this.f14211a.beginTransaction();
        try {
            this.f14212b.a(dVar);
            this.f14211a.setTransactionSuccessful();
        } finally {
            this.f14211a.endTransaction();
        }
    }

    public Long b(String str) {
        p0 d10 = p0.d("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f14211a.assertNotSuspendingTransaction();
        Long l10 = null;
        Cursor c10 = b.c(this.f14211a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                if (!c10.isNull(0)) {
                    l10 = Long.valueOf(c10.getLong(0));
                }
            }
            return l10;
        } finally {
            c10.close();
            d10.release();
        }
    }
}
