package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.j1;
import pl.u0;
import pl.x0;
import pl.y;

public final class b0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f42597a = new b0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final kotlin.reflect.jvm.internal.impl.renderer.c f42598b = kotlin.reflect.jvm.internal.impl.renderer.c.f42799g;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f42599a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.k$a[] r0 = kotlin.reflect.k.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.k$a r1 = kotlin.reflect.k.a.EXTENSION_RECEIVER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.k$a r1 = kotlin.reflect.k.a.INSTANCE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.k$a r1 = kotlin.reflect.k.a.VALUE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f42599a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.b0.a.<clinit>():void");
        }
    }

    static final class b extends t implements Function1<j1, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f42600l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(j1 j1Var) {
            return b0.f42597a.h(j1Var.getType());
        }
    }

    static final class c extends t implements Function1<j1, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f42601l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(j1 j1Var) {
            return b0.f42597a.h(j1Var.getType());
        }
    }

    private b0() {
    }

    private final void a(StringBuilder sb2, x0 x0Var) {
        if (x0Var != null) {
            sb2.append(h(x0Var.getType()));
            sb2.append(".");
        }
    }

    private final void b(StringBuilder sb2, pl.a aVar) {
        boolean z10;
        x0 i10 = g0.i(aVar);
        x0 L = aVar.L();
        a(sb2, i10);
        if (i10 == null || L == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            sb2.append("(");
        }
        a(sb2, L);
        if (z10) {
            sb2.append(")");
        }
    }

    private final String c(pl.a aVar) {
        if (aVar instanceof u0) {
            return g((u0) aVar);
        }
        if (aVar instanceof y) {
            return d((y) aVar);
        }
        throw new IllegalStateException(("Illegal callable: " + aVar).toString());
    }

    @NotNull
    public final String d(@NotNull y yVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        b0 b0Var = f42597a;
        b0Var.b(sb2, yVar);
        sb2.append(f42598b.v(yVar.getName(), true));
        Appendable unused = z.p0(yVar.h(), sb2, ", ", "(", ")", 0, (CharSequence) null, b.f42600l, 48, (Object) null);
        sb2.append(": ");
        sb2.append(b0Var.h(yVar.getReturnType()));
        return sb2.toString();
    }

    @NotNull
    public final String e(@NotNull y yVar) {
        StringBuilder sb2 = new StringBuilder();
        b0 b0Var = f42597a;
        b0Var.b(sb2, yVar);
        Appendable unused = z.p0(yVar.h(), sb2, ", ", "(", ")", 0, (CharSequence) null, c.f42601l, 48, (Object) null);
        sb2.append(" -> ");
        sb2.append(b0Var.h(yVar.getReturnType()));
        return sb2.toString();
    }

    @NotNull
    public final String f(@NotNull s sVar) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f42599a[sVar.getKind().ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else if (i10 == 3) {
            sb2.append("parameter #" + sVar.getIndex() + ' ' + sVar.getName());
        }
        sb2.append(" of ");
        sb2.append(f42597a.c(sVar.k().A()));
        return sb2.toString();
    }

    @NotNull
    public final String g(@NotNull u0 u0Var) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (u0Var.K()) {
            str = "var ";
        } else {
            str = "val ";
        }
        sb2.append(str);
        b0 b0Var = f42597a;
        b0Var.b(sb2, u0Var);
        sb2.append(f42598b.v(u0Var.getName(), true));
        sb2.append(": ");
        sb2.append(b0Var.h(u0Var.getType()));
        return sb2.toString();
    }

    @NotNull
    public final String h(@NotNull g0 g0Var) {
        return f42598b.w(g0Var);
    }
}
