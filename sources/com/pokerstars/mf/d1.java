package com.pokerstars.mf;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.UserInfo;
import ff.a;
import gf.e;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;

public final class d1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d1 f31121a = new d1();

    /* renamed from: b  reason: collision with root package name */
    private static int f31122b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final HashSet<String> f31123c = new HashSet<>();

    private d1() {
    }

    public static final void a() {
        e b10 = f31121a.b();
        if (b10 != null) {
            b10.c();
        }
    }

    public static final void c(@NotNull String str) {
        e b10 = f31121a.b();
        if (b10 != null) {
            b10.log(str);
        }
    }

    public static final void d(@NotNull String str) {
        e b10 = f31121a.b();
        if (b10 != null) {
            s0 s0Var = s0.f39155a;
            b10.log(String.format("INFO:  GAI -   Screen - evScreenName:%s", Arrays.copyOf(new Object[]{str}, 1)));
        }
    }

    public static final void e(@NotNull String str, @NotNull String str2) {
        e b10 = f31121a.b();
        if (b10 != null) {
            b10.d(str, str2);
        }
    }

    public static final void f(Throwable th2) {
        g(th2, (String) null);
    }

    public static final void g(Throwable th2, String str) {
        e b10 = f31121a.b();
        if (b10 != null) {
            if (str != null) {
                b10.log(str);
            }
            if (th2 != null) {
                String str2 = th2.getClass().getName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + th2.getMessage();
                HashSet<String> hashSet = f31123c;
                if (!hashSet.contains(str2)) {
                    hashSet.add(str2);
                    b10.b(th2);
                    int i10 = f31122b + 1;
                    f31122b = i10;
                    e("lastLoggedException" + (i10 % 4), f31122b + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2);
                    e("GPS availability status", u6.d());
                }
            }
        }
    }

    public static final void h() {
        e b10 = f31121a.b();
        if (b10 != null) {
            b10.e();
        }
    }

    public static final void i(@NotNull UserInfo userInfo) {
        e b10 = f31121a.b();
        if (b10 != null) {
            b10.a(userInfo.getWebId());
        }
    }

    public final e b() {
        return a.f38392a.a().e();
    }
}
