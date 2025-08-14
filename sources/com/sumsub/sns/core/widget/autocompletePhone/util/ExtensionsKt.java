package com.sumsub.sns.core.widget.autocompletePhone.util;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u0002H\u00050\u0006H\u0000\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0007"}, d2 = {"isPhoneDigitCountValid", "", "", "(Ljava/lang/String;)Z", "toRawString", "T", "", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ExtensionsKt {
    public static final boolean isPhoneDigitCountValid(@NotNull String str) {
        boolean z10;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i10);
            if (charAt != '#' && !Character.isDigit(charAt)) {
                z11 = false;
            }
            if (z11) {
                i11++;
            }
            i10++;
        }
        if (7 > i11 || i11 >= 16) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return false;
    }

    @NotNull
    public static final <T> String toRawString(@NotNull Collection<? extends T> collection) {
        return z.r0(collection, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
