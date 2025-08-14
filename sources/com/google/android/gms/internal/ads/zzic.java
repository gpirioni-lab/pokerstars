package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

public abstract class zzic implements zzln, zzlp {
    private final Object zza = new Object();
    private final int zzb;
    private final zzkn zzc;
    @Nullable
    private zzlq zzd;
    private int zze;
    private zzoh zzf;
    private zzdz zzg;
    private int zzh;
    @Nullable
    private zzvj zzi;
    @Nullable
    private zzam[] zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private boolean zzo;
    @Nullable
    private zzlo zzp;

    public zzic(int i10) {
        this.zzb = i10;
        this.zzc = new zzkn();
        this.zzm = Long.MIN_VALUE;
    }

    private final void zzV(long j10, boolean z10) throws zzil {
        this.zzn = false;
        this.zzl = j10;
        this.zzm = j10;
        zzy(j10, z10);
    }

    /* access modifiers changed from: protected */
    public void zzA() throws zzil {
    }

    /* access modifiers changed from: protected */
    public void zzB() {
    }

    /* access modifiers changed from: protected */
    public void zzC(zzam[] zzamArr, long j10, long j11) throws zzil {
        throw null;
    }

    public final void zzD() {
        zzdy.zzf(this.zzh == 0);
    }

    public final void zzE(zzam[] zzamArr, zzvj zzvj, long j10, long j11) throws zzil {
        zzdy.zzf(!this.zzn);
        this.zzi = zzvj;
        if (this.zzm == Long.MIN_VALUE) {
            this.zzm = j10;
        }
        this.zzj = zzamArr;
        this.zzk = j11;
        zzC(zzamArr, j10, j11);
    }

    public final void zzF() {
        boolean z10;
        if (this.zzh == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzf(z10);
        zzkn zzkn = this.zzc;
        zzkn.zzb = null;
        zzkn.zza = null;
        zzz();
    }

    public final void zzG(long j10) throws zzil {
        zzV(j10, false);
    }

    public final void zzH() {
        this.zzn = true;
    }

    public final void zzI(zzlo zzlo) {
        synchronized (this.zza) {
            this.zzp = zzlo;
        }
    }

    public /* synthetic */ void zzJ(float f10, float f11) {
    }

    public final void zzK() throws zzil {
        boolean z10 = true;
        if (this.zzh != 1) {
            z10 = false;
        }
        zzdy.zzf(z10);
        this.zzh = 2;
        zzA();
    }

    public final void zzL() {
        boolean z10;
        if (this.zzh == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzf(z10);
        this.zzh = 1;
        zzB();
    }

    public final boolean zzM() {
        return this.zzm == Long.MIN_VALUE;
    }

    public final boolean zzN() {
        return this.zzn;
    }

    /* access modifiers changed from: protected */
    public final boolean zzO() {
        if (zzM()) {
            return this.zzn;
        }
        zzvj zzvj = this.zzi;
        zzvj.getClass();
        return zzvj.zze();
    }

    /* access modifiers changed from: protected */
    public final zzam[] zzP() {
        zzam[] zzamArr = this.zzj;
        zzamArr.getClass();
        return zzamArr;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzbc() {
        return this.zzh;
    }

    /* access modifiers changed from: protected */
    public final int zzbd(zzkn zzkn, zzht zzht, int i10) {
        zzvj zzvj = this.zzi;
        zzvj.getClass();
        int zza2 = zzvj.zza(zzkn, zzht, i10);
        if (zza2 == -4) {
            if (zzht.zzg()) {
                this.zzm = Long.MIN_VALUE;
                if (this.zzn) {
                    return -4;
                }
                return -3;
            }
            long j10 = zzht.zzd + this.zzk;
            zzht.zzd = j10;
            this.zzm = Math.max(this.zzm, j10);
        } else if (zza2 == -5) {
            zzam zzam = zzkn.zza;
            zzam.getClass();
            long j11 = zzam.zzq;
            if (j11 != Long.MAX_VALUE) {
                zzak zzb2 = zzam.zzb();
                zzb2.zzW(j11 + this.zzk);
                zzkn.zza = zzb2.zzY();
                return -5;
            }
        }
        return zza2;
    }

    public final long zzbe() {
        return this.zzm;
    }

    /* access modifiers changed from: protected */
    public final int zzd(long j10) {
        zzvj zzvj = this.zzi;
        zzvj.getClass();
        return zzvj.zzb(j10 - this.zzk);
    }

    public int zze() throws zzil {
        return 0;
    }

    /* access modifiers changed from: protected */
    public final long zzf() {
        return this.zzl;
    }

    /* access modifiers changed from: protected */
    public final zzdz zzh() {
        zzdz zzdz = this.zzg;
        zzdz.getClass();
        return zzdz;
    }

    /* access modifiers changed from: protected */
    public final zzil zzi(Throwable th2, @Nullable zzam zzam, boolean z10, int i10) {
        int i11;
        if (zzam != null && !this.zzo) {
            this.zzo = true;
            try {
                int zzU = zzU(zzam) & 7;
                this.zzo = false;
                i11 = zzU;
            } catch (zzil unused) {
                this.zzo = false;
            } catch (Throwable th3) {
                this.zzo = false;
                throw th3;
            }
            return zzil.zzb(th2, zzQ(), this.zze, zzam, i11, z10, i10);
        }
        i11 = 4;
        return zzil.zzb(th2, zzQ(), this.zze, zzam, i11, z10, i10);
    }

    /* access modifiers changed from: protected */
    public final zzkn zzj() {
        zzkn zzkn = this.zzc;
        zzkn.zzb = null;
        zzkn.zza = null;
        return zzkn;
    }

    @Nullable
    public zzkp zzk() {
        return null;
    }

    public final zzlp zzl() {
        return this;
    }

    /* access modifiers changed from: protected */
    public final zzlq zzm() {
        zzlq zzlq = this.zzd;
        zzlq.getClass();
        return zzlq;
    }

    /* access modifiers changed from: protected */
    public final zzoh zzn() {
        zzoh zzoh = this.zzf;
        zzoh.getClass();
        return zzoh;
    }

    @Nullable
    public final zzvj zzo() {
        return this.zzi;
    }

    public final void zzp() {
        synchronized (this.zza) {
            this.zzp = null;
        }
    }

    public final void zzq() {
        boolean z10 = true;
        if (this.zzh != 1) {
            z10 = false;
        }
        zzdy.zzf(z10);
        zzkn zzkn = this.zzc;
        zzkn.zzb = null;
        zzkn.zza = null;
        this.zzh = 0;
        this.zzi = null;
        this.zzj = null;
        this.zzn = false;
        zzw();
    }

    public final void zzr(zzlq zzlq, zzam[] zzamArr, zzvj zzvj, long j10, boolean z10, boolean z11, long j11, long j12) throws zzil {
        boolean z12;
        boolean z13 = z10;
        if (this.zzh == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        zzdy.zzf(z12);
        this.zzd = zzlq;
        this.zzh = 1;
        zzx(z10, z11);
        zzE(zzamArr, zzvj, j11, j12);
        zzV(j11, z10);
    }

    public /* synthetic */ void zzs() {
    }

    public void zzt(int i10, @Nullable Object obj) throws zzil {
    }

    public final void zzu(int i10, zzoh zzoh, zzdz zzdz) {
        this.zze = i10;
        this.zzf = zzoh;
        this.zzg = zzdz;
    }

    public final void zzv() throws IOException {
        zzvj zzvj = this.zzi;
        zzvj.getClass();
        zzvj.zzd();
    }

    /* access modifiers changed from: protected */
    public void zzw() {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzx(boolean z10, boolean z11) throws zzil {
    }

    /* access modifiers changed from: protected */
    public void zzy(long j10, boolean z10) throws zzil {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzz() {
    }
}
