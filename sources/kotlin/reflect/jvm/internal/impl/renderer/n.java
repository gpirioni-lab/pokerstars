package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nm.d;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class n {
    @NotNull
    public static final String a(@NotNull d dVar) {
        return c(dVar.h());
    }

    @NotNull
    public static final String b(@NotNull f fVar) {
        if (!e(fVar)) {
            return fVar.c();
        }
        StringBuilder sb2 = new StringBuilder();
        String c10 = fVar.c();
        sb2.append('`' + c10);
        sb2.append('`');
        return sb2.toString();
    }

    @NotNull
    public static final String c(@NotNull List<f> list) {
        StringBuilder sb2 = new StringBuilder();
        for (f next : list) {
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(b(next));
        }
        return sb2.toString();
    }

    public static final String d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        if (r.R(str, str2, false, 2, (Object) null) && r.R(str3, str4, false, 2, (Object) null)) {
            String substring = str.substring(str2.length());
            String substring2 = str3.substring(str4.length());
            String str6 = str5 + substring;
            if (Intrinsics.a(substring, substring2)) {
                return str6;
            }
            if (f(substring, substring2)) {
                return str6 + '!';
            }
        }
        return null;
    }

    private static final boolean e(f fVar) {
        boolean z10;
        boolean z11;
        String c10 = fVar.c();
        if (!i.f42860a.contains(c10)) {
            int i10 = 0;
            while (true) {
                if (i10 >= c10.length()) {
                    z10 = false;
                    break;
                }
                char charAt = c10.charAt(i10);
                if (Character.isLetterOrDigit(charAt) || charAt == '_') {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            if (z10) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0032, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(r6 + '?', r7) == false) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean f(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            java.lang.String r1 = "?"
            java.lang.String r2 = ""
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r7
            java.lang.String r0 = kotlin.text.r.L(r0, r1, r2, r3, r4, r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r6, r0)
            r1 = 0
            if (r0 != 0) goto L_0x0050
            r0 = 2
            r2 = 0
            java.lang.String r3 = "?"
            boolean r0 = kotlin.text.r.A(r7, r3, r1, r0, r2)
            if (r0 == 0) goto L_0x0034
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            r2 = 63
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r7)
            if (r0 != 0) goto L_0x0050
        L_0x0034:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r2 = 40
            r0.append(r2)
            r0.append(r6)
            java.lang.String r6 = ")?"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r6 == 0) goto L_0x0051
        L_0x0050:
            r1 = 1
        L_0x0051:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.n.f(java.lang.String, java.lang.String):boolean");
    }
}
