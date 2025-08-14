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

public final class o implements n {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f14228a;

    /* renamed from: b  reason: collision with root package name */
    private final k<m> f14229b;

    class a extends k<m> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, m mVar) {
            if (mVar.a() == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, mVar.a());
            }
            if (mVar.b() == null) {
                nVar.H0(2);
            } else {
                nVar.o0(2, mVar.b());
            }
        }

        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public o(m0 m0Var) {
        this.f14228a = m0Var;
        this.f14229b = new a(m0Var);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    public void a(m mVar) {
        this.f14228a.assertNotSuspendingTransaction();
        this.f14228a.beginTransaction();
        try {
            this.f14229b.a(mVar);
            this.f14228a.setTransactionSuccessful();
        } finally {
            this.f14228a.endTransaction();
        }
    }

    public List<String> b(String str) {
        String str2;
        p0 d10 = p0.d("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f14228a.assertNotSuspendingTransaction();
        Cursor c10 = b.c(this.f14228a, d10, false, (CancellationSignal) null);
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
}
