package kotlin.reflect.jvm.internal.impl.types;

import dn.k;
import dn.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.e;
import org.jetbrains.annotations.NotNull;

public abstract class o0 extends u1 implements k, l {
    public o0() {
        super((DefaultConstructorMarker) null);
    }

    @NotNull
    public abstract o0 R0(boolean z10);

    @NotNull
    public abstract o0 S0(@NotNull b1 b1Var);

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (c s10 : getAnnotations()) {
            StringBuilder unused = o.j(sb2, "[", kotlin.reflect.jvm.internal.impl.renderer.c.s(kotlin.reflect.jvm.internal.impl.renderer.c.f42802j, s10, (e) null, 2, (Object) null), "] ");
        }
        sb2.append(K0());
        if (!I0().isEmpty()) {
            Appendable unused2 = z.p0(I0(), sb2, ", ", "<", ">", 0, (CharSequence) null, (Function1) null, 112, (Object) null);
        }
        if (L0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
