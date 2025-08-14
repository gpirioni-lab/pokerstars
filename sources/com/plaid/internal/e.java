package com.plaid.internal;

import android.util.Base64;
import org.jetbrains.annotations.NotNull;

public final class e implements h {
    public byte[] a(@NotNull String str, int i10) {
        return Base64.decode(str, i10);
    }

    public String a(@NotNull byte[] bArr, int i10) {
        return Base64.encodeToString(bArr, i10);
    }
}
