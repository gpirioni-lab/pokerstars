package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

public final class zzabf {
    public static int zza(zzabc zzabc, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int zzb = zzabc.zzb(bArr, i10 + i12, i11 - i12);
            if (zzb == -1) {
                break;
            }
            i12 += zzb;
        }
        return i12;
    }

    public static void zzb(boolean z10, @Nullable String str) throws zzcd {
        if (!z10) {
            throw zzcd.zza(str, (Throwable) null);
        }
    }

    public static boolean zzc(zzabc zzabc, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return zzabc.zzm(bArr, 0, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static boolean zzd(zzabc zzabc, byte[] bArr, int i10, int i11) throws IOException {
        try {
            ((zzaar) zzabc).zzn(bArr, i10, i11, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzabc zzabc, int i10) throws IOException {
        try {
            ((zzaar) zzabc).zzo(i10, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
