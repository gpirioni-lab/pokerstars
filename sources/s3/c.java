package s3;

import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e0;
import androidx.work.impl.o;
import androidx.work.impl.u;
import androidx.work.s;
import androidx.work.y;
import java.util.LinkedList;
import java.util.UUID;
import r3.t;

public abstract class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final o f14735a = new o();

    class a extends c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e0 f14736b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ UUID f14737c;

        a(e0 e0Var, UUID uuid) {
            this.f14736b = e0Var;
            this.f14737c = uuid;
        }

        /* JADX INFO: finally extract failed */
        /* access modifiers changed from: package-private */
        public void h() {
            WorkDatabase r10 = this.f14736b.r();
            r10.beginTransaction();
            try {
                a(this.f14736b, this.f14737c.toString());
                r10.setTransactionSuccessful();
                r10.endTransaction();
                g(this.f14736b);
            } catch (Throwable th2) {
                r10.endTransaction();
                throw th2;
            }
        }
    }

    class b extends c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e0 f14738b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f14739c;

        b(e0 e0Var, String str) {
            this.f14738b = e0Var;
            this.f14739c = str;
        }

        /* JADX INFO: finally extract failed */
        /* access modifiers changed from: package-private */
        public void h() {
            WorkDatabase r10 = this.f14738b.r();
            r10.beginTransaction();
            try {
                for (String a10 : r10.i().j(this.f14739c)) {
                    a(this.f14738b, a10);
                }
                r10.setTransactionSuccessful();
                r10.endTransaction();
                g(this.f14738b);
            } catch (Throwable th2) {
                r10.endTransaction();
                throw th2;
            }
        }
    }

    /* renamed from: s3.c$c  reason: collision with other inner class name */
    class C0199c extends c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e0 f14740b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f14741c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f14742d;

        C0199c(e0 e0Var, String str, boolean z10) {
            this.f14740b = e0Var;
            this.f14741c = str;
            this.f14742d = z10;
        }

        /* JADX INFO: finally extract failed */
        /* access modifiers changed from: package-private */
        public void h() {
            WorkDatabase r10 = this.f14740b.r();
            r10.beginTransaction();
            try {
                for (String a10 : r10.i().g(this.f14741c)) {
                    a(this.f14740b, a10);
                }
                r10.setTransactionSuccessful();
                r10.endTransaction();
                if (this.f14742d) {
                    g(this.f14740b);
                }
            } catch (Throwable th2) {
                r10.endTransaction();
                throw th2;
            }
        }
    }

    @NonNull
    public static c b(@NonNull UUID uuid, @NonNull e0 e0Var) {
        return new a(e0Var, uuid);
    }

    @NonNull
    public static c c(@NonNull String str, @NonNull e0 e0Var, boolean z10) {
        return new C0199c(e0Var, str, z10);
    }

    @NonNull
    public static c d(@NonNull String str, @NonNull e0 e0Var) {
        return new b(e0Var, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        t i10 = workDatabase.i();
        r3.b d10 = workDatabase.d();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            y.a a10 = i10.a(str2);
            if (!(a10 == y.a.SUCCEEDED || a10 == y.a.FAILED)) {
                i10.q(y.a.CANCELLED, str2);
            }
            linkedList.addAll(d10.a(str2));
        }
    }

    /* access modifiers changed from: package-private */
    public void a(e0 e0Var, String str) {
        f(e0Var.r(), str);
        e0Var.o().r(str);
        for (androidx.work.impl.t a10 : e0Var.p()) {
            a10.a(str);
        }
    }

    @NonNull
    public s e() {
        return this.f14735a;
    }

    /* access modifiers changed from: package-private */
    public void g(e0 e0Var) {
        u.b(e0Var.k(), e0Var.r(), e0Var.p());
    }

    /* access modifiers changed from: package-private */
    public abstract void h();

    public void run() {
        try {
            h();
            this.f14735a.a(s.f7733a);
        } catch (Throwable th2) {
            this.f14735a.a(new s.b.a(th2));
        }
    }
}
