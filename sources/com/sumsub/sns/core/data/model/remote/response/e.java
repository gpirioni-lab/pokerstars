package com.sumsub.sns.core.data.model.remote.response;

import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.ReviewAnswerType;
import com.sumsub.sns.core.data.model.ReviewRejectType;
import com.sumsub.sns.core.data.model.ReviewStatusType;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.response.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0002\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\u0002\u001a\u00020\u0006*\u00020\u0005\u001a\n\u0010\u0002\u001a\u00020\b*\u00020\u0007\u001a\u0016\u0010\u0002\u001a\u00020\f*\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u001a\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\r*\b\u0012\u0004\u0012\u00020\u000e0\r\u001a\n\u0010\u0002\u001a\u00020\u0011*\u00020\u0010¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/d$c$e$c;", "Lcom/sumsub/sns/core/data/model/g$c$a;", "a", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$e;", "Lcom/sumsub/sns/core/data/model/g$c;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f$c;", "Lcom/sumsub/sns/core/data/model/g$d$a;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$f;", "Lcom/sumsub/sns/core/data/model/g$d;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$c;", "", "infoCountry", "Lcom/sumsub/sns/core/data/model/g$a;", "", "Lcom/sumsub/sns/core/data/model/remote/e;", "Lcom/sumsub/sns/core/data/model/g$b;", "Lcom/sumsub/sns/core/data/model/remote/response/d$c$d;", "Lcom/sumsub/sns/core/data/model/g;", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull
    public static final g.c.a a(@NotNull d.c.e.C0562c cVar) {
        DocumentType a10 = DocumentType.Companion.a(cVar.p());
        List<String> x10 = cVar.x();
        if (x10 == null) {
            x10 = r.j();
        }
        List<String> list = x10;
        List<IdentitySide> v10 = cVar.v();
        if (v10 == null) {
            v10 = r.j();
        }
        return new g.c.a(a10, list, v10, cVar.z(), cVar.n(), cVar.l(), cVar.t(), cVar.r(), cVar.j());
    }

    @NotNull
    public static final g.c a(@NotNull d.c.e eVar) {
        List list;
        List<d.c.e.C0562c> g10 = eVar.g();
        if (g10 != null) {
            list = new ArrayList(s.u(g10, 10));
            for (d.c.e.C0562c a10 : g10) {
                list.add(a(a10));
            }
        } else {
            list = r.j();
        }
        List list2 = list;
        Boolean o10 = eVar.o();
        return new g.c(list2, o10 != null ? o10.booleanValue() : false, eVar.q(), eVar.m(), eVar.k(), eVar.i());
    }

    @NotNull
    public static final g.d.a a(@NotNull d.c.f.C0563c cVar) {
        String h10 = cVar.h();
        String f10 = cVar.f();
        ReviewAnswerType l10 = cVar.l();
        if (l10 == null) {
            l10 = ReviewAnswerType.Unknown;
        }
        ReviewAnswerType reviewAnswerType = l10;
        List<String> j10 = cVar.j();
        if (j10 == null) {
            j10 = r.j();
        }
        List<String> list = j10;
        ReviewRejectType n10 = cVar.n();
        if (n10 == null) {
            n10 = ReviewRejectType.Unknown;
        }
        return new g.d.a(h10, f10, reviewAnswerType, list, n10);
    }

    @NotNull
    public static final g.d a(@NotNull d.c.f fVar) {
        Integer v10 = fVar.v();
        ReviewStatusType F = fVar.F();
        if (F == null) {
            F = ReviewStatusType.Unknown;
        }
        ReviewStatusType reviewStatusType = F;
        Integer x10 = fVar.x();
        String n10 = fVar.n();
        d.c.f.C0563c B = fVar.B();
        return new g.d(v10, reviewStatusType, x10, n10, B != null ? a(B) : null, fVar.r(), fVar.p(), fVar.t());
    }

    public static /* synthetic */ g.a a(d.c.C0560c cVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return a(cVar, str);
    }

    @NotNull
    public static final g.a a(@NotNull d.c.C0560c cVar, String str) {
        ArrayList arrayList;
        String p10 = cVar.p();
        String str2 = p10 == null ? str : p10;
        String v10 = cVar.v();
        String z10 = cVar.z();
        String D = cVar.D();
        String B = cVar.B();
        String x10 = cVar.x();
        String t10 = cVar.t();
        String H = cVar.H();
        String r10 = cVar.r();
        String J = cVar.J();
        String F = cVar.F();
        List<Map<String, Object>> n10 = cVar.n();
        if (n10 != null) {
            arrayList = new ArrayList(s.u(n10, 10));
            Iterator<T> it = n10.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ((Map) it.next()).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    String str3 = (String) entry.getKey();
                    Iterator<T> it3 = it;
                    Object value = entry.getValue();
                    Iterator it4 = it2;
                    String str4 = value instanceof String ? (String) value : null;
                    Pair a10 = str4 != null ? y.a(str3, str4) : null;
                    if (a10 != null) {
                        arrayList2.add(a10);
                    }
                    it2 = it4;
                    it = it3;
                }
                arrayList.add(n0.t(arrayList2));
                it = it;
            }
        } else {
            arrayList = null;
        }
        return new g.a(str2, v10, z10, D, B, x10, t10, H, r10, J, F, arrayList, cVar.L());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0049, code lost:
        if (r0 == null) goto L_0x004b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006a  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.data.model.g a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.remote.response.d.c.C0561d r19) {
        /*
            com.sumsub.sns.core.data.model.g r17 = new com.sumsub.sns.core.data.model.g
            java.lang.String r1 = r19.L()
            java.lang.String r2 = r19.j0()
            java.lang.String r3 = r19.z()
            java.lang.String r4 = r19.B()
            java.lang.String r5 = r19.P()
            com.sumsub.sns.core.data.model.remote.response.d$c$e r0 = r19.d0()
            com.sumsub.sns.core.data.model.g$c r6 = a((com.sumsub.sns.core.data.model.remote.response.d.c.e) r0)
            java.lang.String r7 = r19.H()
            com.sumsub.sns.core.data.model.b r8 = r19.v()
            com.sumsub.sns.core.data.model.remote.response.d$c$f r0 = r19.f0()
            com.sumsub.sns.core.data.model.g$d r9 = a((com.sumsub.sns.core.data.model.remote.response.d.c.f) r0)
            java.lang.String r10 = r19.F()
            com.sumsub.sns.core.data.model.remote.response.d$c$c r0 = r19.J()
            r11 = 0
            if (r0 == 0) goto L_0x004b
            com.sumsub.sns.core.data.model.remote.response.d$c$c r12 = r19.N()
            if (r12 == 0) goto L_0x0044
            java.lang.String r12 = r12.p()
            goto L_0x0045
        L_0x0044:
            r12 = r11
        L_0x0045:
            com.sumsub.sns.core.data.model.g$a r0 = a(r0, r12)
            if (r0 != 0) goto L_0x0056
        L_0x004b:
            com.sumsub.sns.core.data.model.remote.response.d$c$c r0 = r19.N()
            if (r0 == 0) goto L_0x0058
            r12 = 1
            com.sumsub.sns.core.data.model.g$a r0 = a(r0, r11, r12, r11)
        L_0x0056:
            r12 = r0
            goto L_0x0059
        L_0x0058:
            r12 = r11
        L_0x0059:
            java.lang.String r13 = r19.V()
            java.util.List r0 = r19.X()
            if (r0 == 0) goto L_0x006a
            java.util.List r0 = a((java.util.List<com.sumsub.sns.core.data.model.remote.e>) r0)
            r18 = r0
            goto L_0x006c
        L_0x006a:
            r18 = r11
        L_0x006c:
            java.lang.String r14 = r19.D()
            java.lang.String r15 = r19.Z()
            java.util.List r16 = r19.b0()
            r0 = r17
            r11 = r12
            r12 = r13
            r13 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.e.a(com.sumsub.sns.core.data.model.remote.response.d$c$d):com.sumsub.sns.core.data.model.g");
    }

    @NotNull
    public static final List<g.b> a(@NotNull List<com.sumsub.sns.core.data.model.remote.e> list) {
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (com.sumsub.sns.core.data.model.remote.e eVar : list) {
            String c10 = eVar.c();
            String e10 = eVar.e();
            if (e10 == null) {
                e10 = "";
            }
            arrayList.add(new g.b(c10, e10));
        }
        return arrayList;
    }
}
