package org.joda.time.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import org.joda.time.v;

public class p {

    /* renamed from: j  reason: collision with root package name */
    private static final ConcurrentMap<String, Pattern> f45392j = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private int f45393a;

    /* renamed from: b  reason: collision with root package name */
    private int f45394b;

    /* renamed from: c  reason: collision with root package name */
    private int f45395c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f45396d;

    /* renamed from: e  reason: collision with root package name */
    private f f45397e;

    /* renamed from: f  reason: collision with root package name */
    private List<Object> f45398f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f45399g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45400h;

    /* renamed from: i  reason: collision with root package name */
    private c[] f45401i;

    static class a implements r, q {

        /* renamed from: a  reason: collision with root package name */
        private final r[] f45402a;

        /* renamed from: b  reason: collision with root package name */
        private final q[] f45403b;

        a(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            e(list, arrayList, arrayList2);
            if (arrayList.size() <= 0) {
                this.f45402a = null;
            } else {
                this.f45402a = (r[]) arrayList.toArray(new r[arrayList.size()]);
            }
            if (arrayList2.size() <= 0) {
                this.f45403b = null;
            } else {
                this.f45403b = (q[]) arrayList2.toArray(new q[arrayList2.size()]);
            }
        }

        private void d(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object add : objArr) {
                    list.add(add);
                }
            }
        }

        private void e(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10 += 2) {
                Object obj = list.get(i10);
                if (obj instanceof r) {
                    if (obj instanceof a) {
                        d(list2, ((a) obj).f45402a);
                    } else {
                        list2.add(obj);
                    }
                }
                Object obj2 = list.get(i10 + 1);
                if (obj2 instanceof q) {
                    if (obj2 instanceof a) {
                        d(list3, ((a) obj2).f45403b);
                    } else {
                        list3.add(obj2);
                    }
                }
            }
        }

        public int a(v vVar, int i10, Locale locale) {
            r[] rVarArr = this.f45402a;
            int length = rVarArr.length;
            int i11 = 0;
            while (i11 < i10) {
                length--;
                if (length < 0) {
                    break;
                }
                i11 += rVarArr[length].a(vVar, Integer.MAX_VALUE, locale);
            }
            return i11;
        }

        public void b(StringBuffer stringBuffer, v vVar, Locale locale) {
            for (r b10 : this.f45402a) {
                b10.b(stringBuffer, vVar, locale);
            }
        }

        public int c(v vVar, Locale locale) {
            r[] rVarArr = this.f45402a;
            int length = rVarArr.length;
            int i10 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return i10;
                }
                i10 += rVarArr[length].c(vVar, locale);
            }
        }
    }

    static class b extends d {

        /* renamed from: b  reason: collision with root package name */
        private final f f45404b;

        /* renamed from: c  reason: collision with root package name */
        private final f f45405c;

        /* renamed from: d  reason: collision with root package name */
        private final String[] f45406d;

        b(f fVar, f fVar2) {
            this.f45404b = fVar;
            this.f45405c = fVar2;
            HashSet hashSet = new HashSet();
            for (String str : fVar.b()) {
                for (String str2 : this.f45405c.b()) {
                    hashSet.add(str + str2);
                }
            }
            this.f45406d = (String[]) hashSet.toArray(new String[hashSet.size()]);
        }

        public int a(int i10) {
            return this.f45404b.a(i10) + this.f45405c.a(i10);
        }

        public String[] b() {
            return (String[]) this.f45406d.clone();
        }

        public void c(StringBuffer stringBuffer, int i10) {
            this.f45404b.c(stringBuffer, i10);
            this.f45405c.c(stringBuffer, i10);
        }
    }

    static abstract class d implements f {

        /* renamed from: a  reason: collision with root package name */
        private volatile String[] f45415a;

        d() {
        }

        public void d(Set<f> set) {
            if (this.f45415a == null) {
                int i10 = Integer.MAX_VALUE;
                String str = null;
                for (String str2 : b()) {
                    if (str2.length() < i10) {
                        i10 = str2.length();
                        str = str2;
                    }
                }
                HashSet hashSet = new HashSet();
                for (f next : set) {
                    if (next != null) {
                        for (String str3 : next.b()) {
                            if (str3.length() > i10 || (str3.equalsIgnoreCase(str) && !str3.equals(str))) {
                                hashSet.add(str3);
                            }
                        }
                    }
                }
                this.f45415a = (String[]) hashSet.toArray(new String[hashSet.size()]);
            }
        }
    }

    static class e implements r, q {

        /* renamed from: b  reason: collision with root package name */
        static final e f45416b = new e("");

        /* renamed from: a  reason: collision with root package name */
        private final String f45417a;

        e(String str) {
            this.f45417a = str;
        }

        public int a(v vVar, int i10, Locale locale) {
            return 0;
        }

        public void b(StringBuffer stringBuffer, v vVar, Locale locale) {
            stringBuffer.append(this.f45417a);
        }

        public int c(v vVar, Locale locale) {
            return this.f45417a.length();
        }
    }

    interface f {
        int a(int i10);

        String[] b();

        void c(StringBuffer stringBuffer, int i10);

        void d(Set<f> set);
    }

    static class g extends d {

        /* renamed from: b  reason: collision with root package name */
        private final String f45418b;

        /* renamed from: c  reason: collision with root package name */
        private final String f45419c;

        g(String str, String str2) {
            this.f45418b = str;
            this.f45419c = str2;
        }

        public int a(int i10) {
            return (i10 == 1 ? this.f45418b : this.f45419c).length();
        }

        public String[] b() {
            return new String[]{this.f45418b, this.f45419c};
        }

        public void c(StringBuffer stringBuffer, int i10) {
            stringBuffer.append(i10 == 1 ? this.f45418b : this.f45419c);
        }
    }

    static class h implements r, q {

        /* renamed from: a  reason: collision with root package name */
        private final String f45420a;

        /* renamed from: b  reason: collision with root package name */
        private final String f45421b;

        /* renamed from: c  reason: collision with root package name */
        private final String[] f45422c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f45423d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f45424e;

        /* renamed from: f  reason: collision with root package name */
        private final r f45425f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public volatile r f45426g;

        /* renamed from: h  reason: collision with root package name */
        private final q f45427h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public volatile q f45428i;

        h(String str, String str2, String[] strArr, r rVar, q qVar, boolean z10, boolean z11) {
            this.f45420a = str;
            this.f45421b = str2;
            if ((str2 == null || str.equals(str2)) && (strArr == null || strArr.length == 0)) {
                this.f45422c = new String[]{str};
            } else {
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                treeSet.add(str);
                treeSet.add(str2);
                if (strArr != null) {
                    int length = strArr.length;
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        }
                        treeSet.add(strArr[length]);
                    }
                }
                ArrayList arrayList = new ArrayList(treeSet);
                Collections.reverse(arrayList);
                this.f45422c = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            this.f45425f = rVar;
            this.f45427h = qVar;
            this.f45423d = z10;
            this.f45424e = z11;
        }

        public int a(v vVar, int i10, Locale locale) {
            int a10 = this.f45425f.a(vVar, i10, locale);
            if (a10 < i10) {
                return a10 + this.f45426g.a(vVar, i10, locale);
            }
            return a10;
        }

        public void b(StringBuffer stringBuffer, v vVar, Locale locale) {
            String str;
            r rVar = this.f45425f;
            r rVar2 = this.f45426g;
            rVar.b(stringBuffer, vVar, locale);
            if (this.f45423d) {
                if (rVar.a(vVar, 1, locale) > 0) {
                    if (this.f45424e) {
                        int a10 = rVar2.a(vVar, 2, locale);
                        if (a10 > 0) {
                            if (a10 > 1) {
                                str = this.f45420a;
                            } else {
                                str = this.f45421b;
                            }
                            stringBuffer.append(str);
                        }
                    } else {
                        stringBuffer.append(this.f45420a);
                    }
                }
            } else if (this.f45424e && rVar2.a(vVar, 1, locale) > 0) {
                stringBuffer.append(this.f45420a);
            }
            rVar2.b(stringBuffer, vVar, locale);
        }

        public int c(v vVar, Locale locale) {
            int i10;
            String str;
            r rVar = this.f45425f;
            r rVar2 = this.f45426g;
            int c10 = rVar.c(vVar, locale) + rVar2.c(vVar, locale);
            if (this.f45423d) {
                if (rVar.a(vVar, 1, locale) <= 0) {
                    return c10;
                }
                if (this.f45424e) {
                    int a10 = rVar2.a(vVar, 2, locale);
                    if (a10 <= 0) {
                        return c10;
                    }
                    if (a10 > 1) {
                        str = this.f45420a;
                    } else {
                        str = this.f45421b;
                    }
                    i10 = str.length();
                } else {
                    i10 = this.f45420a.length();
                }
            } else if (!this.f45424e || rVar2.a(vVar, 1, locale) <= 0) {
                return c10;
            } else {
                i10 = this.f45420a.length();
            }
            return c10 + i10;
        }

        /* access modifiers changed from: package-private */
        public h f(r rVar, q qVar) {
            this.f45426g = rVar;
            this.f45428i = qVar;
            return this;
        }
    }

    static class i extends d {

        /* renamed from: b  reason: collision with root package name */
        private final String f45429b;

        i(String str) {
            this.f45429b = str;
        }

        public int a(int i10) {
            return this.f45429b.length();
        }

        public String[] b() {
            return new String[]{this.f45429b};
        }

        public void c(StringBuffer stringBuffer, int i10) {
            stringBuffer.append(this.f45429b);
        }
    }

    public p() {
        s();
    }

    private p a(r rVar, q qVar) {
        boolean z10;
        this.f45398f.add(rVar);
        this.f45398f.add(qVar);
        boolean z11 = this.f45399g;
        boolean z12 = true;
        if (rVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f45399g = z10 | z11;
        boolean z13 = this.f45400h;
        if (qVar != null) {
            z12 = false;
        }
        this.f45400h = z13 | z12;
        return this;
    }

    private void c(int i10) {
        d(i10, this.f45393a);
    }

    private void d(int i10, int i11) {
        c cVar = new c(i11, this.f45394b, this.f45395c, this.f45396d, i10, this.f45401i, this.f45397e, (f) null);
        a(cVar, cVar);
        this.f45401i[i10] = cVar;
        this.f45397e = null;
    }

    private p l(String str, String str2, String[] strArr, boolean z10, boolean z11) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException();
        }
        t();
        List<Object> list = this.f45398f;
        if (list.size() == 0) {
            if (z11 && !z10) {
                e eVar = e.f45416b;
                h hVar = new h(str, str2, strArr, eVar, eVar, z10, z11);
                a(hVar, hVar);
            }
            return this;
        }
        h hVar2 = null;
        int size = list.size();
        while (true) {
            int i10 = size - 1;
            if (i10 < 0) {
                break;
            } else if (list.get(i10) instanceof h) {
                hVar2 = (h) list.get(i10);
                list = list.subList(i10 + 1, list.size());
                break;
            } else {
                size = i10 - 1;
            }
        }
        List<Object> list2 = list;
        if (hVar2 == null || list2.size() != 0) {
            Object[] u10 = u(list2);
            list2.clear();
            h hVar3 = new h(str, str2, strArr, (r) u10[0], (q) u10[1], z10, z11);
            list2.add(hVar3);
            list2.add(hVar3);
            return this;
        }
        throw new IllegalStateException("Cannot have two adjacent separators");
    }

    private p p(f fVar) {
        Object obj;
        Object obj2 = null;
        if (this.f45398f.size() > 0) {
            List<Object> list = this.f45398f;
            obj2 = list.get(list.size() - 2);
            List<Object> list2 = this.f45398f;
            obj = list2.get(list2.size() - 1);
        } else {
            obj = null;
        }
        if (obj2 == null || obj == null || obj2 != obj || !(obj2 instanceof c)) {
            throw new IllegalStateException("No field to apply suffix to");
        }
        t();
        c cVar = new c((c) obj2, fVar);
        List<Object> list3 = this.f45398f;
        list3.set(list3.size() - 2, cVar);
        List<Object> list4 = this.f45398f;
        list4.set(list4.size() - 1, cVar);
        this.f45401i[cVar.e()] = cVar;
        return this;
    }

    private void t() throws IllegalStateException {
        if (this.f45397e == null) {
            this.f45397e = null;
            return;
        }
        throw new IllegalStateException("Prefix not followed by field");
    }

    private static Object[] u(List<Object> list) {
        int size = list.size();
        if (size == 0) {
            e eVar = e.f45416b;
            return new Object[]{eVar, eVar};
        } else if (size != 1) {
            a aVar = new a(list);
            return new Object[]{aVar, aVar};
        } else {
            return new Object[]{list.get(0), list.get(1)};
        }
    }

    private static o z(List<Object> list, boolean z10, boolean z11) {
        if (!z10 || !z11) {
            int size = list.size();
            if (size >= 2 && (list.get(0) instanceof h)) {
                h hVar = (h) list.get(0);
                if (hVar.f45428i == null && hVar.f45426g == null) {
                    o z12 = z(list.subList(2, size), z10, z11);
                    h f10 = hVar.f(z12.d(), z12.c());
                    return new o(f10, f10);
                }
            }
            Object[] u10 = u(list);
            if (z10) {
                return new o((r) null, (q) u10[1]);
            }
            if (z11) {
                return new o((r) u10[0], (q) null);
            }
            return new o((r) u10[0], (q) u10[1]);
        }
        throw new IllegalStateException("Builder has created neither a printer nor a parser");
    }

    public p b() {
        c(3);
        return this;
    }

    public p e() {
        c(4);
        return this;
    }

    public p f(String str) {
        if (str != null) {
            t();
            e eVar = new e(str);
            a(eVar, eVar);
            return this;
        }
        throw new IllegalArgumentException("Literal must not be null");
    }

    public p g() {
        c(5);
        return this;
    }

    public p h() {
        c(1);
        return this;
    }

    public p i() {
        c(6);
        return this;
    }

    public p j() {
        c(9);
        return this;
    }

    public p k(String str) {
        return l(str, str, (String[]) null, true, true);
    }

    public p m(String str) {
        return l(str, str, (String[]) null, false, true);
    }

    public p n(String str) {
        if (str != null) {
            return p(new i(str));
        }
        throw new IllegalArgumentException();
    }

    public p o(String str, String str2) {
        if (str != null && str2 != null) {
            return p(new g(str, str2));
        }
        throw new IllegalArgumentException();
    }

    public p q() {
        c(2);
        return this;
    }

    public p r() {
        c(0);
        return this;
    }

    public void s() {
        this.f45393a = 1;
        this.f45394b = 2;
        this.f45395c = 10;
        this.f45396d = false;
        this.f45397e = null;
        List<Object> list = this.f45398f;
        if (list == null) {
            this.f45398f = new ArrayList();
        } else {
            list.clear();
        }
        this.f45399g = false;
        this.f45400h = false;
        this.f45401i = new c[10];
    }

    public p v(int i10) {
        this.f45393a = i10;
        return this;
    }

    public p w() {
        this.f45394b = 4;
        return this;
    }

    public p x() {
        this.f45394b = 5;
        return this;
    }

    public o y() {
        o z10 = z(this.f45398f, this.f45399g, this.f45400h);
        for (c cVar : this.f45401i) {
            if (cVar != null) {
                cVar.d(this.f45401i);
            }
        }
        this.f45401i = (c[]) this.f45401i.clone();
        return z10;
    }

    static class c implements r, q {

        /* renamed from: a  reason: collision with root package name */
        private final int f45407a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45408b;

        /* renamed from: c  reason: collision with root package name */
        private final int f45409c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f45410d;

        /* renamed from: e  reason: collision with root package name */
        private final int f45411e;

        /* renamed from: f  reason: collision with root package name */
        private final c[] f45412f;

        /* renamed from: g  reason: collision with root package name */
        private final f f45413g;

        /* renamed from: h  reason: collision with root package name */
        private final f f45414h;

        c(int i10, int i11, int i12, boolean z10, int i13, c[] cVarArr, f fVar, f fVar2) {
            this.f45407a = i10;
            this.f45408b = i11;
            this.f45409c = i12;
            this.f45410d = z10;
            this.f45411e = i13;
            this.f45412f = cVarArr;
            this.f45413g = fVar;
            this.f45414h = fVar2;
        }

        public int a(v vVar, int i10, Locale locale) {
            if (i10 <= 0) {
                return 0;
            }
            return (this.f45408b == 4 || f(vVar) != Long.MAX_VALUE) ? 1 : 0;
        }

        public void b(StringBuffer stringBuffer, v vVar, Locale locale) {
            long f10 = f(vVar);
            if (f10 != Long.MAX_VALUE) {
                int i10 = (int) f10;
                if (this.f45411e >= 8) {
                    i10 = (int) (f10 / 1000);
                }
                f fVar = this.f45413g;
                if (fVar != null) {
                    fVar.c(stringBuffer, i10);
                }
                int length = stringBuffer.length();
                int i11 = this.f45407a;
                if (i11 <= 1) {
                    i.e(stringBuffer, i10);
                } else {
                    i.b(stringBuffer, i10, i11);
                }
                if (this.f45411e >= 8) {
                    int abs = (int) (Math.abs(f10) % 1000);
                    if (this.f45411e == 8 || abs > 0) {
                        if (f10 < 0 && f10 > -1000) {
                            stringBuffer.insert(length, '-');
                        }
                        stringBuffer.append('.');
                        i.b(stringBuffer, abs, 3);
                    }
                }
                f fVar2 = this.f45414h;
                if (fVar2 != null) {
                    fVar2.c(stringBuffer, i10);
                }
            }
        }

        public int c(v vVar, Locale locale) {
            int i10;
            long f10 = f(vVar);
            if (f10 == Long.MAX_VALUE) {
                return 0;
            }
            int max = Math.max(i.g(f10), this.f45407a);
            if (this.f45411e >= 8) {
                if (f10 < 0) {
                    i10 = 5;
                } else {
                    i10 = 4;
                }
                max = Math.max(max, i10) + 1;
                if (this.f45411e == 9 && Math.abs(f10) % 1000 == 0) {
                    max -= 4;
                }
                f10 /= 1000;
            }
            int i11 = (int) f10;
            f fVar = this.f45413g;
            if (fVar != null) {
                max += fVar.a(i11);
            }
            f fVar2 = this.f45414h;
            if (fVar2 != null) {
                return max + fVar2.a(i11);
            }
            return max;
        }

        public void d(c[] cVarArr) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (c cVar : cVarArr) {
                if (cVar != null && !equals(cVar)) {
                    hashSet.add(cVar.f45413g);
                    hashSet2.add(cVar.f45414h);
                }
            }
            f fVar = this.f45413g;
            if (fVar != null) {
                fVar.d(hashSet);
            }
            f fVar2 = this.f45414h;
            if (fVar2 != null) {
                fVar2.d(hashSet2);
            }
        }

        /* access modifiers changed from: package-private */
        public int e() {
            return this.f45411e;
        }

        /* access modifiers changed from: package-private */
        public long f(v vVar) {
            org.joda.time.p pVar;
            long j10;
            int i10;
            if (this.f45408b == 4) {
                pVar = null;
            } else {
                pVar = vVar.c();
            }
            if (pVar != null && !g(pVar, this.f45411e)) {
                return Long.MAX_VALUE;
            }
            switch (this.f45411e) {
                case 0:
                    i10 = vVar.a(org.joda.time.i.n());
                    break;
                case 1:
                    i10 = vVar.a(org.joda.time.i.j());
                    break;
                case 2:
                    i10 = vVar.a(org.joda.time.i.l());
                    break;
                case 3:
                    i10 = vVar.a(org.joda.time.i.b());
                    break;
                case 4:
                    i10 = vVar.a(org.joda.time.i.g());
                    break;
                case 5:
                    i10 = vVar.a(org.joda.time.i.i());
                    break;
                case 6:
                    i10 = vVar.a(org.joda.time.i.k());
                    break;
                case 7:
                    i10 = vVar.a(org.joda.time.i.h());
                    break;
                case 8:
                case 9:
                    j10 = (((long) vVar.a(org.joda.time.i.k())) * 1000) + ((long) vVar.a(org.joda.time.i.h()));
                    break;
                default:
                    return Long.MAX_VALUE;
            }
            j10 = (long) i10;
            if (j10 == 0) {
                int i11 = this.f45408b;
                if (i11 == 1) {
                    if (h(vVar)) {
                        c[] cVarArr = this.f45412f;
                        int i12 = this.f45411e;
                        if (cVarArr[i12] == this) {
                            int min = Math.min(i12, 8);
                            while (true) {
                                min--;
                                if (min >= 0) {
                                    if (!g(pVar, min) || this.f45412f[min] == null) {
                                    }
                                }
                            }
                        }
                    }
                    return Long.MAX_VALUE;
                } else if (i11 == 2) {
                    if (h(vVar)) {
                        c[] cVarArr2 = this.f45412f;
                        int i13 = this.f45411e;
                        if (cVarArr2[i13] == this) {
                            for (int i14 = i13 + 1; i14 <= 9; i14++) {
                                if (g(pVar, i14) && this.f45412f[i14] != null) {
                                    return Long.MAX_VALUE;
                                }
                            }
                        }
                    }
                    return Long.MAX_VALUE;
                } else if (i11 != 5) {
                    return j10;
                } else {
                    return Long.MAX_VALUE;
                }
            }
            return j10;
        }

        /* access modifiers changed from: package-private */
        public boolean g(org.joda.time.p pVar, int i10) {
            switch (i10) {
                case 0:
                    return pVar.f(org.joda.time.i.n());
                case 1:
                    return pVar.f(org.joda.time.i.j());
                case 2:
                    return pVar.f(org.joda.time.i.l());
                case 3:
                    return pVar.f(org.joda.time.i.b());
                case 4:
                    return pVar.f(org.joda.time.i.g());
                case 5:
                    return pVar.f(org.joda.time.i.i());
                case 6:
                    return pVar.f(org.joda.time.i.k());
                case 7:
                    return pVar.f(org.joda.time.i.h());
                case 8:
                case 9:
                    if (pVar.f(org.joda.time.i.k()) || pVar.f(org.joda.time.i.h())) {
                        return true;
                    }
                    return false;
                default:
                    return false;
            }
        }

        /* access modifiers changed from: package-private */
        public boolean h(v vVar) {
            int size = vVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (vVar.getValue(i10) != 0) {
                    return false;
                }
            }
            return true;
        }

        c(c cVar, f fVar) {
            this.f45407a = cVar.f45407a;
            this.f45408b = cVar.f45408b;
            this.f45409c = cVar.f45409c;
            this.f45410d = cVar.f45410d;
            this.f45411e = cVar.f45411e;
            this.f45412f = cVar.f45412f;
            this.f45413g = cVar.f45413g;
            f fVar2 = cVar.f45414h;
            this.f45414h = fVar2 != null ? new b(fVar2, fVar) : fVar;
        }
    }
}
