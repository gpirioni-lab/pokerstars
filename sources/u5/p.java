package u5;

import androidx.annotation.NonNull;
import n6.j;
import r5.f;

class p<Z> implements v<Z> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15553a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f15554b;

    /* renamed from: c  reason: collision with root package name */
    private final v<Z> f15555c;

    /* renamed from: d  reason: collision with root package name */
    private final a f15556d;

    /* renamed from: e  reason: collision with root package name */
    private final f f15557e;

    /* renamed from: f  reason: collision with root package name */
    private int f15558f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f15559g;

    interface a {
        void b(f fVar, p<?> pVar);
    }

    p(v<Z> vVar, boolean z10, boolean z11, f fVar, a aVar) {
        this.f15555c = (v) j.d(vVar);
        this.f15553a = z10;
        this.f15554b = z11;
        this.f15557e = fVar;
        this.f15556d = (a) j.d(aVar);
    }

    public synchronized void a() {
        if (this.f15558f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f15559g) {
            this.f15559g = true;
            if (this.f15554b) {
                this.f15555c.a();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    @NonNull
    public Class<Z> b() {
        return this.f15555c.b();
    }

    /* access modifiers changed from: package-private */
    public synchronized void c() {
        if (!this.f15559g) {
            this.f15558f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* access modifiers changed from: package-private */
    public v<Z> d() {
        return this.f15555c;
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f15553a;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f15558f;
            if (i10 > 0) {
                z10 = true;
                int i11 = i10 - 1;
                this.f15558f = i11;
                if (i11 != 0) {
                    z10 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z10) {
            this.f15556d.b(this.f15557e, this);
        }
    }

    @NonNull
    public Z get() {
        return this.f15555c.get();
    }

    public int getSize() {
        return this.f15555c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f15553a + ", listener=" + this.f15556d + ", key=" + this.f15557e + ", acquired=" + this.f15558f + ", isRecycled=" + this.f15559g + ", resource=" + this.f15555c + '}';
    }
}
