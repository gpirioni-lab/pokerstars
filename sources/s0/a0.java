package s0;

import a1.l;
import a1.n;
import a1.o;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.n1;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import com.google.auto.value.AutoValue;
import java.util.Objects;
import java.util.concurrent.Executor;
import s0.i;
import s0.n;
import s0.r;

@RequiresApi
public class a0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Executor f14588a;

    /* renamed from: b  reason: collision with root package name */
    private n<b, o<v1>> f14589b;

    /* renamed from: c  reason: collision with root package name */
    private n<n.a, o<byte[]>> f14590c;

    /* renamed from: d  reason: collision with root package name */
    private a1.n<i.a, o<byte[]>> f14591d;

    /* renamed from: e  reason: collision with root package name */
    private a1.n<r.a, n1.p> f14592e;

    /* renamed from: f  reason: collision with root package name */
    private a1.n<o<byte[]>, o<Bitmap>> f14593f;

    /* renamed from: g  reason: collision with root package name */
    private a1.n<o<v1>, v1> f14594g;

    /* renamed from: h  reason: collision with root package name */
    private a1.n<o<byte[]>, o<v1>> f14595h;

    @AutoValue
    static abstract class a {
        a() {
        }

        static a c(int i10) {
            return new f(new l(), i10);
        }

        /* access modifiers changed from: package-private */
        public abstract l<b> a();

        /* access modifiers changed from: package-private */
        public abstract int b();
    }

    @AutoValue
    static abstract class b {
        b() {
        }

        static b c(@NonNull b0 b0Var, @NonNull v1 v1Var) {
            return new g(b0Var, v1Var);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract v1 a();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract b0 b();
    }

    a0(@NonNull Executor executor) {
        this.f14588a = executor;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(b bVar) {
        if (!bVar.b().h()) {
            this.f14588a.execute(new w(this, bVar));
        }
    }

    private static void o(@NonNull b0 b0Var, @NonNull r1 r1Var) {
        t0.a.d().execute(new z(b0Var, r1Var));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public v1 k(@NonNull b bVar) throws r1 {
        b0 b10 = bVar.b();
        o apply = this.f14589b.apply(bVar);
        if (apply.e() == 35) {
            apply = this.f14595h.apply(this.f14590c.apply(n.a.c(apply, b10.b())));
        }
        return this.f14594g.apply(apply);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: l */
    public void i(@NonNull b bVar) {
        b0 b10 = bVar.b();
        try {
            if (bVar.b().i()) {
                t0.a.d().execute(new x(b10, k(bVar)));
                return;
            }
            t0.a.d().execute(new y(b10, m(bVar)));
        } catch (r1 e10) {
            o(b10, e10);
        } catch (RuntimeException e11) {
            o(b10, new r1(0, "Processing failed.", e11));
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public n1.p m(@NonNull b bVar) throws r1 {
        b0 b10 = bVar.b();
        o apply = this.f14590c.apply(n.a.c(this.f14589b.apply(bVar), b10.b()));
        if (apply.i()) {
            apply = this.f14591d.apply(i.a.c(this.f14593f.apply(apply), b10.b()));
        }
        a1.n<r.a, n1.p> nVar = this.f14592e;
        n1.o c10 = b10.c();
        Objects.requireNonNull(c10);
        return nVar.apply(r.a.c(apply, c10));
    }

    public void n() {
    }

    @NonNull
    public Void p(@NonNull a aVar) {
        aVar.a().a(new v(this));
        this.f14589b = new u();
        this.f14590c = new n();
        this.f14593f = new q();
        this.f14591d = new i();
        this.f14592e = new r();
        this.f14594g = new t();
        if (aVar.b() != 35) {
            return null;
        }
        this.f14595h = new s();
        return null;
    }
}
