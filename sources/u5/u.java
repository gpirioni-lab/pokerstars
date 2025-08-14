package u5;

import androidx.annotation.NonNull;
import androidx.core.util.f;
import n6.j;
import o6.a;
import o6.c;

final class u<Z> implements v<Z>, a.f {

    /* renamed from: e  reason: collision with root package name */
    private static final f<u<?>> f15575e = o6.a.d(20, new a());

    /* renamed from: a  reason: collision with root package name */
    private final c f15576a = c.a();

    /* renamed from: b  reason: collision with root package name */
    private v<Z> f15577b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f15578c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f15579d;

    class a implements a.d<u<?>> {
        a() {
        }

        /* renamed from: b */
        public u<?> a() {
            return new u<>();
        }
    }

    u() {
    }

    private void d(v<Z> vVar) {
        this.f15579d = false;
        this.f15578c = true;
        this.f15577b = vVar;
    }

    @NonNull
    static <Z> u<Z> e(v<Z> vVar) {
        u<Z> uVar = (u) j.d(f15575e.acquire());
        uVar.d(vVar);
        return uVar;
    }

    private void f() {
        this.f15577b = null;
        f15575e.a(this);
    }

    public synchronized void a() {
        this.f15576a.c();
        this.f15579d = true;
        if (!this.f15578c) {
            this.f15577b.a();
            f();
        }
    }

    @NonNull
    public Class<Z> b() {
        return this.f15577b.b();
    }

    @NonNull
    public c c() {
        return this.f15576a;
    }

    /* access modifiers changed from: package-private */
    public synchronized void g() {
        this.f15576a.c();
        if (this.f15578c) {
            this.f15578c = false;
            if (this.f15579d) {
                a();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @NonNull
    public Z get() {
        return this.f15577b.get();
    }

    public int getSize() {
        return this.f15577b.getSize();
    }
}
