package com.google.android.gms.internal.ads;

final class zzfou extends zzfpn {
    private int zza;
    private String zzb;
    private byte zzc;

    zzfou() {
    }

    public final zzfpn zza(String str) {
        this.zzb = str;
        return this;
    }

    public final zzfpn zzb(int i10) {
        this.zza = i10;
        this.zzc = 1;
        return this;
    }

    public final zzfpo zzc() {
        if (this.zzc == 1) {
            return new zzfow(this.zza, this.zzb, (zzfov) null);
        }
        throw new IllegalStateException("Missing required properties: statusCode");
    }
}
