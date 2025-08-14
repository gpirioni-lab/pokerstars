package r3;

import androidx.room.k;
import androidx.room.m0;
import androidx.room.s0;
import androidx.work.e;
import c3.n;
import java.util.Collections;
import java.util.List;

public final class r implements q {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f14233a;

    /* renamed from: b  reason: collision with root package name */
    private final k<p> f14234b;

    /* renamed from: c  reason: collision with root package name */
    private final s0 f14235c;

    /* renamed from: d  reason: collision with root package name */
    private final s0 f14236d;

    class a extends k<p> {
        a(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, p pVar) {
            if (pVar.b() == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, pVar.b());
            }
            byte[] n10 = e.n(pVar.a());
            if (n10 == null) {
                nVar.H0(2);
            } else {
                nVar.y0(2, n10);
            }
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    class b extends s0 {
        b(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    class c extends s0 {
        c(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public r(m0 m0Var) {
        this.f14233a = m0Var;
        this.f14234b = new a(m0Var);
        this.f14235c = new b(m0Var);
        this.f14236d = new c(m0Var);
    }

    public static List<Class<?>> a() {
        return Collections.emptyList();
    }

    public void b(String str) {
        this.f14233a.assertNotSuspendingTransaction();
        n acquire = this.f14235c.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f14233a.beginTransaction();
        try {
            acquire.v();
            this.f14233a.setTransactionSuccessful();
        } finally {
            this.f14233a.endTransaction();
            this.f14235c.release(acquire);
        }
    }

    public void c(p pVar) {
        this.f14233a.assertNotSuspendingTransaction();
        this.f14233a.beginTransaction();
        try {
            this.f14234b.a(pVar);
            this.f14233a.setTransactionSuccessful();
        } finally {
            this.f14233a.endTransaction();
        }
    }

    public void d() {
        this.f14233a.assertNotSuspendingTransaction();
        n acquire = this.f14236d.acquire();
        this.f14233a.beginTransaction();
        try {
            acquire.v();
            this.f14233a.setTransactionSuccessful();
        } finally {
            this.f14233a.endTransaction();
            this.f14236d.release(acquire);
        }
    }
}
