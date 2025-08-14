package com.sumsub.sns.core.common;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\r\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"", "", "", "a", "(Ljava/lang/CharSequence;)[Ljava/lang/String;", "splitMimeTypes", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class g {
    @NotNull
    public static final String[] a(@NotNull CharSequence charSequence) {
        List<String> N0 = s.N0(charSequence, new char[]{',', ';', '|', ':'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(s.u(N0, 10));
        for (String n12 : N0) {
            arrayList.add(s.n1(n12).toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
