package o2;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f<?>[] f13161a;

    public b(@NotNull f<?>... fVarArr) {
        this.f13161a = fVarArr;
    }

    public /* synthetic */ u0 create(Class cls) {
        return y0.a(this, cls);
    }

    @NotNull
    public <T extends u0> T create(@NotNull Class<T> cls, @NotNull a aVar) {
        T t10 = null;
        for (f<?> fVar : this.f13161a) {
            if (Intrinsics.a(fVar.a(), cls)) {
                T invoke = fVar.b().invoke(aVar);
                t10 = invoke instanceof u0 ? (u0) invoke : null;
            }
        }
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
