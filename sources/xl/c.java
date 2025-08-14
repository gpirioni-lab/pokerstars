package xl;

import fm.h;
import fm.i;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final nm.c f46779a = new nm.c("javax.annotation.meta.TypeQualifierNickname");
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final nm.c f46780b = new nm.c("javax.annotation.meta.TypeQualifier");
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final nm.c f46781c = new nm.c("javax.annotation.meta.TypeQualifierDefault");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final nm.c f46782d = new nm.c("kotlin.annotations.jvm.UnderMigration");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final List<b> f46783e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final Map<nm.c, r> f46784f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Map<nm.c, r> f46785g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final Set<nm.c> f46786h = t0.i(c0.f(), c0.e());

    static {
        b bVar = b.VALUE_PARAMETER;
        List<b> m10 = r.m(b.FIELD, b.METHOD_RETURN_TYPE, bVar, b.TYPE_PARAMETER_BOUNDS, b.TYPE_USE);
        f46783e = m10;
        nm.c l10 = c0.l();
        h hVar = h.NOT_NULL;
        Map<nm.c, r> l11 = n0.l(y.a(l10, new r(new i(hVar, false, 2, (DefaultConstructorMarker) null), m10, false)), y.a(c0.i(), new r(new i(hVar, false, 2, (DefaultConstructorMarker) null), m10, false)));
        f46784f = l11;
        f46785g = n0.o(n0.l(y.a(new nm.c("javax.annotation.ParametersAreNullableByDefault"), new r(new i(h.NULLABLE, false, 2, (DefaultConstructorMarker) null), q.e(bVar), false, 4, (DefaultConstructorMarker) null)), y.a(new nm.c("javax.annotation.ParametersAreNonnullByDefault"), new r(new i(hVar, false, 2, (DefaultConstructorMarker) null), q.e(bVar), false, 4, (DefaultConstructorMarker) null))), l11);
    }

    @NotNull
    public static final Map<nm.c, r> a() {
        return f46785g;
    }

    @NotNull
    public static final Set<nm.c> b() {
        return f46786h;
    }

    @NotNull
    public static final Map<nm.c, r> c() {
        return f46784f;
    }

    @NotNull
    public static final nm.c d() {
        return f46782d;
    }

    @NotNull
    public static final nm.c e() {
        return f46781c;
    }

    @NotNull
    public static final nm.c f() {
        return f46780b;
    }

    @NotNull
    public static final nm.c g() {
        return f46779a;
    }
}
