package wm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;

public class e implements g, i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final pl.e f46702a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f46703b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final pl.e f46704c;

    public e(@NotNull pl.e eVar, e eVar2) {
        this.f46702a = eVar;
        this.f46703b = eVar2 == null ? this : eVar2;
        this.f46704c = eVar;
    }

    @NotNull
    /* renamed from: c */
    public o0 getType() {
        return this.f46702a.n();
    }

    public boolean equals(Object obj) {
        pl.e eVar = this.f46702a;
        pl.e eVar2 = null;
        e eVar3 = obj instanceof e ? (e) obj : null;
        if (eVar3 != null) {
            eVar2 = eVar3.f46702a;
        }
        return Intrinsics.a(eVar, eVar2);
    }

    public int hashCode() {
        return this.f46702a.hashCode();
    }

    @NotNull
    public final pl.e r() {
        return this.f46702a;
    }

    @NotNull
    public String toString() {
        return "Class{" + getType() + '}';
    }
}
