package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import androidx.annotation.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@VisibleForTesting
final class zzavi {
    @VisibleForTesting
    ByteArrayOutputStream zza = new ByteArrayOutputStream(4096);
    @VisibleForTesting
    Base64OutputStream zzb = new Base64OutputStream(this.zza, 10);

    public final String toString() {
        try {
            this.zzb.close();
        } catch (IOException e10) {
            zzcaa.zzh("HashManager: Unable to convert to Base64.", e10);
        }
        try {
            this.zza.close();
            return this.zza.toString();
        } catch (IOException e11) {
            zzcaa.zzh("HashManager: Unable to convert to Base64.", e11);
            return "";
        } finally {
            this.zza = null;
            this.zzb = null;
        }
    }
}
