package com.google.android.gms.internal.ads;

import android.os.IBinder;

final class zzfor extends zzfpl {
    private IBinder zza;
    private String zzb;
    private int zzc;
    private float zzd;
    private int zze;
    private String zzf;
    private byte zzg;

    zzfor() {
    }

    public final zzfpl zza(String str) {
        this.zzf = str;
        return this;
    }

    public final zzfpl zzb(String str) {
        this.zzb = str;
        return this;
    }

    public final zzfpl zzc(int i10) {
        this.zzg = (byte) (this.zzg | 8);
        return this;
    }

    public final zzfpl zzd(int i10) {
        this.zzc = i10;
        this.zzg = (byte) (this.zzg | 2);
        return this;
    }

    public final zzfpl zze(float f10) {
        this.zzd = f10;
        this.zzg = (byte) (this.zzg | 4);
        return this;
    }

    public final zzfpl zzf(boolean z10) {
        this.zzg = (byte) (this.zzg | 1);
        return this;
    }

    public final zzfpl zzg(IBinder iBinder) {
        if (iBinder != null) {
            this.zza = iBinder;
            return this;
        }
        throw new NullPointerException("Null windowToken");
    }

    public final zzfpl zzh(int i10) {
        this.zze = i10;
        this.zzg = (byte) (this.zzg | 16);
        return this;
    }

    public final zzfpm zzi() {
        IBinder iBinder;
        if (this.zzg == 31 && (iBinder = this.zza) != null) {
            return new zzfot(iBinder, false, this.zzb, this.zzc, this.zzd, 0, (String) null, this.zze, this.zzf, (zzfos) null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" windowToken");
        }
        if ((this.zzg & 1) == 0) {
            sb2.append(" stableSessionToken");
        }
        if ((this.zzg & 2) == 0) {
            sb2.append(" layoutGravity");
        }
        if ((this.zzg & 4) == 0) {
            sb2.append(" layoutVerticalMargin");
        }
        if ((this.zzg & 8) == 0) {
            sb2.append(" displayMode");
        }
        if ((this.zzg & 16) == 0) {
            sb2.append(" windowWidthPx");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
