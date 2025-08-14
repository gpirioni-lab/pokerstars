package wf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.CityDescription;
import com.pokerstars.mpsrv.RegionDescription;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.VectorCityDescription;
import com.pokerstars.mpsrv.VectorRegionDescription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import le.g;
import le.i;
import le.k0;
import le.n0;
import org.jetbrains.annotations.NotNull;
import we.a;
import we.v;

public final class w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w f40773a = new w();

    /* renamed from: b  reason: collision with root package name */
    private static i f40774b;

    /* renamed from: c  reason: collision with root package name */
    private static n0 f40775c;

    /* renamed from: d  reason: collision with root package name */
    private static g f40776d;

    private w() {
    }

    public static /* synthetic */ List b(w wVar, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return wVar.a(str, str2, z10);
    }

    public static /* synthetic */ List d(w wVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return wVar.c(str);
    }

    public static /* synthetic */ List p(w wVar, i iVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return wVar.o(iVar, str);
    }

    public static /* synthetic */ List t(w wVar, String str, a.C0444a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = MfRAMService.R1().q2().c();
        }
        if ((i10 & 2) != 0) {
            aVar = a.C0444a.ALL;
        }
        return wVar.s(str, aVar);
    }

    @NotNull
    public final List<g> a(String str, String str2, boolean z10) {
        String str3;
        String str4 = "";
        if (str == null) {
            str = str4;
        }
        if (str2 != null) {
            str4 = str2;
        }
        VectorCityDescription<CityDescription> cities = Translation.cities(str, str4);
        ArrayList arrayList = new ArrayList(s.u(cities, 10));
        for (CityDescription cityDescription : cities) {
            if (z10) {
                str3 = str2;
            } else {
                str3 = null;
            }
            arrayList.add(new g(cityDescription, str3));
        }
        return arrayList;
    }

    @NotNull
    public final List<i> c(String str) {
        boolean z10;
        j4 j4Var = j4.f31247a;
        if (w1.o(j4Var.q(), new String[0]).size() != 0) {
            JsonArray<JsonElement> o10 = w1.o(j4Var.q(), new String[0]);
            ArrayList arrayList = new ArrayList(s.u(o10, 10));
            for (JsonElement O : o10) {
                arrayList.add(new i(w1.O(O, "")));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object next : arrayList) {
                i iVar = (i) next;
                if (Intrinsics.a(iVar.c(), str) || r.E(iVar.c())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    arrayList2.add(next);
                }
            }
            return z.K0(arrayList2);
        }
        String[] iSOCountries = Locale.getISOCountries();
        ArrayList arrayList3 = new ArrayList(iSOCountries.length);
        for (String iVar2 : iSOCountries) {
            arrayList3.add(new i(iVar2));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object next2 : arrayList3) {
            if (!Intrinsics.a(((i) next2).c(), str)) {
                arrayList4.add(next2);
            }
        }
        return z.K0(arrayList4);
    }

    public final g e(String str, String str2, String str3) {
        Object obj;
        Iterator it = b(this, str2, str3, false, 4, (Object) null).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (r.B(((g) obj).a(), str, true)) {
                break;
            }
        }
        return (g) obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: le.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: le.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: le.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: le.i} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final le.i f(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            java.util.List r1 = d(r4, r0, r1, r0)
            java.util.Iterator r1 = r1.iterator()
        L_0x000a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0022
            java.lang.Object r2 = r1.next()
            r3 = r2
            le.i r3 = (le.i) r3
            java.lang.String r3 = r3.c()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r5)
            if (r3 == 0) goto L_0x000a
            r0 = r2
        L_0x0022:
            le.i r0 = (le.i) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.w.f(java.lang.String):le.i");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: le.k0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final le.k0 g(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 3
            java.util.List r1 = t(r4, r0, r0, r1, r0)
            java.util.Iterator r1 = r1.iterator()
        L_0x000a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0022
            java.lang.Object r2 = r1.next()
            r3 = r2
            le.k0 r3 = (le.k0) r3
            java.lang.String r3 = r3.a()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r5)
            if (r3 == 0) goto L_0x000a
            r0 = r2
        L_0x0022:
            le.k0 r0 = (le.k0) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.w.g(java.lang.String):le.k0");
    }

    public final n0 h(String str) {
        T t10;
        Iterator<T> it = u().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((n0) t10).a(), str)) {
                break;
            }
        }
        return (n0) t10;
    }

    public final g i() {
        return f40776d;
    }

    public final i j() {
        return f40774b;
    }

    public final n0 k() {
        return f40775c;
    }

    public final boolean l() {
        i iVar = f40774b;
        return Intrinsics.a("FR", iVar != null ? iVar.c() : null);
    }

    public final boolean m() {
        return f40775c != null;
    }

    @NotNull
    public final List<g> n() {
        return r.n(f40776d);
    }

    @NotNull
    public final List<i> o(@NotNull i iVar, String str) {
        iVar.g(iVar.c().toUpperCase(Locale.ROOT));
        List<String> b10 = v.f28792a.b();
        ArrayList arrayList = new ArrayList(s.u(b10, 10));
        for (String iVar2 : b10) {
            arrayList.add(new i(iVar2));
        }
        List V0 = z.V0(arrayList);
        if (!V0.contains(iVar)) {
            V0.add(iVar);
        }
        if (str != null) {
            V0.remove(new i(str));
        }
        return z.K0(V0);
    }

    @NotNull
    public final List<k0> q() {
        k0 u22 = MfRAMService.R1().u2();
        boolean z10 = true;
        if (t(f40773a, (String) null, (a.C0444a) null, 3, (Object) null).size() <= 1) {
            z10 = false;
        }
        if (!z10) {
            u22 = null;
        }
        return r.n(u22);
    }

    @NotNull
    public final List<n0> r() {
        n0 n0Var = f40775c;
        boolean z10 = true;
        if (f40773a.u().size() <= 1) {
            z10 = false;
        }
        if (!z10) {
            n0Var = null;
        }
        return r.n(n0Var);
    }

    @NotNull
    public final List<k0> s(@NotNull String str, @NotNull a.C0444a aVar) {
        return a.g(str, aVar);
    }

    @NotNull
    public final List<n0> u() {
        String str;
        i iVar = f40774b;
        if (iVar == null || (str = iVar.c()) == null) {
            str = "";
        }
        VectorRegionDescription<RegionDescription> regions = Translation.regions(str);
        ArrayList arrayList = new ArrayList(s.u(regions, 10));
        for (RegionDescription n0Var : regions) {
            arrayList.add(new n0(n0Var));
        }
        return arrayList;
    }

    public final void v() {
        f40774b = null;
        f40775c = null;
        f40776d = null;
    }

    public final void w(g gVar) {
        f40776d = gVar;
    }

    public final void x(i iVar) {
        f40774b = iVar;
    }

    public final void y(n0 n0Var) {
        f40775c = n0Var;
    }
}
