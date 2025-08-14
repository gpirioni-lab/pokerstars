package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import org.jetbrains.annotations.NotNull;
import pl.h;
import pl.h0;
import pl.l0;
import pm.e;

public abstract class m implements f1 {

    /* renamed from: a  reason: collision with root package name */
    private int f43105a;

    private final boolean c(h hVar) {
        return !k.m(hVar) && !e.E(hVar);
    }

    /* access modifiers changed from: protected */
    public final boolean b(@NotNull h hVar, @NotNull h hVar2) {
        if (!Intrinsics.a(hVar.getName(), hVar2.getName())) {
            return false;
        }
        pl.m b10 = hVar.b();
        pl.m b11 = hVar2.b();
        while (b10 != null && b11 != null) {
            if (b10 instanceof h0) {
                return b11 instanceof h0;
            }
            if (b11 instanceof h0) {
                return false;
            }
            if (b10 instanceof l0) {
                if (!(b11 instanceof l0) || !Intrinsics.a(((l0) b10).f(), ((l0) b11).f())) {
                    return false;
                }
                return true;
            } else if ((b11 instanceof l0) || !Intrinsics.a(b10.getName(), b11.getName())) {
                return false;
            } else {
                b10 = b10.b();
                b11 = b11.b();
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public abstract boolean d(@NotNull h hVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1) || obj.hashCode() != hashCode()) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (f1Var.getParameters().size() != getParameters().size()) {
            return false;
        }
        h n10 = n();
        h n11 = f1Var.n();
        if (n11 != null && c(n10) && c(n11)) {
            return d(n11);
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11 = this.f43105a;
        if (i11 != 0) {
            return i11;
        }
        h n10 = n();
        if (c(n10)) {
            i10 = e.m(n10).hashCode();
        } else {
            i10 = System.identityHashCode(this);
        }
        this.f43105a = i10;
        return i10;
    }

    @NotNull
    public abstract h n();
}
