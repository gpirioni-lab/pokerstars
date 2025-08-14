package com.plaid.internal;

import com.plaid.internal.xd;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class k9 {
    public static /* synthetic */ String a(Map map, String str, String str2, int i10) {
        return a(map, str, (i10 & 2) != 0 ? "" : null);
    }

    @NotNull
    public static final String a(@NotNull Map<String, String> map, @NotNull String str, @NotNull String str2) {
        String str3 = map.get(str);
        if (str3 != null) {
            return str3;
        }
        xd.a.b(xd.f23627a, Intrinsics.i("Missing field: ", str), false, 2);
        return str2;
    }
}
