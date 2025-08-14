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
import java.util.Set;
import r3.w;

public final class x implements w {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f14242a;

    /* renamed from: b  reason: collision with root package name */
    private final k<v> f14243b;

    /* renamed from: c  reason: collision with root package name */
    private final s0 f14244c;

    class a extends k<v> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, v vVar) {
            if (vVar.a() == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, vVar.a());
            }
            if (vVar.b() == null) {
                nVar.H0(2);
            } else {
                nVar.o0(2, vVar.b());
            }
        }

        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    class b extends s0 {
        b(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public x(m0 m0Var) {
        this.f14242a = m0Var;
        this.f14243b = new a(m0Var);
        this.f14244c = new b(m0Var);
    }

    public static List<Class<?>> d() {
        return Collections.emptyList();
    }

    public List<String> a(String str) {
        String str2;
        p0 d10 = p0.d("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f14242a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f14242a, d10, false, (CancellationSignal) null);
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

    public void b(v vVar) {
        this.f14242a.assertNotSuspendingTransaction();
        this.f14242a.beginTransaction();
        try {
            this.f14243b.a(vVar);
            this.f14242a.setTransactionSuccessful();
        } finally {
            this.f14242a.endTransaction();
        }
    }

    public void c(String str, Set<String> set) {
        w.a.a(this, str, set);
    }
}
