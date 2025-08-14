package rm;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.i;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h f46357a = new h();

    static final class a extends t implements Function1<h0, g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f46358l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i iVar) {
            super(1);
            this.f46358l = iVar;
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull h0 h0Var) {
            return h0Var.l().O(this.f46358l);
        }
    }

    private h() {
    }

    private final b b(List<?> list, h0 h0Var, i iVar) {
        List<Object> T0 = z.T0(list);
        ArrayList arrayList = new ArrayList();
        for (Object d10 : T0) {
            g d11 = d(this, d10, (h0) null, 2, (Object) null);
            if (d11 != null) {
                arrayList.add(d11);
            }
        }
        if (h0Var != null) {
            return new w(arrayList, h0Var.l().O(iVar));
        }
        return new b(arrayList, new a(iVar));
    }

    public static /* synthetic */ g d(h hVar, Object obj, h0 h0Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            h0Var = null;
        }
        return hVar.c(obj, h0Var);
    }

    @NotNull
    public final b a(@NotNull List<? extends g<?>> list, @NotNull g0 g0Var) {
        return new w(list, g0Var);
    }

    public final g<?> c(Object obj, h0 h0Var) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new u(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new m(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new r(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new l(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new i(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new v((String) obj);
        }
        if (obj instanceof byte[]) {
            return b(m.l0((byte[]) obj), h0Var, i.BYTE);
        }
        if (obj instanceof short[]) {
            return b(m.s0((short[]) obj), h0Var, i.SHORT);
        }
        if (obj instanceof int[]) {
            return b(m.p0((int[]) obj), h0Var, i.INT);
        }
        if (obj instanceof long[]) {
            return b(m.q0((long[]) obj), h0Var, i.LONG);
        }
        if (obj instanceof char[]) {
            return b(m.m0((char[]) obj), h0Var, i.CHAR);
        }
        if (obj instanceof float[]) {
            return b(m.o0((float[]) obj), h0Var, i.FLOAT);
        }
        if (obj instanceof double[]) {
            return b(m.n0((double[]) obj), h0Var, i.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return b(m.t0((boolean[]) obj), h0Var, i.BOOLEAN);
        }
        if (obj == null) {
            return new s();
        }
        return null;
    }
}
