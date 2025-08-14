package com.sumsub.sns.core.common;

import java.net.URL;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0004"}, d2 = {"", "", "b", "c", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class d0 {
    public static final boolean b(String str) {
        return str != null && str.length() >= 5;
    }

    public static final boolean c(@NotNull String str) {
        try {
            new URL(str).toURI();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
