package sa;

import android.content.Context;
import com.liveperson.infra.r;
import i9.c;
import i9.d;

public class n0 {

    /* renamed from: b  reason: collision with root package name */
    protected static n0 f28079b;

    /* renamed from: a  reason: collision with root package name */
    protected j0 f28080a;

    protected n0() {
    }

    public static n0 b() {
        if (f28079b == null) {
            synchronized (n0.class) {
                if (f28079b == null) {
                    f28079b = new n0();
                }
            }
        }
        return f28079b;
    }

    private void e() {
        if (this.f28080a == null) {
            this.f28080a = new j0();
        }
    }

    public j0 a() {
        return this.f28080a;
    }

    public synchronized void c(Context context, o0 o0Var, c cVar) {
        e();
        this.f28080a.T(context, o0Var, cVar);
    }

    public void d(Context context, String str, String str2) {
        e();
        this.f28080a.U(context, str, str2);
    }

    public boolean f() {
        return this.f28080a.c0();
    }

    public void g(Context context, o0 o0Var, boolean z10, r rVar, d dVar) {
        e();
        this.f28080a.o0(context, o0Var, z10, rVar, dVar);
    }
}
