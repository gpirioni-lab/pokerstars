package o7;

import s9.k;
import u7.c;
import x8.f;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static k f17145a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f17146b;

    /* renamed from: c  reason: collision with root package name */
    private static com.liveperson.infra.g<Void, Exception> f17147c;

    public static void b(Runnable runnable) {
        c();
        f17146b = false;
        if (f17145a.g()) {
            runnable.run();
        } else {
            f17145a.j(runnable);
        }
    }

    private static void c() {
        if (f17145a == null) {
            f17147c = null;
            f17145a = new k("DataBase", (f) new f());
        }
    }

    public static void d(com.liveperson.infra.g<Void, Exception> gVar) {
        k kVar = f17145a;
        if (kVar != null && kVar.h()) {
            c.f17176a.a("DataBaseExecutor", "killing all...");
            f17145a.e();
            if (f17146b) {
                f(gVar);
            } else {
                f17147c = gVar;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e() {
        f17146b = true;
        com.liveperson.infra.g<Void, Exception> gVar = f17147c;
        if (gVar != null) {
            f(gVar);
            f17147c = null;
        }
    }

    private static void f(com.liveperson.infra.g<Void, Exception> gVar) {
        f17145a.f();
        f17145a = null;
        c.f17176a.a("DataBaseExecutor", "kill all finished");
        gVar.onSuccess(null);
    }
}
