package com.sumsub.log;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"", "", "a", "(Ljava/lang/Object;)Ljava/lang/String;", "TAG", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class c {
    @NotNull
    public static final String a(@NotNull Object obj) {
        if (!obj.getClass().isAnonymousClass()) {
            String simpleName = obj.getClass().getSimpleName();
            if (simpleName.length() <= 23) {
                return simpleName;
            }
            return simpleName.substring(0, 23);
        }
        String name = obj.getClass().getName();
        if (name.length() <= 23) {
            return name;
        }
        return name.substring(name.length() - 23, name.length());
    }
}
