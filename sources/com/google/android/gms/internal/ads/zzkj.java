package com.google.android.gms.internal.ads;

public final class zzkj {
    public zzlg zza;
    public int zzb;
    public boolean zzc;
    public int zzd;
    public boolean zze;
    public int zzf;
    /* access modifiers changed from: private */
    public boolean zzg;

    public zzkj(zzlg zzlg) {
        this.zza = zzlg;
    }

    public final void zza(int i10) {
        boolean z10 = true;
        if (true != (this.zzg | i10)) {
            z10 = false;
        }
        this.zzg = z10;
        this.zzb += i10;
    }

    public final void zzb(int i10) {
        this.zzg = true;
        this.zze = true;
        this.zzf = i10;
    }

    public final void zzc(zzlg zzlg) {
        this.zzg |= this.zza != zzlg;
        this.zza = zzlg;
    }

    public final void zzd(int i10) {
        boolean z10 = true;
        if (!this.zzc || this.zzd == 5) {
            this.zzg = true;
            this.zzc = true;
            this.zzd = i10;
            return;
        }
        if (i10 != 5) {
            z10 = false;
        }
        zzdy.zzd(z10);
    }
}
