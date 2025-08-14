package com.pokerstars.mf;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ImageSpan;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.C;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.Cashier;
import com.pokerstars.mpsrv.PYRCurrency;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.remotedata.RemoteData;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import ld.f0;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.y;
import tf.q;
import we.p1;

public final class f1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f1 f31151a = new f1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Long, String> f31152b = n0.l(y.a(Long.valueOf(C.NANOS_PER_SECOND), "B"), y.a(1000000L, mpsrvConstants.PYRGenderMale), y.a(1000L, "K"));

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f31153a;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|31) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.pokerstars.mf.e1[] r0 = com.pokerstars.mf.e1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.ALL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.PLAY     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.FPP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.USD     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.EUR     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.CAD     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.GBP     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.DKK     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.INR     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.BGN     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.RON     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.BRL     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.SEK     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                com.pokerstars.mf.e1 r1 = com.pokerstars.mf.e1.CZK     // Catch:{ NoSuchFieldError -> 0x008c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008c }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008c }
            L_0x008c:
                f31153a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.f1.a.<clinit>():void");
        }
    }

    private f1() {
    }

    private final CharSequence b(SpannableString spannableString, boolean z10) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(spannableString);
        spannableStringBuilder.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        if (z10) {
            spannableStringBuilder.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            spannableStringBuilder.setSpan(new ImageSpan(f0.y0(), k1.pkr_ic_stars_coin, 1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        } else {
            spannableStringBuilder.append(z2.r("TXTCLI_StarsCoin", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        return spannableStringBuilder;
    }

    private final CharSequence c(e1 e1Var, String str, Set<? extends CharacterStyle> set, Set<? extends CharacterStyle> set2) {
        int i10;
        int i11;
        Collection<String> values = f31152b.values();
        boolean z10 = true;
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator<T> it = values.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!(!r.A(str, (String) it.next(), false, 2, (Object) null))) {
                        z10 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z10) {
            i10 = s.k0(str, e1Var.getDecimalSeparator(), 0, false, 6, (Object) null);
        } else {
            i10 = -1;
        }
        if (set == null && (set2 == null || i10 < 0)) {
            return str;
        }
        int length = str.length();
        SpannableString spannableString = new SpannableString(str);
        if (set != null) {
            if (i10 >= 0) {
                i11 = i10;
            } else {
                i11 = length;
            }
            p1.e(set, spannableString, 0, i11);
        }
        if (set2 != null && i10 >= 0) {
            p1.e(set2, spannableString, i10, length);
        }
        return spannableString;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.text.NumberFormat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.text.DecimalFormat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.text.NumberFormat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.text.DecimalFormat} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String d(long r15, com.pokerstars.mf.e1 r17, int r18, boolean r19, double r20, tf.q r22) {
        /*
            r14 = this;
            r0 = r15
            r2 = r18
            r3 = r20
            r5 = r22
            r6 = 0
            r7 = 1
            r8 = 0
            if (r19 == 0) goto L_0x0079
            java.lang.String r2 = r17.getDecimalSymbol()
            if (r2 == 0) goto L_0x003e
            r9 = 0
            int r11 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r11 != 0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r7 = 0
        L_0x001a:
            if (r7 != 0) goto L_0x003e
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r9 = java.lang.Math.abs(r20)
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 <= 0) goto L_0x003e
            boolean r7 = r22.j()
            if (r7 == 0) goto L_0x002d
            goto L_0x003e
        L_0x002d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            goto L_0x00ed
        L_0x003e:
            java.lang.String r0 = r17.getSymbol()
            java.text.NumberFormat r1 = java.text.NumberFormat.getInstance()
            boolean r2 = r1 instanceof java.text.DecimalFormat
            if (r2 == 0) goto L_0x004d
            r6 = r1
            java.text.DecimalFormat r6 = (java.text.DecimalFormat) r6
        L_0x004d:
            if (r6 == 0) goto L_0x0066
            java.text.DecimalFormatSymbols r2 = r6.getDecimalFormatSymbols()
            if (r2 == 0) goto L_0x0066
            char r7 = r17.getGroupingSeparator()
            r2.setGroupingSeparator(r7)
            char r7 = r17.getDecimalSeparator()
            r2.setDecimalSeparator(r7)
            r6.setDecimalFormatSymbols(r2)
        L_0x0066:
            int r2 = r17.getPow()
            r1.setMinimumFractionDigits(r2)
            kotlin.Unit r2 = kotlin.Unit.f39065a
            java.lang.String r1 = r1.format(r3)
            java.lang.String r0 = r5.e(r0, r1)
            goto L_0x00ed
        L_0x0079:
            if (r2 == 0) goto L_0x00c2
            r9 = 3
            if (r2 != r9) goto L_0x0095
            r10 = 0
            if (r19 == 0) goto L_0x008a
            r12 = 1000(0x3e8, float:1.401E-42)
            long r12 = (long) r12
            long r0 = r0 % r12
            int r12 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r12 == 0) goto L_0x0095
        L_0x008a:
            if (r19 != 0) goto L_0x00c2
            long r0 = (long) r3
            r12 = 10
            long r12 = (long) r12
            long r0 = r0 % r12
            int r12 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r12 != 0) goto L_0x00c2
        L_0x0095:
            if (r2 == r9) goto L_0x0099
            r0 = 1
            goto L_0x009a
        L_0x0099:
            r0 = 0
        L_0x009a:
            r1 = 2
            if (r2 == r1) goto L_0x00a1
            if (r2 != r9) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r7 = 0
        L_0x00a1:
            java.lang.String r1 = r17.getSymbol()
            long r2 = (long) r3
            char r4 = r17.getGroupingSeparator()
            char r6 = r17.getDecimalSeparator()
            r15 = r14
            r16 = r2
            r18 = r4
            r19 = r6
            r20 = r7
            r21 = r0
            java.lang.String r0 = r15.a(r16, r18, r19, r20, r21)
            java.lang.String r0 = r5.e(r1, r0)
            goto L_0x00ed
        L_0x00c2:
            java.lang.String r0 = r17.getSymbol()
            java.text.NumberFormat r1 = java.text.NumberFormat.getInstance()
            boolean r2 = r1 instanceof java.text.DecimalFormat
            if (r2 == 0) goto L_0x00d1
            r6 = r1
            java.text.DecimalFormat r6 = (java.text.DecimalFormat) r6
        L_0x00d1:
            if (r6 == 0) goto L_0x00e3
            java.text.DecimalFormatSymbols r2 = r6.getDecimalFormatSymbols()
            if (r2 == 0) goto L_0x00e3
            char r7 = r17.getGroupingSeparator()
            r2.setGroupingSeparator(r7)
            r6.setDecimalFormatSymbols(r2)
        L_0x00e3:
            kotlin.Unit r2 = kotlin.Unit.f39065a
            java.lang.String r1 = r1.format(r3)
            java.lang.String r0 = r5.e(r0, r1)
        L_0x00ed:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.f1.d(long, com.pokerstars.mf.e1, int, boolean, double, tf.q):java.lang.String");
    }

    @NotNull
    public static final CharSequence f(@NotNull BalanceInfo balanceInfo, boolean z10) {
        return h(balanceInfo, z10, (Set) null, (Set) null, 0, 28, (Object) null);
    }

    @NotNull
    public static final CharSequence g(@NotNull BalanceInfo balanceInfo, boolean z10, Set<? extends CharacterStyle> set, Set<? extends CharacterStyle> set2, int i10) {
        long j10;
        e1 e1Var;
        if (z10) {
            j10 = balanceInfo.getRealMoneyBalance();
        } else {
            j10 = balanceInfo.getPlayMoneyBalance();
        }
        long j11 = j10;
        if (z10) {
            e1Var = e1.Companion.a(balanceInfo.getDefaultCurrency());
        } else {
            e1Var = e1.PLAY;
        }
        e1 e1Var2 = e1Var;
        if (set == null && set2 == null) {
            return l(j11, e1Var2, z10 ? 1 : 0, i10, (q) null, false, 48, (Object) null);
        }
        return k(f31151a, j11, e1Var2, z10 ? 1 : 0, i10, set, set2, (q) null, false, 192, (Object) null);
    }

    public static /* synthetic */ CharSequence h(BalanceInfo balanceInfo, boolean z10, Set set, Set set2, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            set = null;
        }
        if ((i11 & 8) != 0) {
            set2 = null;
        }
        if ((i11 & 16) != 0) {
            i10 = 0;
        }
        return g(balanceInfo, z10, set, set2, i10);
    }

    @NotNull
    public static final String j(long j10, @NotNull e1 e1Var, int i10, int i11, @NotNull q qVar, boolean z10) {
        return f31151a.i(j10, e1Var, i10, i11, (Set<? extends CharacterStyle>) null, (Set<? extends CharacterStyle>) null, qVar, z10).toString();
    }

    public static /* synthetic */ CharSequence k(f1 f1Var, long j10, e1 e1Var, int i10, int i11, Set set, Set set2, q qVar, boolean z10, int i12, Object obj) {
        q qVar2;
        boolean z11;
        int i13 = i12;
        if ((i13 & 64) != 0) {
            qVar2 = q.f39874p0.c();
        } else {
            qVar2 = qVar;
        }
        if ((i13 & 128) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        return f1Var.i(j10, e1Var, i10, i11, set, set2, qVar2, z11);
    }

    public static /* synthetic */ String l(long j10, e1 e1Var, int i10, int i11, q qVar, boolean z10, int i12, Object obj) {
        return j(j10, e1Var, i10, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? q.f39874p0.c() : qVar, (i12 & 32) != 0 ? false : z10);
    }

    private static final int m(long j10, long j11) {
        if (j11 != 0) {
            return (String.valueOf(j10).length() - String.valueOf(Math.abs(j11)).length()) - 1;
        }
        return 0;
    }

    public static /* synthetic */ CharSequence p(f1 f1Var, long j10, Set set, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = null;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return f1Var.o(j10, set, z10);
    }

    @NotNull
    @VisibleForTesting
    public final String a(long j10, char c10, char c11, boolean z10, boolean z11) {
        long j11;
        String str;
        long j12;
        long j13 = j10;
        long j14 = 1000;
        if (z10) {
            j11 = 1000;
        } else {
            j11 = 10000;
        }
        StringBuilder sb2 = new StringBuilder();
        if (j11 <= Math.abs(j10)) {
            Iterator<Map.Entry<Long, String>> it = f31152b.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = "";
                    break;
                }
                Map.Entry next = it.next();
                long longValue = ((Number) next.getKey()).longValue();
                str = (String) next.getValue();
                if (longValue <= Math.abs(j10)) {
                    j14 = longValue;
                    break;
                }
            }
            int i10 = 0;
            if (!z11) {
                j12 = j13 % j14;
                i10 = m(j14, j12);
                while (j12 > 0) {
                    long j15 = (long) 10;
                    if (j12 % j15 != 0) {
                        break;
                    }
                    j12 /= j15;
                }
            } else if (Math.abs(j10) < RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) {
                j12 = (j13 % j14) / (j14 / ((long) 100));
                i10 = m(j14 / ((long) 10), j12);
            } else {
                j12 = (j13 % j14) / (j14 / ((long) 10));
            }
            long j16 = j13 / j14;
            sb2.append(j16);
            if (0 != j12 && (j16 < 100 || !z11)) {
                sb2.append(c11);
                if (i10 > 0) {
                    sb2.append(r.H(SessionDescription.SUPPORTED_SDP_VERSION, i10));
                }
                sb2.append(Math.abs(j12));
            }
            sb2.append(str);
        } else if (1000 <= Math.abs(j10)) {
            long abs = Math.abs(j13 % 1000);
            sb2.append(j13 / 1000);
            sb2.append(c10);
            sb2.append(s.v0(String.valueOf(abs), 3, '0'));
        } else {
            sb2.append(j13);
        }
        return sb2.toString();
    }

    public final Long e(long j10, @NotNull e1 e1Var, @NotNull e1 e1Var2) {
        PYRCurrency n10 = n(e1Var);
        PYRCurrency n11 = n(e1Var2);
        if (n10 == null || n11 == null || n10 == n11) {
            return null;
        }
        return Long.valueOf(Cashier.convertMoney(j10, n10, n11));
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.CharSequence i(long r18, @org.jetbrains.annotations.NotNull com.pokerstars.mf.e1 r20, int r21, int r22, java.util.Set<? extends android.text.style.CharacterStyle> r23, java.util.Set<? extends android.text.style.CharacterStyle> r24, @org.jetbrains.annotations.NotNull tf.q r25, boolean r26) {
        /*
            r17 = this;
            r10 = r17
            r11 = r18
            r9 = r20
            r13 = r21
            r14 = 1
            r15 = 0
            if (r13 == 0) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            r1 = 4621819117588971520(0x4024000000000000, double:10.0)
            int r3 = r20.getPow()
            double r3 = (double) r3
            double r1 = java.lang.Math.pow(r1, r3)
            int r1 = (int) r1
            double r1 = (double) r1
            if (r0 == 0) goto L_0x0022
            double r3 = (double) r11
            double r3 = r3 / r1
            r6 = r3
            goto L_0x0027
        L_0x0022:
            long r1 = (long) r1
            long r1 = r11 / r1
            double r1 = (double) r1
            r6 = r1
        L_0x0027:
            r8 = 2
            if (r13 != r8) goto L_0x003a
            double r1 = (double) r14
            double r1 = r6 % r1
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0035
            r1 = 1
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            if (r1 == 0) goto L_0x003a
            r5 = 0
            goto L_0x003b
        L_0x003a:
            r5 = r0
        L_0x003b:
            r0 = r17
            r1 = r18
            r3 = r20
            r4 = r22
            r14 = 2
            r8 = r25
            java.lang.String r0 = r0.d(r1, r3, r4, r5, r6, r8)
            r6 = r23
            r7 = r24
            java.lang.CharSequence r16 = r10.c(r9, r0, r6, r7)
            if (r26 == 0) goto L_0x0088
            com.pokerstars.mf.e1 r3 = r25.s()
            if (r3 == 0) goto L_0x0088
            java.lang.Long r0 = r10.e(r11, r9, r3)
            if (r0 == 0) goto L_0x0088
            long r1 = r0.longValue()
            r9 = 0
            r0 = r17
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            java.lang.CharSequence r0 = r0.i(r1, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r1 = new java.lang.Object[r14]
            r1[r15] = r16
            r2 = 1
            r1[r2] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r14)
            java.lang.String r1 = "%s (%s)"
            java.lang.String r16 = java.lang.String.format(r1, r0)
        L_0x0088:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.f1.i(long, com.pokerstars.mf.e1, int, int, java.util.Set, java.util.Set, tf.q, boolean):java.lang.CharSequence");
    }

    public final PYRCurrency n(@NotNull e1 e1Var) {
        switch (a.f31153a[e1Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return null;
            case 4:
                return PYRCurrency.PYRCUR_USD;
            case 5:
                return PYRCurrency.PYRCUR_EUR;
            case 6:
                return PYRCurrency.PYRCUR_CAD;
            case 7:
                return PYRCurrency.PYRCUR_GBP;
            case 8:
                return PYRCurrency.PYRCUR_DKK;
            case 9:
                return PYRCurrency.PYRCUR_INR;
            case 10:
                return PYRCurrency.PYRCUR_BGN;
            case 11:
                return PYRCurrency.PYRCUR_RON;
            case 12:
                return PYRCurrency.PYRCUR_BRL;
            case 13:
                return PYRCurrency.PYRCUR_SEK;
            case 14:
                return PYRCurrency.PYRCUR_CZK;
            default:
                throw new r();
        }
    }

    @NotNull
    public final CharSequence o(long j10, Set<? extends CharacterStyle> set, boolean z10) {
        SpannableString spannableString;
        String format = NumberFormat.getInstance().format(j10);
        if (set != null) {
            spannableString = p1.d(format, set);
        } else {
            spannableString = new SpannableString(format);
        }
        return b(spannableString, z10);
    }
}
