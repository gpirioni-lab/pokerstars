package kotlinx.serialization.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.q0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.b0;
import sk.c0;
import sk.d0;
import sk.e0;
import sk.f0;
import sk.h0;
import sk.i0;
import sk.y;
import wn.c;
import xn.a;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u001a\f\u0010\b\u001a\u00020\u0000*\u00020\u0000H\u0002\u001a$\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\"\b\b\u0000\u0010\n*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000\"6\u0010\u0012\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\f0\u000e8\u0002X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u0012\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"", "serialName", "Lkotlinx/serialization/descriptors/e;", "kind", "Lkotlinx/serialization/descriptors/f;", "a", "", "d", "c", "", "T", "Lkotlin/reflect/d;", "Lwn/c;", "b", "", "Ljava/util/Map;", "getBUILTIN_SERIALIZERS$annotations", "()V", "BUILTIN_SERIALIZERS", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class w1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Map<d<? extends Object>, c<? extends Object>> f43604a = n0.l(y.a(n0.b(String.class), a.E(s0.f39155a)), y.a(n0.b(Character.TYPE), a.y(g.f39133a)), y.a(n0.b(char[].class), a.d()), y.a(n0.b(Double.TYPE), a.z(k.f39145a)), y.a(n0.b(double[].class), a.e()), y.a(n0.b(Float.TYPE), a.A(l.f39147a)), y.a(n0.b(float[].class), a.f()), y.a(n0.b(Long.TYPE), a.C(u.f39156a)), y.a(n0.b(long[].class), a.i()), y.a(n0.b(e0.class), a.H(e0.f39767b)), y.a(n0.b(f0.class), a.r()), y.a(n0.b(Integer.TYPE), a.B(r.f39153a)), y.a(n0.b(int[].class), a.g()), y.a(n0.b(c0.class), a.G(c0.f39758b)), y.a(n0.b(d0.class), a.q()), y.a(n0.b(Short.TYPE), a.D(q0.f39152a)), y.a(n0.b(short[].class), a.n()), y.a(n0.b(h0.class), a.I(h0.f39774b)), y.a(n0.b(i0.class), a.s()), y.a(n0.b(Byte.TYPE), a.x(e.f39131a)), y.a(n0.b(byte[].class), a.c()), y.a(n0.b(a0.class), a.F(a0.f39752b)), y.a(n0.b(b0.class), a.p()), y.a(n0.b(Boolean.TYPE), a.w(kotlin.jvm.internal.d.f39130a)), y.a(n0.b(boolean[].class), a.b()), y.a(n0.b(Unit.class), a.v(Unit.f39065a)), y.a(n0.b(kn.a.class), a.u(kn.a.f42521b)));

    @NotNull
    public static final f a(@NotNull String str, @NotNull kotlinx.serialization.descriptors.e eVar) {
        d(str);
        return new v1(str, eVar);
    }

    public static final <T> c<T> b(@NotNull d<T> dVar) {
        return f43604a.get(dVar);
    }

    private static final String c(String str) {
        if (!(str.length() > 0)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char charAt = str.charAt(0);
        sb2.append(Character.isLowerCase(charAt) ? a.g(charAt) : String.valueOf(charAt));
        sb2.append(str.substring(1));
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final void d(java.lang.String r4) {
        /*
            java.util.Map<kotlin.reflect.d<? extends java.lang.Object>, wn.c<? extends java.lang.Object>> r0 = f43604a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0069
            java.lang.Object r1 = r0.next()
            kotlin.reflect.d r1 = (kotlin.reflect.d) r1
            java.lang.String r1 = r1.n()
            java.lang.String r1 = c(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "kotlin."
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r3 = 1
            boolean r2 = kotlin.text.r.B(r4, r2, r3)
            if (r2 != 0) goto L_0x003d
            boolean r2 = kotlin.text.r.B(r4, r1, r3)
            if (r2 != 0) goto L_0x003d
            goto L_0x000a
        L_0x003d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r4 = " there already exist "
            r2.append(r4)
            java.lang.String r4 = c(r1)
            r2.append(r4)
            java.lang.String r4 = "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.String r4 = kotlin.text.k.f(r4)
            r0.<init>(r4)
            throw r0
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.w1.d(java.lang.String):void");
    }
}
