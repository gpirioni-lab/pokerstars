package com.sumsub.sns.core.common;

import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0012\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000\u001a\"\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003¨\u0006\b"}, d2 = {"", "key", "b", "", "mode", "iv", "a", "size", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class j {
    @NotNull
    public static final byte[] a(@NotNull byte[] bArr, int i10, @NotNull byte[] bArr2, @NotNull byte[] bArr3) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(bArr2, 16), "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(i10, secretKeySpec, new IvParameterSpec(bArr3));
        return instance.doFinal(bArr);
    }

    @NotNull
    public static final byte[] b(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        byte[] a10 = a(16);
        return l.o(a10, a(bArr, 1, bArr2, a10));
    }

    @NotNull
    public static final byte[] a(int i10) {
        byte[] bArr = new byte[i10];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }
}
