package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h;
import pl.m;
import pl.u0;
import pl.z0;
import wl.b;

public final class l extends f {
    public l(@NotNull g gVar, @NotNull String... strArr) {
        super(gVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public Set<f> a() {
        throw new IllegalStateException();
    }

    @NotNull
    public Set<f> d() {
        throw new IllegalStateException();
    }

    @NotNull
    public h e(@NotNull f fVar, @NotNull b bVar) {
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @NotNull
    public Set<f> f() {
        throw new IllegalStateException();
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        throw new IllegalStateException(j());
    }

    @NotNull
    /* renamed from: h */
    public Set<z0> b(@NotNull f fVar, @NotNull b bVar) {
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @NotNull
    /* renamed from: i */
    public Set<u0> c(@NotNull f fVar, @NotNull b bVar) {
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @NotNull
    public String toString() {
        return "ThrowingScope{" + j() + '}';
    }
}
