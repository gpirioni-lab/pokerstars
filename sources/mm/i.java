package mm;

import im.l;
import im.n;
import im.q;
import im.u;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import km.c;
import km.e;
import km.f;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import lm.a;
import mm.d;
import org.jetbrains.annotations.NotNull;

public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f44011a = new i();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final g f44012b;

    static {
        g d10 = g.d();
        a.a(d10);
        f44012b = d10;
    }

    private i() {
    }

    public static /* synthetic */ d.a d(i iVar, n nVar, c cVar, km.g gVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return iVar.c(nVar, cVar, gVar, z10);
    }

    public static final boolean f(@NotNull n nVar) {
        return c.f43989a.a().d(((Number) nVar.p(a.f43634e)).intValue()).booleanValue();
    }

    private final String g(q qVar, c cVar) {
        if (qVar.g0()) {
            return b.b(cVar.b(qVar.R()));
        }
        return null;
    }

    @NotNull
    public static final Pair<f, im.c> h(@NotNull byte[] bArr, @NotNull String[] strArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        return new Pair<>(f44011a.k(byteArrayInputStream, strArr), im.c.r1(byteArrayInputStream, f44012b));
    }

    @NotNull
    public static final Pair<f, im.c> i(@NotNull String[] strArr, @NotNull String[] strArr2) {
        return h(a.e(strArr), strArr2);
    }

    @NotNull
    public static final Pair<f, im.i> j(@NotNull String[] strArr, @NotNull String[] strArr2) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.e(strArr));
        return new Pair<>(f44011a.k(byteArrayInputStream, strArr2), im.i.z0(byteArrayInputStream, f44012b));
    }

    private final f k(InputStream inputStream, String[] strArr) {
        return new f(a.e.y(inputStream, f44012b), strArr);
    }

    @NotNull
    public static final Pair<f, l> l(@NotNull byte[] bArr, @NotNull String[] strArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        return new Pair<>(f44011a.k(byteArrayInputStream, strArr), l.Y(byteArrayInputStream, f44012b));
    }

    @NotNull
    public static final Pair<f, l> m(@NotNull String[] strArr, @NotNull String[] strArr2) {
        return l(a.e(strArr), strArr2);
    }

    @NotNull
    public final g a() {
        return f44012b;
    }

    public final d.b b(@NotNull im.d dVar, @NotNull c cVar, @NotNull km.g gVar) {
        String str;
        String str2;
        a.c cVar2 = (a.c) e.a(dVar, a.f43630a);
        if (cVar2 == null || !cVar2.u()) {
            str = "<init>";
        } else {
            str = cVar.getString(cVar2.s());
        }
        if (cVar2 == null || !cVar2.t()) {
            List<u> H = dVar.H();
            ArrayList arrayList = new ArrayList(s.u(H, 10));
            for (u q10 : H) {
                String g10 = f44011a.g(f.q(q10, gVar), cVar);
                if (g10 == null) {
                    return null;
                }
                arrayList.add(g10);
            }
            str2 = z.r0(arrayList, "", "(", ")V", 0, (CharSequence) null, (Function1) null, 56, (Object) null);
        } else {
            str2 = cVar.getString(cVar2.r());
        }
        return new d.b(str, str2);
    }

    public final d.a c(@NotNull n nVar, @NotNull c cVar, @NotNull km.g gVar, boolean z10) {
        a.b bVar;
        int i10;
        String str;
        a.d dVar = (a.d) e.a(nVar, a.f43633d);
        if (dVar == null) {
            return null;
        }
        if (dVar.A()) {
            bVar = dVar.v();
        } else {
            bVar = null;
        }
        if (bVar == null && z10) {
            return null;
        }
        if (bVar == null || !bVar.u()) {
            i10 = nVar.X();
        } else {
            i10 = bVar.s();
        }
        if (bVar == null || !bVar.t()) {
            str = g(f.n(nVar, gVar), cVar);
            if (str == null) {
                return null;
            }
        } else {
            str = cVar.getString(bVar.r());
        }
        return new d.a(cVar.getString(i10), str);
    }

    public final d.b e(@NotNull im.i iVar, @NotNull c cVar, @NotNull km.g gVar) {
        int i10;
        String str;
        im.i iVar2 = iVar;
        c cVar2 = cVar;
        km.g gVar2 = gVar;
        a.c cVar3 = (a.c) e.a(iVar2, a.f43631b);
        if (cVar3 == null || !cVar3.u()) {
            i10 = iVar.Y();
        } else {
            i10 = cVar3.s();
        }
        if (cVar3 == null || !cVar3.t()) {
            List n10 = r.n(f.k(iVar2, gVar2));
            List<u> k02 = iVar.k0();
            ArrayList arrayList = new ArrayList(s.u(k02, 10));
            for (u q10 : k02) {
                arrayList.add(f.q(q10, gVar2));
            }
            List<q> C0 = z.C0(n10, arrayList);
            ArrayList arrayList2 = new ArrayList(s.u(C0, 10));
            for (q g10 : C0) {
                String g11 = f44011a.g(g10, cVar2);
                if (g11 == null) {
                    return null;
                }
                arrayList2.add(g11);
            }
            String g12 = g(f.m(iVar2, gVar2), cVar2);
            if (g12 == null) {
                return null;
            }
            str = z.r0(arrayList2, "", "(", ")", 0, (CharSequence) null, (Function1) null, 56, (Object) null) + g12;
        } else {
            str = cVar2.getString(cVar3.r());
        }
        return new d.b(cVar2.getString(i10), str);
    }
}
