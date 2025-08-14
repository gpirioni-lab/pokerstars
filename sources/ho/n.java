package ho;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import io.c;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ko.d;
import ko.i;
import ko.l;
import ko.o;
import ko.s;
import ko.v;
import ko.x;
import lo.b;

public class n implements lo.a {

    /* renamed from: i  reason: collision with root package name */
    private static final Pattern f41887i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f41888j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    /* renamed from: k  reason: collision with root package name */
    private static final Pattern f41889k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    /* renamed from: l  reason: collision with root package name */
    private static final Pattern f41890l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f41891m = Pattern.compile("`+");

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f41892n = Pattern.compile("^`+");

    /* renamed from: o  reason: collision with root package name */
    private static final Pattern f41893o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");

    /* renamed from: p  reason: collision with root package name */
    private static final Pattern f41894p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");

    /* renamed from: q  reason: collision with root package name */
    private static final Pattern f41895q = Pattern.compile("^ *(?:\n *)?");

    /* renamed from: r  reason: collision with root package name */
    private static final Pattern f41896r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");

    /* renamed from: s  reason: collision with root package name */
    private static final Pattern f41897s = Pattern.compile("\\s+");

    /* renamed from: t  reason: collision with root package name */
    private static final Pattern f41898t = Pattern.compile(" *$");

    /* renamed from: a  reason: collision with root package name */
    private final BitSet f41899a;

    /* renamed from: b  reason: collision with root package name */
    private final BitSet f41900b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Character, no.a> f41901c;

    /* renamed from: d  reason: collision with root package name */
    private final b f41902d;

    /* renamed from: e  reason: collision with root package name */
    private String f41903e;

    /* renamed from: f  reason: collision with root package name */
    private int f41904f;

    /* renamed from: g  reason: collision with root package name */
    private f f41905g;

    /* renamed from: h  reason: collision with root package name */
    private e f41906h;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final int f41907a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f41908b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f41909c;

        a(int i10, boolean z10, boolean z11) {
            this.f41907a = i10;
            this.f41909c = z10;
            this.f41908b = z11;
        }
    }

    public n(b bVar) {
        Map<Character, no.a> f10 = f(bVar.b());
        this.f41901c = f10;
        BitSet e10 = e(f10.keySet());
        this.f41900b = e10;
        this.f41899a = g(e10);
        this.f41902d = bVar;
    }

    private s A() {
        int i10 = this.f41904f;
        int length = this.f41903e.length();
        while (true) {
            int i11 = this.f41904f;
            if (i11 == length || this.f41899a.get(this.f41903e.charAt(i11))) {
                int i12 = this.f41904f;
            } else {
                this.f41904f++;
            }
        }
        int i122 = this.f41904f;
        if (i10 != i122) {
            return M(this.f41903e, i10, i122);
        }
        return null;
    }

    private char B() {
        if (this.f41904f < this.f41903e.length()) {
            return this.f41903e.charAt(this.f41904f);
        }
        return 0;
    }

    private void C(f fVar) {
        boolean z10;
        HashMap hashMap = new HashMap();
        f fVar2 = this.f41905g;
        while (fVar2 != null) {
            f fVar3 = fVar2.f41850e;
            if (fVar3 == fVar) {
                break;
            }
            fVar2 = fVar3;
        }
        while (fVar2 != null) {
            char c10 = fVar2.f41847b;
            no.a aVar = this.f41901c.get(Character.valueOf(c10));
            if (!fVar2.f41849d || aVar == null) {
                fVar2 = fVar2.f41851f;
            } else {
                char d10 = aVar.d();
                f fVar4 = fVar2.f41850e;
                int i10 = 0;
                boolean z11 = false;
                while (true) {
                    z10 = true;
                    if (fVar4 == null || fVar4 == fVar || fVar4 == hashMap.get(Character.valueOf(c10))) {
                        z10 = false;
                    } else {
                        if (fVar4.f41848c && fVar4.f41847b == d10) {
                            i10 = aVar.a(fVar4, fVar2);
                            z11 = true;
                            if (i10 > 0) {
                                break;
                            }
                        }
                        fVar4 = fVar4.f41850e;
                    }
                }
                z10 = false;
                if (!z10) {
                    if (!z11) {
                        hashMap.put(Character.valueOf(c10), fVar2.f41850e);
                        if (!fVar2.f41848c) {
                            F(fVar2);
                        }
                    }
                    fVar2 = fVar2.f41851f;
                } else {
                    x xVar = fVar4.f41846a;
                    x xVar2 = fVar2.f41846a;
                    fVar4.f41852g -= i10;
                    fVar2.f41852g -= i10;
                    xVar.n(xVar.m().substring(0, xVar.m().length() - i10));
                    xVar2.n(xVar2.m().substring(0, xVar2.m().length() - i10));
                    G(fVar4, fVar2);
                    k(xVar, xVar2);
                    aVar.e(xVar, xVar2, i10);
                    if (fVar4.f41852g == 0) {
                        E(fVar4);
                    }
                    if (fVar2.f41852g == 0) {
                        f fVar5 = fVar2.f41851f;
                        E(fVar2);
                        fVar2 = fVar5;
                    }
                }
            }
        }
        while (true) {
            f fVar6 = this.f41905g;
            if (fVar6 != null && fVar6 != fVar) {
                F(fVar6);
            } else {
                return;
            }
        }
    }

    private void D(f fVar) {
        f fVar2 = fVar.f41850e;
        if (fVar2 != null) {
            fVar2.f41851f = fVar.f41851f;
        }
        f fVar3 = fVar.f41851f;
        if (fVar3 == null) {
            this.f41905g = fVar2;
        } else {
            fVar3.f41850e = fVar2;
        }
    }

    private void E(f fVar) {
        fVar.f41846a.l();
        D(fVar);
    }

    private void F(f fVar) {
        D(fVar);
    }

    private void G(f fVar, f fVar2) {
        f fVar3 = fVar2.f41850e;
        while (fVar3 != null && fVar3 != fVar) {
            f fVar4 = fVar3.f41850e;
            F(fVar3);
            fVar3 = fVar4;
        }
    }

    private void H() {
        this.f41906h = this.f41906h.f41842d;
    }

    private a J(no.a aVar, char c10) {
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10 = this.f41904f;
        boolean z14 = false;
        int i11 = 0;
        while (B() == c10) {
            i11++;
            this.f41904f++;
        }
        if (i11 < aVar.c()) {
            this.f41904f = i10;
            return null;
        }
        String str2 = "\n";
        if (i10 == 0) {
            str = str2;
        } else {
            str = this.f41903e.substring(i10 - 1, i10);
        }
        char B = B();
        if (B != 0) {
            str2 = String.valueOf(B);
        }
        Pattern pattern = f41887i;
        boolean matches = pattern.matcher(str).matches();
        Pattern pattern2 = f41896r;
        boolean matches2 = pattern2.matcher(str).matches();
        boolean matches3 = pattern.matcher(str2).matches();
        boolean matches4 = pattern2.matcher(str2).matches();
        if (matches4 || (matches3 && !matches2 && !matches)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (matches2 || (matches && !matches4 && !matches3)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (c10 == '_') {
            if (!z10 || (z11 && !matches)) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z11 && (!z10 || matches3)) {
                z14 = true;
            }
        } else {
            if (!z10 || c10 != aVar.d()) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (z11 && c10 == aVar.b()) {
                z14 = true;
            }
            z12 = z13;
        }
        this.f41904f = i10;
        return new a(i11, z12, z14);
    }

    private void K() {
        h(f41895q);
    }

    private x L(String str) {
        return new x(str);
    }

    private x M(String str, int i10, int i11) {
        return new x(str.substring(i10, i11));
    }

    private void b(e eVar) {
        e eVar2 = this.f41906h;
        if (eVar2 != null) {
            eVar2.f41845g = true;
        }
        this.f41906h = eVar;
    }

    private static void c(char c10, no.a aVar, Map<Character, no.a> map) {
        if (map.put(Character.valueOf(c10), aVar) != null) {
            throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c10 + "'");
        }
    }

    private static void d(Iterable<no.a> iterable, Map<Character, no.a> map) {
        s sVar;
        for (no.a next : iterable) {
            char d10 = next.d();
            char b10 = next.b();
            if (d10 == b10) {
                no.a aVar = map.get(Character.valueOf(d10));
                if (aVar == null || aVar.d() != aVar.b()) {
                    c(d10, next, map);
                } else {
                    if (aVar instanceof s) {
                        sVar = (s) aVar;
                    } else {
                        s sVar2 = new s(d10);
                        sVar2.f(aVar);
                        sVar = sVar2;
                    }
                    sVar.f(next);
                    map.put(Character.valueOf(d10), sVar);
                }
            } else {
                c(d10, next, map);
                c(b10, next, map);
            }
        }
    }

    public static BitSet e(Set<Character> set) {
        BitSet bitSet = new BitSet();
        for (Character charValue : set) {
            bitSet.set(charValue.charValue());
        }
        return bitSet;
    }

    public static Map<Character, no.a> f(List<no.a> list) {
        HashMap hashMap = new HashMap();
        d(Arrays.asList(new no.a[]{new io.a(), new c()}), hashMap);
        d(list, hashMap);
        return hashMap;
    }

    public static BitSet g(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    private String h(Pattern pattern) {
        if (this.f41904f >= this.f41903e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f41903e);
        matcher.region(this.f41904f, this.f41903e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f41904f = matcher.end();
        return matcher.group();
    }

    private void i(s sVar) {
        if (sVar.c() != sVar.d()) {
            l(sVar.c(), sVar.d());
        }
    }

    private void j(x xVar, x xVar2, int i10) {
        if (xVar != null && xVar2 != null && xVar != xVar2) {
            StringBuilder sb2 = new StringBuilder(i10);
            sb2.append(xVar.m());
            s e10 = xVar.e();
            s e11 = xVar2.e();
            while (e10 != e11) {
                sb2.append(((x) e10).m());
                s e12 = e10.e();
                e10.l();
                e10 = e12;
            }
            xVar.n(sb2.toString());
        }
    }

    private void k(s sVar, s sVar2) {
        if (sVar != sVar2 && sVar.e() != sVar2) {
            l(sVar.e(), sVar2.g());
        }
    }

    private void l(s sVar, s sVar2) {
        x xVar = null;
        x xVar2 = null;
        int i10 = 0;
        while (sVar != null) {
            if (sVar instanceof x) {
                xVar2 = (x) sVar;
                if (xVar == null) {
                    xVar = xVar2;
                }
                i10 += xVar2.m().length();
            } else {
                j(xVar, xVar2, i10);
                xVar = null;
                xVar2 = null;
                i10 = 0;
            }
            if (sVar == sVar2) {
                break;
            }
            sVar = sVar.e();
        }
        j(xVar, xVar2, i10);
    }

    private s m() {
        String h10 = h(f41893o);
        if (h10 != null) {
            String substring = h10.substring(1, h10.length() - 1);
            o oVar = new o("mailto:" + substring, (String) null);
            oVar.b(new x(substring));
            return oVar;
        }
        String h11 = h(f41894p);
        if (h11 == null) {
            return null;
        }
        String substring2 = h11.substring(1, h11.length() - 1);
        o oVar2 = new o(substring2, (String) null);
        oVar2.b(new x(substring2));
        return oVar2;
    }

    private s n() {
        this.f41904f++;
        if (B() == 10) {
            i iVar = new i();
            this.f41904f++;
            return iVar;
        }
        if (this.f41904f < this.f41903e.length()) {
            Pattern pattern = f41889k;
            String str = this.f41903e;
            int i10 = this.f41904f;
            if (pattern.matcher(str.substring(i10, i10 + 1)).matches()) {
                String str2 = this.f41903e;
                int i11 = this.f41904f;
                x M = M(str2, i11, i11 + 1);
                this.f41904f++;
                return M;
            }
        }
        return L("\\");
    }

    private s o() {
        String h10;
        String h11 = h(f41892n);
        if (h11 == null) {
            return null;
        }
        int i10 = this.f41904f;
        do {
            h10 = h(f41891m);
            if (h10 == null) {
                this.f41904f = i10;
                return L(h11);
            }
        } while (!h10.equals(h11));
        d dVar = new d();
        String replace = this.f41903e.substring(i10, this.f41904f - h11.length()).replace(10, ' ');
        if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ' && jo.d.e(replace)) {
            replace = replace.substring(1, replace.length() - 1);
        }
        dVar.n(replace);
        return dVar;
    }

    private s p() {
        int i10 = this.f41904f;
        this.f41904f = i10 + 1;
        if (B() != '[') {
            return L("!");
        }
        this.f41904f++;
        x L = L("![");
        b(e.a(L, i10 + 1, this.f41906h, this.f41905g));
        return L;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private ko.s q() {
        /*
            r12 = this;
            int r0 = r12.f41904f
            r1 = 1
            int r0 = r0 + r1
            r12.f41904f = r0
            ho.e r2 = r12.f41906h
            java.lang.String r3 = "]"
            if (r2 != 0) goto L_0x0011
            ko.x r0 = r12.L(r3)
            return r0
        L_0x0011:
            boolean r4 = r2.f41844f
            if (r4 != 0) goto L_0x001d
            r12.H()
            ko.x r0 = r12.L(r3)
            return r0
        L_0x001d:
            char r4 = r12.B()
            r5 = 40
            r6 = 0
            r7 = 0
            if (r4 != r5) goto L_0x006b
            int r4 = r12.f41904f
            int r4 = r4 + r1
            r12.f41904f = r4
            r12.K()
            java.lang.String r4 = r12.v()
            if (r4 == 0) goto L_0x0069
            r12.K()
            java.util.regex.Pattern r5 = f41897s
            java.lang.String r8 = r12.f41903e
            int r9 = r12.f41904f
            int r10 = r9 + -1
            java.lang.String r8 = r8.substring(r10, r9)
            java.util.regex.Matcher r5 = r5.matcher(r8)
            boolean r5 = r5.matches()
            if (r5 == 0) goto L_0x0056
            java.lang.String r5 = r12.x()
            r12.K()
            goto L_0x0057
        L_0x0056:
            r5 = r7
        L_0x0057:
            char r8 = r12.B()
            r9 = 41
            if (r8 != r9) goto L_0x0066
            int r8 = r12.f41904f
            int r8 = r8 + r1
            r12.f41904f = r8
            r8 = 1
            goto L_0x006e
        L_0x0066:
            r12.f41904f = r0
            goto L_0x006d
        L_0x0069:
            r5 = r7
            goto L_0x006d
        L_0x006b:
            r4 = r7
            r5 = r4
        L_0x006d:
            r8 = 0
        L_0x006e:
            if (r8 != 0) goto L_0x00a6
            int r9 = r12.f41904f
            r12.w()
            int r10 = r12.f41904f
            int r10 = r10 - r9
            r11 = 2
            if (r10 <= r11) goto L_0x0083
            java.lang.String r7 = r12.f41903e
            int r10 = r10 + r9
            java.lang.String r7 = r7.substring(r9, r10)
            goto L_0x008f
        L_0x0083:
            boolean r9 = r2.f41845g
            if (r9 != 0) goto L_0x008f
            java.lang.String r7 = r12.f41903e
            int r9 = r2.f41840b
            java.lang.String r7 = r7.substring(r9, r0)
        L_0x008f:
            if (r7 == 0) goto L_0x00a6
            java.lang.String r7 = jo.a.c(r7)
            lo.b r9 = r12.f41902d
            ko.p r7 = r9.a(r7)
            if (r7 == 0) goto L_0x00a6
            java.lang.String r4 = r7.m()
            java.lang.String r5 = r7.o()
            goto L_0x00a7
        L_0x00a6:
            r1 = r8
        L_0x00a7:
            if (r1 == 0) goto L_0x00eb
            boolean r0 = r2.f41841c
            if (r0 == 0) goto L_0x00b3
            ko.m r0 = new ko.m
            r0.<init>(r4, r5)
            goto L_0x00b8
        L_0x00b3:
            ko.o r0 = new ko.o
            r0.<init>(r4, r5)
        L_0x00b8:
            ko.x r1 = r2.f41839a
            ko.s r1 = r1.e()
        L_0x00be:
            if (r1 == 0) goto L_0x00c9
            ko.s r3 = r1.e()
            r0.b(r1)
            r1 = r3
            goto L_0x00be
        L_0x00c9:
            ho.f r1 = r2.f41843e
            r12.C(r1)
            r12.i(r0)
            ko.x r1 = r2.f41839a
            r1.l()
            r12.H()
            boolean r1 = r2.f41841c
            if (r1 != 0) goto L_0x00ea
            ho.e r1 = r12.f41906h
        L_0x00df:
            if (r1 == 0) goto L_0x00ea
            boolean r2 = r1.f41841c
            if (r2 != 0) goto L_0x00e7
            r1.f41844f = r6
        L_0x00e7:
            ho.e r1 = r1.f41842d
            goto L_0x00df
        L_0x00ea:
            return r0
        L_0x00eb:
            r12.f41904f = r0
            r12.H()
            ko.x r0 = r12.L(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ho.n.q():ko.s");
    }

    private s r(no.a aVar, char c10) {
        a J = J(aVar, c10);
        if (J == null) {
            return null;
        }
        int i10 = J.f41907a;
        int i11 = this.f41904f;
        int i12 = i11 + i10;
        this.f41904f = i12;
        x M = M(this.f41903e, i11, i12);
        f fVar = new f(M, c10, J.f41909c, J.f41908b, this.f41905g);
        this.f41905g = fVar;
        fVar.f41852g = i10;
        fVar.f41853h = i10;
        f fVar2 = fVar.f41850e;
        if (fVar2 != null) {
            fVar2.f41851f = fVar;
        }
        return M;
    }

    private s s() {
        String h10 = h(f41890l);
        if (h10 != null) {
            return L(jo.b.a(h10));
        }
        return null;
    }

    private s t() {
        String h10 = h(f41888j);
        if (h10 == null) {
            return null;
        }
        l lVar = new l();
        lVar.n(h10);
        return lVar;
    }

    private s u(s sVar) {
        s sVar2;
        char B = B();
        if (B == 0) {
            return null;
        }
        if (B == 10) {
            sVar2 = y(sVar);
        } else if (B == '!') {
            sVar2 = p();
        } else if (B == '&') {
            sVar2 = s();
        } else if (B == '<') {
            sVar2 = m();
            if (sVar2 == null) {
                sVar2 = t();
            }
        } else if (B != '`') {
            switch (B) {
                case '[':
                    sVar2 = z();
                    break;
                case '\\':
                    sVar2 = n();
                    break;
                case ']':
                    sVar2 = q();
                    break;
                default:
                    if (!this.f41900b.get(B)) {
                        sVar2 = A();
                        break;
                    } else {
                        sVar2 = r(this.f41901c.get(Character.valueOf(B)), B);
                        break;
                    }
            }
        } else {
            sVar2 = o();
        }
        if (sVar2 != null) {
            return sVar2;
        }
        this.f41904f++;
        return L(String.valueOf(B));
    }

    private String v() {
        String str;
        int a10 = jo.c.a(this.f41903e, this.f41904f);
        if (a10 == -1) {
            return null;
        }
        if (B() == '<') {
            str = this.f41903e.substring(this.f41904f + 1, a10 - 1);
        } else {
            str = this.f41903e.substring(this.f41904f, a10);
        }
        this.f41904f = a10;
        return jo.a.e(str);
    }

    private String x() {
        int d10 = jo.c.d(this.f41903e, this.f41904f);
        if (d10 == -1) {
            return null;
        }
        String substring = this.f41903e.substring(this.f41904f + 1, d10 - 1);
        this.f41904f = d10;
        return jo.a.e(substring);
    }

    private s y(s sVar) {
        int i10;
        this.f41904f++;
        if (sVar instanceof x) {
            x xVar = (x) sVar;
            if (xVar.m().endsWith(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX)) {
                String m10 = xVar.m();
                Matcher matcher = f41898t.matcher(m10);
                if (matcher.find()) {
                    i10 = matcher.end() - matcher.start();
                } else {
                    i10 = 0;
                }
                if (i10 > 0) {
                    xVar.n(m10.substring(0, m10.length() - i10));
                }
                if (i10 >= 2) {
                    return new i();
                }
                return new v();
            }
        }
        return new v();
    }

    private s z() {
        int i10 = this.f41904f;
        this.f41904f = i10 + 1;
        x L = L("[");
        b(e.b(L, i10, this.f41906h, this.f41905g));
        return L;
    }

    /* access modifiers changed from: package-private */
    public void I(String str) {
        this.f41903e = str;
        this.f41904f = 0;
        this.f41905g = null;
        this.f41906h = null;
    }

    public void a(String str, s sVar) {
        I(str.trim());
        s sVar2 = null;
        while (true) {
            sVar2 = u(sVar2);
            if (sVar2 != null) {
                sVar.b(sVar2);
            } else {
                C((f) null);
                i(sVar);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int w() {
        if (this.f41904f < this.f41903e.length() && this.f41903e.charAt(this.f41904f) == '[') {
            int i10 = this.f41904f + 1;
            int c10 = jo.c.c(this.f41903e, i10);
            int i11 = c10 - i10;
            if (c10 != -1 && i11 <= 999 && c10 < this.f41903e.length() && this.f41903e.charAt(c10) == ']') {
                this.f41904f = c10 + 1;
                return i11 + 2;
            }
        }
        return 0;
    }
}
