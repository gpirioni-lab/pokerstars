package kotlin.text;

import com.google.android.exoplayer2.C;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

class q extends p {
    @NotNull
    public static final Void p(@NotNull String str) {
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    public static Integer q(@NotNull String str) {
        return r(str, 10);
    }

    public static final Integer r(@NotNull String str, int i10) {
        boolean z10;
        int i11;
        int unused = CharsKt__CharJVMKt.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str.charAt(0);
        int b10 = Intrinsics.b(charAt, 48);
        int i13 = C.RATE_UNSET_INT;
        int i14 = 1;
        if (b10 >= 0) {
            z10 = false;
            i14 = 0;
        } else if (length == 1) {
            return null;
        } else {
            if (charAt == '-') {
                i13 = Integer.MIN_VALUE;
                z10 = true;
            } else if (charAt != '+') {
                return null;
            } else {
                z10 = false;
            }
        }
        int i15 = -59652323;
        while (i14 < length) {
            int a10 = CharsKt__CharJVMKt.a(str.charAt(i14), i10);
            if (a10 < 0) {
                return null;
            }
            if ((i12 < i15 && (i15 != -59652323 || i12 < (i15 = i13 / i10))) || (i11 = i12 * i10) < i13 + a10) {
                return null;
            }
            i12 = i11 - a10;
            i14++;
        }
        if (z10) {
            return Integer.valueOf(i12);
        }
        return Integer.valueOf(-i12);
    }

    public static Long s(@NotNull String str) {
        return t(str, 10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Long t(@org.jetbrains.annotations.NotNull java.lang.String r18, int r19) {
        /*
            r0 = r18
            r1 = r19
            int unused = kotlin.text.CharsKt__CharJVMKt.checkRadix(r19)
            int r2 = r18.length()
            r3 = 0
            if (r2 != 0) goto L_0x000f
            return r3
        L_0x000f:
            r4 = 0
            char r5 = r0.charAt(r4)
            r6 = 48
            int r6 = kotlin.jvm.internal.Intrinsics.b(r5, r6)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 1
            if (r6 >= 0) goto L_0x0034
            if (r2 != r9) goto L_0x0025
            return r3
        L_0x0025:
            r6 = 45
            if (r5 != r6) goto L_0x002d
            r7 = -9223372036854775808
            r4 = 1
            goto L_0x0035
        L_0x002d:
            r6 = 43
            if (r5 != r6) goto L_0x0033
            r4 = 1
            goto L_0x0034
        L_0x0033:
            return r3
        L_0x0034:
            r9 = 0
        L_0x0035:
            r5 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r10 = 0
            r12 = r5
        L_0x003d:
            if (r4 >= r2) goto L_0x006e
            char r14 = r0.charAt(r4)
            int r14 = kotlin.text.CharsKt__CharJVMKt.a(r14, r1)
            if (r14 >= 0) goto L_0x004a
            return r3
        L_0x004a:
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 >= 0) goto L_0x005a
            int r15 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r15 != 0) goto L_0x0059
            long r12 = (long) r1
            long r12 = r7 / r12
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 >= 0) goto L_0x005a
        L_0x0059:
            return r3
        L_0x005a:
            long r5 = (long) r1
            long r10 = r10 * r5
            long r5 = (long) r14
            long r16 = r7 + r5
            int r14 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r14 >= 0) goto L_0x0065
            return r3
        L_0x0065:
            long r10 = r10 - r5
            int r4 = r4 + 1
            r5 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            goto L_0x003d
        L_0x006e:
            if (r9 == 0) goto L_0x0075
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            goto L_0x007a
        L_0x0075:
            long r0 = -r10
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L_0x007a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.q.t(java.lang.String, int):java.lang.Long");
    }
}
