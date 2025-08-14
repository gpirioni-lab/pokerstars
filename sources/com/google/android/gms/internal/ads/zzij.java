package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzij implements zzkp {
    private final zzlu zza;
    private final zzii zzb;
    @Nullable
    private zzln zzc;
    @Nullable
    private zzkp zzd;
    private boolean zze = true;
    private boolean zzf;

    public zzij(zzii zzii, zzdz zzdz) {
        this.zzb = zzii;
        this.zza = new zzlu(zzdz);
    }

    public final long zza() {
        throw null;
    }

    public final long zzb(boolean z10) {
        zzln zzln = this.zzc;
        if (zzln == null || zzln.zzS() || (!this.zzc.zzT() && (z10 || this.zzc.zzM()))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zzd();
            }
        } else {
            zzkp zzkp = this.zzd;
            zzkp.getClass();
            long zza2 = zzkp.zza();
            if (this.zze) {
                if (zza2 < this.zza.zza()) {
                    this.zza.zze();
                } else {
                    this.zze = false;
                    if (this.zzf) {
                        this.zza.zzd();
                    }
                }
            }
            this.zza.zzb(zza2);
            zzch zzc2 = zzkp.zzc();
            if (!zzc2.equals(this.zza.zzc())) {
                this.zza.zzg(zzc2);
                this.zzb.zza(zzc2);
            }
        }
        if (this.zze) {
            return this.zza.zza();
        }
        zzkp zzkp2 = this.zzd;
        zzkp2.getClass();
        return zzkp2.zza();
    }

    public final zzch zzc() {
        zzkp zzkp = this.zzd;
        return zzkp != null ? zzkp.zzc() : this.zza.zzc();
    }

    public final void zzd(zzln zzln) {
        if (zzln == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    public final void zze(zzln zzln) throws zzil {
        zzkp zzkp;
        zzkp zzk = zzln.zzk();
        if (zzk != null && zzk != (zzkp = this.zzd)) {
            if (zzkp == null) {
                this.zzd = zzk;
                this.zzc = zzln;
                zzk.zzg(this.zza.zzc());
                return;
            }
            throw zzil.zzd(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void zzf(long j10) {
        this.zza.zzb(j10);
    }

    public final void zzg(zzch zzch) {
        zzkp zzkp = this.zzd;
        if (zzkp != null) {
            zzkp.zzg(zzch);
            zzch = this.zzd.zzc();
        }
        this.zza.zzg(zzch);
    }

    public final void zzh() {
        this.zzf = true;
        this.zza.zzd();
    }

    public final void zzi() {
        this.zzf = false;
        this.zza.zze();
    }
}
