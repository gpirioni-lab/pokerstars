package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import org.jetbrains.annotations.NotNull;
import pl.m;
import pl.u0;
import pl.z0;
import wl.b;

public class f implements h {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g f43008b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f43009c;

    public f(@NotNull g gVar, @NotNull String... strArr) {
        this.f43008b = gVar;
        String debugMessage = gVar.getDebugMessage();
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.f43009c = String.format(debugMessage, Arrays.copyOf(copyOf, copyOf.length));
    }

    @NotNull
    public Set<nm.f> a() {
        return t0.e();
    }

    @NotNull
    public Set<nm.f> d() {
        return t0.e();
    }

    @NotNull
    public pl.h e(@NotNull nm.f fVar, @NotNull b bVar) {
        return new a(nm.f.p(String.format(b.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{fVar}, 1))));
    }

    @NotNull
    public Set<nm.f> f() {
        return t0.e();
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        return r.j();
    }

    @NotNull
    /* renamed from: h */
    public Set<z0> b(@NotNull nm.f fVar, @NotNull b bVar) {
        return s0.d(new c(k.f43020a.h()));
    }

    @NotNull
    /* renamed from: i */
    public Set<u0> c(@NotNull nm.f fVar, @NotNull b bVar) {
        return k.f43020a.j();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String j() {
        return this.f43009c;
    }

    @NotNull
    public String toString() {
        return "ErrorScope{" + this.f43009c + '}';
    }
}
