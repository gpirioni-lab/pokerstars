package com.sumsub.sns.core.common;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"", "", "a", "", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class v0 {
    @NotNull
    public static final byte[] a(@NotNull String str) {
        if (str.length() % 2 == 0) {
            List<String> r12 = u.r1(str, 2);
            ArrayList arrayList = new ArrayList(s.u(r12, 10));
            for (String parseInt : r12) {
                arrayList.add(Byte.valueOf((byte) Integer.parseInt(parseInt, CharsKt__CharJVMKt.checkRadix(16))));
            }
            return z.P0(arrayList);
        }
        throw new IllegalStateException("Must have an even length".toString());
    }

    @NotNull
    public static final String a(@NotNull List<String> list) {
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(list.get(0).toLowerCase(Locale.ROOT));
        Iterator it = m.r(1, list.size()).iterator();
        while (it.hasNext()) {
            int nextInt = ((h0) it).nextInt();
            String valueOf = String.valueOf(list.get(nextInt).charAt(0));
            Locale locale = Locale.ROOT;
            sb2.append(valueOf.toUpperCase(locale));
            sb2.append(list.get(nextInt).substring(1).toLowerCase(locale));
        }
        return sb2.toString();
    }
}
