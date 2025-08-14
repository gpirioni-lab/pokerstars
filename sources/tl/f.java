package tl;

import gm.s;
import hm.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ul.d;

public final class f implements s {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f46517c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f46518a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final hm.a f46519b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(@NotNull Class<?> cls) {
            b bVar = new b();
            c.f46515a.b(cls, bVar);
            hm.a n10 = bVar.n();
            if (n10 == null) {
                return null;
            }
            return new f(cls, n10, (DefaultConstructorMarker) null);
        }
    }

    private f(Class<?> cls, hm.a aVar) {
        this.f46518a = cls;
        this.f46519b = aVar;
    }

    public /* synthetic */ f(Class cls, hm.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, aVar);
    }

    public void a(@NotNull s.d dVar, byte[] bArr) {
        c.f46515a.i(this.f46518a, dVar);
    }

    public void b(@NotNull s.c cVar, byte[] bArr) {
        c.f46515a.b(this.f46518a, cVar);
    }

    @NotNull
    public hm.a c() {
        return this.f46519b;
    }

    @NotNull
    public final Class<?> d() {
        return this.f46518a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && Intrinsics.a(this.f46518a, ((f) obj).f46518a);
    }

    @NotNull
    public nm.b g() {
        return d.a(this.f46518a);
    }

    @NotNull
    public String getLocation() {
        return r.K(this.f46518a.getName(), '.', '/', false, 4, (Object) null) + ".class";
    }

    public int hashCode() {
        return this.f46518a.hashCode();
    }

    @NotNull
    public String toString() {
        return f.class.getName() + ": " + this.f46518a;
    }
}
