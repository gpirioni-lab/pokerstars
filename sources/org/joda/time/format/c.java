package org.joda.time.format;

import com.google.android.exoplayer2.C;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import com.urbanairship.remotedata.RemoteData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.connection.RealConnection;
import org.joda.time.n;
import org.joda.time.u;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Object> f45298a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private Object f45299b;

    static class a implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final char f45300a;

        a(char c10) {
            this.f45300a = c10;
        }

        public int estimateParsedLength() {
            return 1;
        }

        public int estimatePrintedLength() {
            return 1;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            char upperCase;
            char upperCase2;
            if (i10 >= charSequence.length()) {
                return ~i10;
            }
            char charAt = charSequence.charAt(i10);
            char c10 = this.f45300a;
            if (charAt == c10 || (upperCase = Character.toUpperCase(charAt)) == (upperCase2 = Character.toUpperCase(c10)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
                return i10 + 1;
            }
            return ~i10;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            appendable.append(this.f45300a);
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            appendable.append(this.f45300a);
        }
    }

    /* renamed from: org.joda.time.format.c$c  reason: collision with other inner class name */
    static class C0840c extends g {
        protected C0840c(org.joda.time.d dVar, int i10, boolean z10) {
            super(dVar, i10, z10, i10);
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            int i11;
            char charAt;
            int parseInto = super.parseInto(eVar, charSequence, i10);
            if (parseInto < 0 || parseInto == (i11 = this.f45311b + i10)) {
                return parseInto;
            }
            if (this.f45312c && ((charAt = charSequence.charAt(i10)) == '-' || charAt == '+')) {
                i11++;
            }
            if (parseInto > i11) {
                return ~(i11 + 1);
            }
            if (parseInto < i11) {
                return ~parseInto;
            }
            return parseInto;
        }
    }

    static class d implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final org.joda.time.d f45305a;

        /* renamed from: b  reason: collision with root package name */
        protected int f45306b;

        /* renamed from: c  reason: collision with root package name */
        protected int f45307c;

        protected d(org.joda.time.d dVar, int i10, int i11) {
            this.f45305a = dVar;
            i11 = i11 > 18 ? 18 : i11;
            this.f45306b = i10;
            this.f45307c = i11;
        }

        private long[] a(long j10, org.joda.time.c cVar) {
            long j11;
            long m10 = cVar.l().m();
            int i10 = this.f45307c;
            while (true) {
                switch (i10) {
                    case 1:
                        j11 = 10;
                        break;
                    case 2:
                        j11 = 100;
                        break;
                    case 3:
                        j11 = 1000;
                        break;
                    case 4:
                        j11 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
                        break;
                    case 5:
                        j11 = 100000;
                        break;
                    case 6:
                        j11 = 1000000;
                        break;
                    case 7:
                        j11 = 10000000;
                        break;
                    case 8:
                        j11 = 100000000;
                        break;
                    case 9:
                        j11 = C.NANOS_PER_SECOND;
                        break;
                    case 10:
                        j11 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
                        break;
                    case 11:
                        j11 = 100000000000L;
                        break;
                    case 12:
                        j11 = MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US;
                        break;
                    case 13:
                        j11 = 10000000000000L;
                        break;
                    case 14:
                        j11 = 100000000000000L;
                        break;
                    case 15:
                        j11 = 1000000000000000L;
                        break;
                    case 16:
                        j11 = 10000000000000000L;
                        break;
                    case 17:
                        j11 = 100000000000000000L;
                        break;
                    case 18:
                        j11 = 1000000000000000000L;
                        break;
                    default:
                        j11 = 1;
                        break;
                }
                if ((m10 * j11) / j11 == m10) {
                    return new long[]{(j10 * j11) / m10, (long) i10};
                }
                i10--;
            }
        }

        /* access modifiers changed from: protected */
        public void b(Appendable appendable, long j10, org.joda.time.a aVar) throws IOException {
            String str;
            org.joda.time.c F = this.f45305a.F(aVar);
            int i10 = this.f45306b;
            try {
                long w10 = F.w(j10);
                if (w10 == 0) {
                    while (true) {
                        i10--;
                        if (i10 >= 0) {
                            appendable.append('0');
                        } else {
                            return;
                        }
                    }
                } else {
                    long[] a10 = a(w10, F);
                    long j11 = a10[0];
                    int i11 = (int) a10[1];
                    if ((2147483647L & j11) == j11) {
                        str = Integer.toString((int) j11);
                    } else {
                        str = Long.toString(j11);
                    }
                    int length = str.length();
                    while (length < i11) {
                        appendable.append('0');
                        i10--;
                        i11--;
                    }
                    if (i10 < i11) {
                        while (i10 < i11 && length > 1 && str.charAt(length - 1) == '0') {
                            i11--;
                            length--;
                        }
                        if (length < str.length()) {
                            for (int i12 = 0; i12 < length; i12++) {
                                appendable.append(str.charAt(i12));
                            }
                            return;
                        }
                    }
                    appendable.append(str);
                }
            } catch (RuntimeException unused) {
                c.P(appendable, i10);
            }
        }

        public int estimateParsedLength() {
            return this.f45307c;
        }

        public int estimatePrintedLength() {
            return this.f45307c;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            org.joda.time.c F = this.f45305a.F(eVar.m());
            int min = Math.min(this.f45307c, charSequence.length() - i10);
            long m10 = F.l().m() * 10;
            long j10 = 0;
            int i11 = 0;
            while (i11 < min) {
                char charAt = charSequence.charAt(i10 + i11);
                if (charAt < '0' || charAt > '9') {
                    break;
                }
                i11++;
                m10 /= 10;
                j10 += ((long) (charAt - '0')) * m10;
            }
            long j11 = j10 / 10;
            if (i11 == 0) {
                return ~i10;
            }
            if (j11 > 2147483647L) {
                return ~i10;
            }
            eVar.r(new ro.l(org.joda.time.d.L(), ro.j.f46395a, F.l()), (int) j11);
            return i10 + i11;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            b(appendable, j10, aVar);
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            b(appendable, uVar.getChronology().F(uVar, 0), uVar.getChronology());
        }
    }

    static class e implements l {

        /* renamed from: a  reason: collision with root package name */
        private final l[] f45308a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45309b;

        e(l[] lVarArr) {
            int estimateParsedLength;
            this.f45308a = lVarArr;
            int length = lVarArr.length;
            int i10 = 0;
            while (true) {
                length--;
                if (length >= 0) {
                    l lVar = lVarArr[length];
                    if (lVar != null && (estimateParsedLength = lVar.estimateParsedLength()) > i10) {
                        i10 = estimateParsedLength;
                    }
                } else {
                    this.f45309b = i10;
                    return;
                }
            }
        }

        public int estimateParsedLength() {
            return this.f45309b;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            int i11;
            int i12;
            l[] lVarArr = this.f45308a;
            int length = lVarArr.length;
            Object u10 = eVar.u();
            boolean z10 = false;
            Object obj = null;
            int i13 = i10;
            int i14 = i13;
            int i15 = 0;
            while (true) {
                if (i15 >= length) {
                    break;
                }
                l lVar = lVarArr[i15];
                if (lVar != null) {
                    int parseInto = lVar.parseInto(eVar, charSequence, i10);
                    if (parseInto >= i10) {
                        if (parseInto <= i13) {
                            continue;
                        } else if (parseInto >= charSequence.length() || (i12 = i15 + 1) >= length || lVarArr[i12] == null) {
                            return parseInto;
                        } else {
                            obj = eVar.u();
                            i13 = parseInto;
                        }
                    } else if (parseInto < 0 && (i11 = ~parseInto) > i14) {
                        i14 = i11;
                    }
                    eVar.q(u10);
                    i15++;
                } else if (i13 <= i10) {
                    return i10;
                } else {
                    z10 = true;
                }
            }
            if (i13 <= i10 && (i13 != i10 || !z10)) {
                return ~i14;
            }
            if (obj != null) {
                eVar.q(obj);
            }
            return i13;
        }
    }

    static abstract class f implements n, l {

        /* renamed from: a  reason: collision with root package name */
        protected final org.joda.time.d f45310a;

        /* renamed from: b  reason: collision with root package name */
        protected final int f45311b;

        /* renamed from: c  reason: collision with root package name */
        protected final boolean f45312c;

        f(org.joda.time.d dVar, int i10, boolean z10) {
            this.f45310a = dVar;
            this.f45311b = i10;
            this.f45312c = z10;
        }

        public int estimateParsedLength() {
            return this.f45311b;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            int i11;
            int i12;
            int i13;
            boolean z10;
            boolean z11;
            char charAt;
            CharSequence charSequence2 = charSequence;
            int i14 = i10;
            int min = Math.min(this.f45311b, charSequence.length() - i14);
            int i15 = 0;
            boolean z12 = false;
            boolean z13 = false;
            while (true) {
                if (i15 >= min) {
                    break;
                }
                int i16 = i14 + i15;
                char charAt2 = charSequence2.charAt(i16);
                if (i15 != 0 || ((charAt2 != '-' && charAt2 != '+') || !this.f45312c)) {
                    if (charAt2 < '0' || charAt2 > '9') {
                        break;
                    }
                    i15++;
                } else {
                    z10 = true;
                    if (charAt2 == '-') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (charAt2 != '+') {
                        z10 = false;
                    }
                    int i17 = i15 + 1;
                    if (i17 >= min || (charAt = charSequence2.charAt(i16 + 1)) < '0' || charAt > '9') {
                        boolean z14 = z11;
                        z13 = z10;
                        z12 = z14;
                    } else {
                        min = Math.min(min + 1, charSequence.length() - i14);
                        i15 = i17;
                        boolean z15 = z11;
                        z13 = z10;
                        z12 = z15;
                    }
                }
            }
            boolean z142 = z11;
            z13 = z10;
            z12 = z142;
            if (i15 == 0) {
                return ~i14;
            }
            if (i15 < 9) {
                if (z12 || z13) {
                    i13 = i14 + 1;
                } else {
                    i13 = i14;
                }
                int i18 = i13 + 1;
                try {
                    int charAt3 = charSequence2.charAt(i13) - '0';
                    i11 = i14 + i15;
                    while (i18 < i11) {
                        int charAt4 = (((charAt3 << 3) + (charAt3 << 1)) + charSequence2.charAt(i18)) - 48;
                        i18++;
                        charAt3 = charAt4;
                    }
                    if (z12) {
                        i12 = -charAt3;
                    } else {
                        i12 = charAt3;
                    }
                } catch (StringIndexOutOfBoundsException unused) {
                    return ~i14;
                }
            } else if (z13) {
                int i19 = i14 + 1;
                i11 = i14 + i15;
                i12 = Integer.parseInt(charSequence2.subSequence(i19, i11).toString());
            } else {
                int i20 = i14 + i15;
                i12 = Integer.parseInt(charSequence2.subSequence(i14, i20).toString());
                i11 = i20;
            }
            eVar.s(this.f45310a, i12);
            return i11;
        }
    }

    static class h implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final String f45314a;

        h(String str) {
            this.f45314a = str;
        }

        public int estimateParsedLength() {
            return this.f45314a.length();
        }

        public int estimatePrintedLength() {
            return this.f45314a.length();
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            if (c.X(charSequence, i10, this.f45314a)) {
                return i10 + this.f45314a.length();
            }
            return ~i10;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            appendable.append(this.f45314a);
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            appendable.append(this.f45314a);
        }
    }

    enum j implements n, l {
        INSTANCE;
        
        private static final List<String> ALL_IDS = null;
        private static final List<String> BASE_GROUPED_IDS = null;
        private static final Map<String, List<String>> GROUPED_IDS = null;
        static final int MAX_LENGTH = 0;
        static final int MAX_PREFIX_LENGTH = 0;

        static {
            BASE_GROUPED_IDS = new ArrayList();
            ArrayList<String> arrayList = new ArrayList<>(org.joda.time.f.i());
            ALL_IDS = arrayList;
            Collections.sort(arrayList);
            GROUPED_IDS = new HashMap();
            int i10 = 0;
            int i11 = 0;
            for (String str : arrayList) {
                int indexOf = str.indexOf(47);
                if (indexOf >= 0) {
                    if (indexOf < str.length()) {
                        indexOf++;
                    }
                    i11 = Math.max(i11, indexOf);
                    String substring = str.substring(0, indexOf + 1);
                    String substring2 = str.substring(indexOf);
                    Map<String, List<String>> map = GROUPED_IDS;
                    if (!map.containsKey(substring)) {
                        map.put(substring, new ArrayList());
                    }
                    map.get(substring).add(substring2);
                } else {
                    BASE_GROUPED_IDS.add(str);
                }
                i10 = Math.max(i10, str.length());
            }
            MAX_LENGTH = i10;
            MAX_PREFIX_LENGTH = i11;
        }

        public int estimateParsedLength() {
            return MAX_LENGTH;
        }

        public int estimatePrintedLength() {
            return MAX_LENGTH;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            String str;
            int i11;
            String str2;
            List<String> list = BASE_GROUPED_IDS;
            int length = charSequence.length();
            int min = Math.min(length, MAX_PREFIX_LENGTH + i10);
            int i12 = i10;
            while (true) {
                if (i12 >= min) {
                    str = "";
                    i11 = i10;
                    break;
                } else if (charSequence.charAt(i12) == '/') {
                    int i13 = i12 + 1;
                    str = charSequence.subSequence(i10, i13).toString();
                    i11 = str.length() + i10;
                    if (i12 < length - 1) {
                        str2 = str + charSequence.charAt(i13);
                    } else {
                        str2 = str;
                    }
                    list = GROUPED_IDS.get(str2);
                    if (list == null) {
                        return ~i10;
                    }
                } else {
                    i12++;
                }
            }
            String str3 = null;
            for (int i14 = 0; i14 < list.size(); i14++) {
                String str4 = list.get(i14);
                if (c.W(charSequence, i11, str4) && (str3 == null || str4.length() > str3.length())) {
                    str3 = str4;
                }
            }
            if (str3 == null) {
                return ~i10;
            }
            eVar.w(org.joda.time.f.g(str + str3));
            return i11 + str3.length();
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            appendable.append(fVar != null ? fVar.n() : "");
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
        }
    }

    static class k implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, org.joda.time.f> f45318a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45319b;

        k(int i10, Map<String, org.joda.time.f> map) {
            this.f45319b = i10;
            this.f45318a = map;
        }

        private String a(long j10, org.joda.time.f fVar, Locale locale) {
            if (fVar == null) {
                return "";
            }
            int i10 = this.f45319b;
            if (i10 == 0) {
                return fVar.p(j10, locale);
            }
            if (i10 != 1) {
                return "";
            }
            return fVar.w(j10, locale);
        }

        public int estimateParsedLength() {
            return this.f45319b == 1 ? 4 : 20;
        }

        public int estimatePrintedLength() {
            return this.f45319b == 1 ? 4 : 20;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            Map<String, org.joda.time.f> map = this.f45318a;
            if (map == null) {
                map = org.joda.time.e.e();
            }
            String str = null;
            for (String next : map.keySet()) {
                if (c.W(charSequence, i10, next) && (str == null || next.length() > str.length())) {
                    str = next;
                }
            }
            if (str == null) {
                return ~i10;
            }
            eVar.w(map.get(str));
            return i10 + str.length();
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            appendable.append(a(j10 - ((long) i10), fVar, locale));
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
        }
    }

    static class l implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final String f45320a;

        /* renamed from: b  reason: collision with root package name */
        private final String f45321b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f45322c;

        /* renamed from: d  reason: collision with root package name */
        private final int f45323d;

        /* renamed from: e  reason: collision with root package name */
        private final int f45324e;

        l(String str, String str2, boolean z10, int i10, int i11) {
            this.f45320a = str;
            this.f45321b = str2;
            this.f45322c = z10;
            if (i10 <= 0 || i11 < i10) {
                throw new IllegalArgumentException();
            }
            if (i10 > 4) {
                i10 = 4;
                i11 = 4;
            }
            this.f45323d = i10;
            this.f45324e = i11;
        }

        private int a(CharSequence charSequence, int i10, int i11) {
            int i12 = 0;
            for (int min = Math.min(charSequence.length() - i10, i11); min > 0; min--) {
                char charAt = charSequence.charAt(i10 + i12);
                if (charAt < '0' || charAt > '9') {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        public int estimatePrintedLength() {
            int i10 = this.f45323d;
            int i11 = (i10 + 1) << 1;
            if (this.f45322c) {
                i11 += i10 - 1;
            }
            String str = this.f45320a;
            if (str == null || str.length() <= i11) {
                return i11;
            }
            return this.f45320a.length();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:38:0x0080, code lost:
            if (r6 <= '9') goto L_0x0082;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int parseInto(org.joda.time.format.e r12, java.lang.CharSequence r13, int r14) {
            /*
                r11 = this;
                int r0 = r13.length()
                int r0 = r0 - r14
                java.lang.String r1 = r11.f45321b
                r2 = 43
                r3 = 45
                r4 = 0
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                if (r1 == 0) goto L_0x003a
                int r1 = r1.length()
                if (r1 != 0) goto L_0x0027
                if (r0 <= 0) goto L_0x0023
                char r1 = r13.charAt(r14)
                if (r1 == r3) goto L_0x003a
                if (r1 != r2) goto L_0x0023
                goto L_0x003a
            L_0x0023:
                r12.v(r5)
                return r14
            L_0x0027:
                java.lang.String r1 = r11.f45321b
                boolean r1 = org.joda.time.format.c.X(r13, r14, r1)
                if (r1 == 0) goto L_0x003a
                r12.v(r5)
                java.lang.String r12 = r11.f45321b
                int r12 = r12.length()
                int r14 = r14 + r12
                return r14
            L_0x003a:
                r1 = 1
                if (r0 > r1) goto L_0x003f
                int r12 = ~r14
                return r12
            L_0x003f:
                char r5 = r13.charAt(r14)
                if (r5 != r3) goto L_0x0047
                r2 = 1
                goto L_0x004a
            L_0x0047:
                if (r5 != r2) goto L_0x0126
                r2 = 0
            L_0x004a:
                int r0 = r0 + -1
                int r14 = r14 + r1
                r3 = 2
                int r5 = r11.a(r13, r14, r3)
                if (r5 >= r3) goto L_0x0056
                int r12 = ~r14
                return r12
            L_0x0056:
                int r5 = org.joda.time.format.i.i(r13, r14)
                r6 = 23
                if (r5 <= r6) goto L_0x0060
                int r12 = ~r14
                return r12
            L_0x0060:
                r6 = 3600000(0x36ee80, float:5.044674E-39)
                int r5 = r5 * r6
                int r0 = r0 + -2
                int r14 = r14 + r3
                if (r0 > 0) goto L_0x006c
                goto L_0x011b
            L_0x006c:
                char r6 = r13.charAt(r14)
                r7 = 58
                r8 = 48
                if (r6 != r7) goto L_0x007c
                int r0 = r0 + -1
                int r14 = r14 + 1
                r4 = 1
                goto L_0x0082
            L_0x007c:
                if (r6 < r8) goto L_0x011b
                r9 = 57
                if (r6 > r9) goto L_0x011b
            L_0x0082:
                int r6 = r11.a(r13, r14, r3)
                if (r6 != 0) goto L_0x008c
                if (r4 != 0) goto L_0x008c
                goto L_0x011b
            L_0x008c:
                if (r6 >= r3) goto L_0x0090
                int r12 = ~r14
                return r12
            L_0x0090:
                int r6 = org.joda.time.format.i.i(r13, r14)
                r9 = 59
                if (r6 <= r9) goto L_0x009a
                int r12 = ~r14
                return r12
            L_0x009a:
                r10 = 60000(0xea60, float:8.4078E-41)
                int r6 = r6 * r10
                int r5 = r5 + r6
                int r0 = r0 + -2
                int r14 = r14 + 2
                if (r0 > 0) goto L_0x00a8
                goto L_0x011b
            L_0x00a8:
                if (r4 == 0) goto L_0x00b6
                char r6 = r13.charAt(r14)
                if (r6 == r7) goto L_0x00b2
                goto L_0x011b
            L_0x00b2:
                int r0 = r0 + -1
                int r14 = r14 + 1
            L_0x00b6:
                int r6 = r11.a(r13, r14, r3)
                if (r6 != 0) goto L_0x00bf
                if (r4 != 0) goto L_0x00bf
                goto L_0x011b
            L_0x00bf:
                if (r6 >= r3) goto L_0x00c3
                int r12 = ~r14
                return r12
            L_0x00c3:
                int r6 = org.joda.time.format.i.i(r13, r14)
                if (r6 <= r9) goto L_0x00cb
                int r12 = ~r14
                return r12
            L_0x00cb:
                int r6 = r6 * 1000
                int r5 = r5 + r6
                int r0 = r0 + -2
                int r14 = r14 + 2
                if (r0 > 0) goto L_0x00d5
                goto L_0x011b
            L_0x00d5:
                if (r4 == 0) goto L_0x00ea
                char r0 = r13.charAt(r14)
                r6 = 46
                if (r0 == r6) goto L_0x00e8
                char r0 = r13.charAt(r14)
                r6 = 44
                if (r0 == r6) goto L_0x00e8
                goto L_0x011b
            L_0x00e8:
                int r14 = r14 + 1
            L_0x00ea:
                r0 = 3
                int r0 = r11.a(r13, r14, r0)
                if (r0 != 0) goto L_0x00f4
                if (r4 != 0) goto L_0x00f4
                goto L_0x011b
            L_0x00f4:
                if (r0 >= r1) goto L_0x00f8
                int r12 = ~r14
                return r12
            L_0x00f8:
                int r4 = r14 + 1
                char r14 = r13.charAt(r14)
                int r14 = r14 - r8
                int r14 = r14 * 100
                int r5 = r5 + r14
                if (r0 <= r1) goto L_0x011a
                int r14 = r4 + 1
                char r1 = r13.charAt(r4)
                int r1 = r1 - r8
                int r1 = r1 * 10
                int r5 = r5 + r1
                if (r0 <= r3) goto L_0x011b
                int r0 = r14 + 1
                char r13 = r13.charAt(r14)
                int r13 = r13 - r8
                int r5 = r5 + r13
                r14 = r0
                goto L_0x011b
            L_0x011a:
                r14 = r4
            L_0x011b:
                if (r2 == 0) goto L_0x011e
                int r5 = -r5
            L_0x011e:
                java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
                r12.v(r13)
                return r14
            L_0x0126:
                int r12 = ~r14
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.c.l.parseInto(org.joda.time.format.e, java.lang.CharSequence, int):int");
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            String str;
            if (fVar != null) {
                if (i10 != 0 || (str = this.f45320a) == null) {
                    if (i10 >= 0) {
                        appendable.append('+');
                    } else {
                        appendable.append('-');
                        i10 = -i10;
                    }
                    int i11 = i10 / 3600000;
                    i.a(appendable, i11, 2);
                    if (this.f45324e != 1) {
                        int i12 = i10 - (i11 * 3600000);
                        if (i12 != 0 || this.f45323d > 1) {
                            int i13 = i12 / SrvAppDelegateImpl.MILLIS_IN_MINUTE;
                            if (this.f45322c) {
                                appendable.append(':');
                            }
                            i.a(appendable, i13, 2);
                            if (this.f45324e != 2) {
                                int i14 = i12 - (i13 * SrvAppDelegateImpl.MILLIS_IN_MINUTE);
                                if (i14 != 0 || this.f45323d > 2) {
                                    int i15 = i14 / 1000;
                                    if (this.f45322c) {
                                        appendable.append(':');
                                    }
                                    i.a(appendable, i15, 2);
                                    if (this.f45324e != 3) {
                                        int i16 = i14 - (i15 * 1000);
                                        if (i16 != 0 || this.f45323d > 3) {
                                            if (this.f45322c) {
                                                appendable.append('.');
                                            }
                                            i.a(appendable, i16, 3);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                appendable.append(str);
            }
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
        }
    }

    static void P(Appendable appendable, int i10) throws IOException {
        while (true) {
            i10--;
            if (i10 >= 0) {
                appendable.append(65533);
            } else {
                return;
            }
        }
    }

    private void U(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("No parser supplied");
        }
    }

    private void V(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("No printer supplied");
        }
    }

    static boolean W(CharSequence charSequence, int i10, String str) {
        int length = str.length();
        if (charSequence.length() - i10 < length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (charSequence.charAt(i10 + i11) != str.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    static boolean X(CharSequence charSequence, int i10, String str) {
        char upperCase;
        char upperCase2;
        int length = str.length();
        if (charSequence.length() - i10 < length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = charSequence.charAt(i10 + i11);
            char charAt2 = str.charAt(i11);
            if (charAt != charAt2 && (upperCase = Character.toUpperCase(charAt)) != (upperCase2 = Character.toUpperCase(charAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    private Object Y() {
        Object obj = this.f45299b;
        if (obj == null) {
            if (this.f45298a.size() == 2) {
                Object obj2 = this.f45298a.get(0);
                Object obj3 = this.f45298a.get(1);
                if (obj2 == null) {
                    obj = obj3;
                } else if (obj2 == obj3 || obj3 == null) {
                    obj = obj2;
                }
            }
            if (obj == null) {
                obj = new b(this.f45298a);
            }
            this.f45299b = obj;
        }
        return obj;
    }

    private boolean Z(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj instanceof b) {
            return ((b) obj).c();
        }
        return true;
    }

    private boolean a0(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        if (obj instanceof b) {
            return ((b) obj).d();
        }
        return true;
    }

    private c d(Object obj) {
        this.f45299b = null;
        this.f45298a.add(obj);
        this.f45298a.add(obj);
        return this;
    }

    private c e(n nVar, l lVar) {
        this.f45299b = null;
        this.f45298a.add(nVar);
        this.f45298a.add(lVar);
        return this;
    }

    public c A(int i10) {
        return n(org.joda.time.d.O(), i10, 2);
    }

    public c B() {
        return F(org.joda.time.d.O());
    }

    public c C() {
        return H(org.joda.time.d.O());
    }

    public c D(d dVar) {
        U(dVar);
        return e((n) null, new e(new l[]{f.b(dVar), null}));
    }

    public c E(int i10) {
        return n(org.joda.time.d.Q(), i10, 2);
    }

    public c F(org.joda.time.d dVar) {
        if (dVar != null) {
            return d(new i(dVar, true));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public c G(org.joda.time.d dVar, int i10, int i11) {
        if (dVar != null) {
            if (i11 < i10) {
                i11 = i10;
            }
            if (i10 < 0 || i11 <= 0) {
                throw new IllegalArgumentException();
            } else if (i10 <= 1) {
                return d(new n(dVar, i11, true));
            } else {
                return d(new g(dVar, i11, true, i10));
            }
        } else {
            throw new IllegalArgumentException("Field type must not be null");
        }
    }

    public c H(org.joda.time.d dVar) {
        if (dVar != null) {
            return d(new i(dVar, false));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public c I() {
        j jVar = j.INSTANCE;
        return e(jVar, jVar);
    }

    public c J() {
        return e(new k(0, (Map<String, org.joda.time.f>) null), (l) null);
    }

    public c K(String str, String str2, boolean z10, int i10, int i11) {
        return d(new l(str, str2, z10, i10, i11));
    }

    public c L(String str, boolean z10, int i10, int i11) {
        return d(new l(str, str, z10, i10, i11));
    }

    public c M(Map<String, org.joda.time.f> map) {
        k kVar = new k(1, map);
        return e(kVar, kVar);
    }

    public c N(int i10, boolean z10) {
        return d(new m(org.joda.time.d.S(), i10, z10));
    }

    public c O(int i10, boolean z10) {
        return d(new m(org.joda.time.d.U(), i10, z10));
    }

    public c Q(int i10) {
        return n(org.joda.time.d.R(), i10, 2);
    }

    public c R(int i10, int i11) {
        return G(org.joda.time.d.S(), i10, i11);
    }

    public c S(int i10, int i11) {
        return G(org.joda.time.d.U(), i10, i11);
    }

    public c T(int i10, int i11) {
        return n(org.joda.time.d.W(), i10, i11);
    }

    public c a(b bVar) {
        if (bVar != null) {
            return e(bVar.d(), bVar.c());
        }
        throw new IllegalArgumentException("No formatter supplied");
    }

    public c b(d dVar) {
        U(dVar);
        return e((n) null, f.b(dVar));
    }

    public b b0() {
        n nVar;
        Object Y = Y();
        l lVar = null;
        if (a0(Y)) {
            nVar = (n) Y;
        } else {
            nVar = null;
        }
        if (Z(Y)) {
            lVar = (l) Y;
        }
        if (nVar != null || lVar != null) {
            return new b(nVar, lVar);
        }
        throw new UnsupportedOperationException("Both printing and parsing not supported");
    }

    public c c(g gVar, d[] dVarArr) {
        if (gVar != null) {
            V(gVar);
        }
        if (dVarArr != null) {
            int length = dVarArr.length;
            int i10 = 0;
            if (length != 1) {
                l[] lVarArr = new l[length];
                while (i10 < length - 1) {
                    l b10 = f.b(dVarArr[i10]);
                    lVarArr[i10] = b10;
                    if (b10 != null) {
                        i10++;
                    } else {
                        throw new IllegalArgumentException("Incomplete parser array");
                    }
                }
                lVarArr[i10] = f.b(dVarArr[i10]);
                return e(h.a(gVar), new e(lVarArr));
            } else if (dVarArr[0] != null) {
                return e(h.a(gVar), f.b(dVarArr[0]));
            } else {
                throw new IllegalArgumentException("No parser supplied");
            }
        } else {
            throw new IllegalArgumentException("No parsers supplied");
        }
    }

    public d c0() {
        Object Y = Y();
        if (Z(Y)) {
            return m.b((l) Y);
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public c f(int i10, int i11) {
        return G(org.joda.time.d.x(), i10, i11);
    }

    public c g(int i10) {
        return n(org.joda.time.d.y(), i10, 2);
    }

    public c h(int i10) {
        return n(org.joda.time.d.z(), i10, 2);
    }

    public c i(int i10) {
        return n(org.joda.time.d.A(), i10, 2);
    }

    public c j(int i10) {
        return n(org.joda.time.d.B(), i10, 1);
    }

    public c k() {
        return F(org.joda.time.d.B());
    }

    public c l() {
        return H(org.joda.time.d.B());
    }

    public c m(int i10) {
        return n(org.joda.time.d.C(), i10, 3);
    }

    public c n(org.joda.time.d dVar, int i10, int i11) {
        if (dVar != null) {
            if (i11 < i10) {
                i11 = i10;
            }
            if (i10 < 0 || i11 <= 0) {
                throw new IllegalArgumentException();
            } else if (i10 <= 1) {
                return d(new n(dVar, i11, false));
            } else {
                return d(new g(dVar, i11, false, i10));
            }
        } else {
            throw new IllegalArgumentException("Field type must not be null");
        }
    }

    public c o() {
        return H(org.joda.time.d.D());
    }

    public c p(org.joda.time.d dVar, int i10) {
        if (dVar == null) {
            throw new IllegalArgumentException("Field type must not be null");
        } else if (i10 > 0) {
            return d(new C0840c(dVar, i10, false));
        } else {
            throw new IllegalArgumentException("Illegal number of digits: " + i10);
        }
    }

    public c q(org.joda.time.d dVar, int i10, int i11) {
        if (dVar != null) {
            if (i11 < i10) {
                i11 = i10;
            }
            if (i10 >= 0 && i11 > 0) {
                return d(new d(dVar, i10, i11));
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public c r(int i10, int i11) {
        return q(org.joda.time.d.I(), i10, i11);
    }

    public c s(int i10, int i11) {
        return q(org.joda.time.d.M(), i10, i11);
    }

    public c t(int i10, int i11) {
        return q(org.joda.time.d.P(), i10, i11);
    }

    public c u() {
        return H(org.joda.time.d.H());
    }

    public c v(int i10) {
        return n(org.joda.time.d.I(), i10, 2);
    }

    public c w(int i10) {
        return n(org.joda.time.d.J(), i10, 2);
    }

    public c x(char c10) {
        return d(new a(c10));
    }

    public c y(String str) {
        if (str != null) {
            int length = str.length();
            if (length == 0) {
                return this;
            }
            if (length != 1) {
                return d(new h(str));
            }
            return d(new a(str.charAt(0)));
        }
        throw new IllegalArgumentException("Literal must not be null");
    }

    public c z(int i10) {
        return n(org.joda.time.d.N(), i10, 2);
    }

    static class i implements n, l {

        /* renamed from: c  reason: collision with root package name */
        private static Map<Locale, Map<org.joda.time.d, Object[]>> f45315c = new ConcurrentHashMap();

        /* renamed from: a  reason: collision with root package name */
        private final org.joda.time.d f45316a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f45317b;

        i(org.joda.time.d dVar, boolean z10) {
            this.f45316a = dVar;
            this.f45317b = z10;
        }

        private String a(long j10, org.joda.time.a aVar, Locale locale) {
            org.joda.time.c F = this.f45316a.F(aVar);
            if (this.f45317b) {
                return F.e(j10, locale);
            }
            return F.h(j10, locale);
        }

        private String b(u uVar, Locale locale) {
            if (!uVar.j(this.f45316a)) {
                return "�";
            }
            org.joda.time.c F = this.f45316a.F(uVar.getChronology());
            if (this.f45317b) {
                return F.f(uVar, locale);
            }
            return F.i(uVar, locale);
        }

        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        public int estimatePrintedLength() {
            return this.f45317b ? 6 : 20;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            int i11;
            Map map;
            Locale n10 = eVar.n();
            Map map2 = f45315c.get(n10);
            if (map2 == null) {
                map2 = new ConcurrentHashMap();
                f45315c.put(n10, map2);
            }
            Object[] objArr = (Object[]) map2.get(this.f45316a);
            if (objArr == null) {
                map = new ConcurrentHashMap(32);
                n.a A = new org.joda.time.n(0, org.joda.time.f.f45274b).A(this.f45316a);
                int j10 = A.j();
                int h10 = A.h();
                if (h10 - j10 > 32) {
                    return ~i10;
                }
                i11 = A.g(n10);
                while (j10 <= h10) {
                    A.l(j10);
                    String b10 = A.b(n10);
                    Boolean bool = Boolean.TRUE;
                    map.put(b10, bool);
                    map.put(A.b(n10).toLowerCase(n10), bool);
                    map.put(A.b(n10).toUpperCase(n10), bool);
                    map.put(A.c(n10), bool);
                    map.put(A.c(n10).toLowerCase(n10), bool);
                    map.put(A.c(n10).toUpperCase(n10), bool);
                    j10++;
                }
                if ("en".equals(n10.getLanguage()) && this.f45316a == org.joda.time.d.D()) {
                    Boolean bool2 = Boolean.TRUE;
                    map.put("BCE", bool2);
                    map.put("bce", bool2);
                    map.put("CE", bool2);
                    map.put("ce", bool2);
                    i11 = 3;
                }
                map2.put(this.f45316a, new Object[]{map, Integer.valueOf(i11)});
            } else {
                i11 = ((Integer) objArr[1]).intValue();
                map = (Map) objArr[0];
            }
            for (int min = Math.min(charSequence.length(), i11 + i10); min > i10; min--) {
                String charSequence2 = charSequence.subSequence(i10, min).toString();
                if (map.containsKey(charSequence2)) {
                    eVar.t(this.f45316a, charSequence2, n10);
                    return min;
                }
            }
            return ~i10;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            try {
                appendable.append(a(j10, aVar, locale));
            } catch (RuntimeException unused) {
                appendable.append(65533);
            }
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            try {
                appendable.append(b(uVar, locale));
            } catch (RuntimeException unused) {
                appendable.append(65533);
            }
        }
    }

    static class g extends f {

        /* renamed from: d  reason: collision with root package name */
        protected final int f45313d;

        protected g(org.joda.time.d dVar, int i10, boolean z10, int i11) {
            super(dVar, i10, z10);
            this.f45313d = i11;
        }

        public int estimatePrintedLength() {
            return this.f45311b;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            try {
                i.a(appendable, this.f45310a.F(aVar).c(j10), this.f45313d);
            } catch (RuntimeException unused) {
                c.P(appendable, this.f45313d);
            }
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            if (uVar.j(this.f45310a)) {
                try {
                    i.a(appendable, uVar.k(this.f45310a), this.f45313d);
                } catch (RuntimeException unused) {
                    c.P(appendable, this.f45313d);
                }
            } else {
                c.P(appendable, this.f45313d);
            }
        }
    }

    static class n extends f {
        protected n(org.joda.time.d dVar, int i10, boolean z10) {
            super(dVar, i10, z10);
        }

        public int estimatePrintedLength() {
            return this.f45311b;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            try {
                i.c(appendable, this.f45310a.F(aVar).c(j10));
            } catch (RuntimeException unused) {
                appendable.append(65533);
            }
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            if (uVar.j(this.f45310a)) {
                try {
                    i.c(appendable, uVar.k(this.f45310a));
                } catch (RuntimeException unused) {
                    appendable.append(65533);
                }
            } else {
                appendable.append(65533);
            }
        }
    }

    static class m implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final org.joda.time.d f45325a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45326b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f45327c;

        m(org.joda.time.d dVar, int i10, boolean z10) {
            this.f45325a = dVar;
            this.f45326b = i10;
            this.f45327c = z10;
        }

        private int a(long j10, org.joda.time.a aVar) {
            try {
                int c10 = this.f45325a.F(aVar).c(j10);
                if (c10 < 0) {
                    c10 = -c10;
                }
                return c10 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        private int b(u uVar) {
            if (!uVar.j(this.f45325a)) {
                return -1;
            }
            try {
                int k10 = uVar.k(this.f45325a);
                if (k10 < 0) {
                    k10 = -k10;
                }
                return k10 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        public int estimateParsedLength() {
            return this.f45327c ? 4 : 2;
        }

        public int estimatePrintedLength() {
            return 2;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int length = charSequence.length() - i10;
            int i15 = 0;
            if (this.f45327c) {
                int i16 = 0;
                boolean z10 = false;
                boolean z11 = false;
                while (i16 < length) {
                    char charAt = charSequence.charAt(i10 + i16);
                    if (i16 != 0 || (charAt != '-' && charAt != '+')) {
                        if (charAt < '0' || charAt > '9') {
                            break;
                        }
                        i16++;
                    } else {
                        if (charAt == '-') {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            i16++;
                        } else {
                            i10++;
                            length--;
                        }
                        z10 = true;
                    }
                }
                if (i16 == 0) {
                    return ~i10;
                }
                if (z10 || i16 != 2) {
                    if (i16 >= 9) {
                        i13 = i16 + i10;
                        i12 = Integer.parseInt(charSequence.subSequence(i10, i13).toString());
                    } else {
                        if (z11) {
                            i14 = i10 + 1;
                        } else {
                            i14 = i10;
                        }
                        int i17 = i14 + 1;
                        try {
                            int charAt2 = charSequence.charAt(i14) - '0';
                            i13 = i16 + i10;
                            while (i17 < i13) {
                                i17++;
                                charAt2 = (((charAt2 << 3) + (charAt2 << 1)) + charSequence.charAt(i17)) - 48;
                            }
                            if (z11) {
                                i12 = -charAt2;
                            } else {
                                i12 = charAt2;
                            }
                        } catch (StringIndexOutOfBoundsException unused) {
                            return ~i10;
                        }
                    }
                    eVar.s(this.f45325a, i12);
                    return i13;
                }
            } else if (Math.min(2, length) < 2) {
                return ~i10;
            }
            char charAt3 = charSequence.charAt(i10);
            if (charAt3 < '0' || charAt3 > '9') {
                return ~i10;
            }
            int i18 = charAt3 - '0';
            char charAt4 = charSequence.charAt(i10 + 1);
            if (charAt4 < '0' || charAt4 > '9') {
                return ~i10;
            }
            int i19 = (((i18 << 3) + (i18 << 1)) + charAt4) - 48;
            int i20 = this.f45326b;
            if (eVar.o() != null) {
                i20 = eVar.o().intValue();
            }
            int i21 = i20 - 50;
            if (i21 >= 0) {
                i11 = i21 % 100;
            } else {
                i11 = ((i21 + 1) % 100) + 99;
            }
            if (i19 < i11) {
                i15 = 100;
            }
            eVar.s(this.f45325a, i19 + ((i21 + i15) - i11));
            return i10 + 2;
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            int a10 = a(j10, aVar);
            if (a10 < 0) {
                appendable.append(65533);
                appendable.append(65533);
                return;
            }
            i.a(appendable, a10, 2);
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            int b10 = b(uVar);
            if (b10 < 0) {
                appendable.append(65533);
                appendable.append(65533);
                return;
            }
            i.a(appendable, b10, 2);
        }
    }

    static class b implements n, l {

        /* renamed from: a  reason: collision with root package name */
        private final n[] f45301a;

        /* renamed from: b  reason: collision with root package name */
        private final l[] f45302b;

        /* renamed from: c  reason: collision with root package name */
        private final int f45303c;

        /* renamed from: d  reason: collision with root package name */
        private final int f45304d;

        b(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            b(list, arrayList, arrayList2);
            if (arrayList.contains((Object) null) || arrayList.isEmpty()) {
                this.f45301a = null;
                this.f45303c = 0;
            } else {
                int size = arrayList.size();
                this.f45301a = new n[size];
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    n nVar = (n) arrayList.get(i11);
                    i10 += nVar.estimatePrintedLength();
                    this.f45301a[i11] = nVar;
                }
                this.f45303c = i10;
            }
            if (arrayList2.contains((Object) null) || arrayList2.isEmpty()) {
                this.f45302b = null;
                this.f45304d = 0;
                return;
            }
            int size2 = arrayList2.size();
            this.f45302b = new l[size2];
            int i12 = 0;
            for (int i13 = 0; i13 < size2; i13++) {
                l lVar = (l) arrayList2.get(i13);
                i12 += lVar.estimateParsedLength();
                this.f45302b[i13] = lVar;
            }
            this.f45304d = i12;
        }

        private void a(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object add : objArr) {
                    list.add(add);
                }
            }
        }

        private void b(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10 += 2) {
                Object obj = list.get(i10);
                if (obj instanceof b) {
                    a(list2, ((b) obj).f45301a);
                } else {
                    list2.add(obj);
                }
                Object obj2 = list.get(i10 + 1);
                if (obj2 instanceof b) {
                    a(list3, ((b) obj2).f45302b);
                } else {
                    list3.add(obj2);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            return this.f45302b != null;
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return this.f45301a != null;
        }

        public int estimateParsedLength() {
            return this.f45304d;
        }

        public int estimatePrintedLength() {
            return this.f45303c;
        }

        public int parseInto(e eVar, CharSequence charSequence, int i10) {
            l[] lVarArr = this.f45302b;
            if (lVarArr != null) {
                int length = lVarArr.length;
                for (int i11 = 0; i11 < length && i10 >= 0; i11++) {
                    i10 = lVarArr[i11].parseInto(eVar, charSequence, i10);
                }
                return i10;
            }
            throw new UnsupportedOperationException();
        }

        public void printTo(Appendable appendable, long j10, org.joda.time.a aVar, int i10, org.joda.time.f fVar, Locale locale) throws IOException {
            n[] nVarArr = this.f45301a;
            if (nVarArr != null) {
                Locale locale2 = locale == null ? Locale.getDefault() : locale;
                for (n printTo : nVarArr) {
                    printTo.printTo(appendable, j10, aVar, i10, fVar, locale2);
                }
                return;
            }
            throw new UnsupportedOperationException();
        }

        public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
            n[] nVarArr = this.f45301a;
            if (nVarArr != null) {
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                for (n printTo : nVarArr) {
                    printTo.printTo(appendable, uVar, locale);
                }
                return;
            }
            throw new UnsupportedOperationException();
        }
    }
}
