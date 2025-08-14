package we;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.RegionDescription;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorRegionDescription;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import ld.f0;
import le.k0;
import org.jetbrains.annotations.NotNull;
import sk.r;
import tf.q;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28610a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f28611b;

    /* renamed from: we.a$a  reason: collision with other inner class name */
    public enum C0444a {
        ALL,
        CURRENT_CLUSTER,
        ALL_CLUSTERS
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28612a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                we.a$a[] r0 = we.a.C0444a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                we.a$a r1 = we.a.C0444a.ALL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                we.a$a r1 = we.a.C0444a.CURRENT_CLUSTER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                we.a$a r1 = we.a.C0444a.ALL_CLUSTERS     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f28612a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: we.a.b.<clinit>():void");
        }
    }

    private a() {
    }

    public static final boolean a(@NotNull String str, k0 k0Var) {
        List<k0> h10 = h(str, (C0444a) null, 2, (Object) null);
        if ((h10 instanceof Collection) && h10.isEmpty()) {
            return false;
        }
        for (k0 a10 : h10) {
            if (Intrinsics.a(a10, k0Var)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final Spannable b(@NotNull String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p1.k(str));
        boolean z10 = false;
        try {
            if (!f28611b) {
                spannableStringBuilder.setSpan(new w("", p1.f28760a.p()), 0, spannableStringBuilder.length(), 33);
            }
        } catch (Exception unused) {
            f28611b = true;
        }
        if (spannableStringBuilder.length() > 0) {
            z10 = true;
        }
        if (z10) {
            spannableStringBuilder = spannableStringBuilder.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        spannableStringBuilder.append(f(str));
        return spannableStringBuilder;
    }

    @NotNull
    public static final String d(@NotNull UserInfo userInfo) {
        String str;
        String C = p1.C(userInfo.getStreet());
        String C2 = p1.C(userInfo.getCity());
        String C3 = p1.C(userInfo.getZipCode());
        if (!r.E(C2)) {
            s0 s0Var = s0.f39155a;
            str = String.format("%n%s", Arrays.copyOf(new Object[]{C2}, 1));
        } else {
            str = "";
        }
        String str2 = C + str;
        String i10 = p1.i(f28610a.l(userInfo), C3);
        s0 s0Var2 = s0.f39155a;
        return s.n1(String.format("%s%n%s", Arrays.copyOf(new Object[]{p1.i(str2, i10), b(userInfo.getCountryCode())}, 2))).toString();
    }

    @NotNull
    public static final String f(@NotNull String str) {
        Locale locale = new Locale(u.B1(f0.D0(), 2), str);
        return locale.getDisplayCountry(locale);
    }

    @NotNull
    public static final List<k0> g(@NotNull String str, @NotNull C0444a aVar) {
        ArrayList arrayList;
        String j02 = q.f39874p0.c().j0();
        VectorRegionDescription<RegionDescription> regions = Translation.regions(str);
        ArrayList arrayList2 = new ArrayList(s.u(regions, 10));
        for (RegionDescription regionDescription : regions) {
            String lowerCase = regionDescription.getRegionCode().toLowerCase(Locale.ROOT);
            arrayList2.add(new k0(j02 + lowerCase, regionDescription.getName()));
        }
        int i10 = b.f28612a[aVar.ordinal()];
        if (i10 == 1) {
            return arrayList2;
        }
        if (i10 == 2) {
            arrayList = new ArrayList();
            for (Object next : arrayList2) {
                if (q.f39874p0.c().n().contains(((k0) next).a())) {
                    arrayList.add(next);
                }
            }
        } else if (i10 == 3) {
            arrayList = new ArrayList();
            for (Object next2 : arrayList2) {
                if (z.X0(s.w(q.f39874p0.d())).contains(((k0) next2).a())) {
                    arrayList.add(next2);
                }
            }
        } else {
            throw new r();
        }
        return arrayList;
    }

    public static /* synthetic */ List h(String str, C0444a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = MfRAMService.R1().M1();
        }
        if ((i10 & 2) != 0) {
            aVar = C0444a.ALL;
        }
        return g(str, aVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: le.k0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String l(com.pokerstars.mpsrv.UserInfo r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.getCountryCode()
            r1 = 0
            r2 = 2
            java.util.List r0 = h(r0, r1, r2, r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x000e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0039
            java.lang.Object r2 = r0.next()
            r3 = r2
            le.k0 r3 = (le.k0) r3
            java.lang.String r4 = r7.getStateCode()
            java.lang.String r3 = r3.a()
            tf.q$a r5 = tf.q.f39874p0
            tf.q r5 = r5.c()
            java.lang.String r5 = r5.j0()
            java.lang.String r3 = kotlin.text.s.C0(r3, r5)
            r5 = 1
            boolean r3 = kotlin.text.r.B(r4, r3, r5)
            if (r3 == 0) goto L_0x000e
            r1 = r2
        L_0x0039:
            le.k0 r1 = (le.k0) r1
            if (r1 == 0) goto L_0x0043
            java.lang.String r0 = r1.b()
            if (r0 != 0) goto L_0x0047
        L_0x0043:
            java.lang.String r0 = r7.getStateCode()
        L_0x0047:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: we.a.l(com.pokerstars.mpsrv.UserInfo):java.lang.String");
    }

    @NotNull
    public final Spannable c(@NotNull String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        try {
            w wVar = new w("", p1.f28760a.p());
            int i10 = 0;
            int length = str.toCharArray().length;
            while (true) {
                if (i10 < length) {
                    int codePointAt = Character.codePointAt(str, i10);
                    if (127462 <= codePointAt && 127487 >= codePointAt) {
                        spannableStringBuilder.setSpan(wVar, i10, i10 + 4, 33);
                        break;
                    }
                    i10++;
                } else {
                    break;
                }
            }
        } catch (Exception unused) {
        }
        return spannableStringBuilder;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: le.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: le.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: le.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: le.g} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final le.g e(@org.jetbrains.annotations.NotNull java.lang.String r10) {
        /*
            r9 = this;
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            java.util.Map r0 = r0.i()
            java.lang.Object r0 = r0.get(r10)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x000f
            r0 = r10
        L_0x000f:
            java.lang.String r0 = r9.i(r0)
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            java.lang.String r3 = r1.G2()
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            le.k0 r1 = r1.u2()
            r8 = 0
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = r1.a()
            goto L_0x002c
        L_0x002b:
            r1 = r8
        L_0x002c:
            wf.w r2 = wf.w.f40773a
            r5 = 0
            r6 = 4
            r7 = 0
            r4 = r1
            java.util.List r2 = wf.w.b(r2, r3, r4, r5, r6, r7)
            java.util.Iterator r2 = r2.iterator()
        L_0x003a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0057
            java.lang.Object r3 = r2.next()
            r4 = r3
            le.g r4 = (le.g) r4
            java.lang.String r4 = r4.b()
            java.lang.String r4 = we.p1.C(r4)
            r5 = 1
            boolean r4 = kotlin.text.r.B(r0, r4, r5)
            if (r4 == 0) goto L_0x003a
            r8 = r3
        L_0x0057:
            le.g r8 = (le.g) r8
            if (r8 != 0) goto L_0x0081
            java.lang.Throwable r0 = new java.lang.Throwable
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "R2D - MAW city name: '"
            r2.append(r3)
            r2.append(r10)
            java.lang.String r10 = "' not matched against our cities list for province code: '"
            r2.append(r10)
            r2.append(r1)
            java.lang.String r10 = "'"
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            r0.<init>(r10)
            com.pokerstars.mf.d1.f(r0)
        L_0x0081:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: we.a.e(java.lang.String):le.g");
    }

    @NotNull
    public final String i(@NotNull String str) {
        if (!j4.f31247a.F()) {
            return str;
        }
        p1 p1Var = p1.f28760a;
        return p1Var.q(p1Var.o(str));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: le.k0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final le.k0 j(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r6 = this;
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            java.util.Map r0 = r0.j()
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x000f
            r0 = r7
        L_0x000f:
            java.lang.String r0 = r6.i(r0)
            r1 = 3
            r2 = 0
            java.util.List r1 = h(r2, r2, r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L_0x001d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x003c
            java.lang.Object r3 = r1.next()
            r4 = r3
            le.k0 r4 = (le.k0) r4
            we.a r5 = f28610a
            java.lang.String r4 = r4.b()
            java.lang.String r4 = r5.i(r4)
            r5 = 1
            boolean r4 = kotlin.text.r.B(r0, r4, r5)
            if (r4 == 0) goto L_0x001d
            r2 = r3
        L_0x003c:
            le.k0 r2 = (le.k0) r2
            if (r2 != 0) goto L_0x005e
            java.lang.Throwable r0 = new java.lang.Throwable
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "R2D - MAW province code for: '"
            r1.append(r3)
            r1.append(r7)
            java.lang.String r7 = "' not matched against our provinces list"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            com.pokerstars.mf.d1.f(r0)
        L_0x005e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: we.a.j(java.lang.String):le.k0");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: le.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: le.k0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final le.k0 k(@org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 3
            java.util.List r1 = h(r0, r0, r1, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: we.a.k(java.lang.String):le.k0");
    }
}
