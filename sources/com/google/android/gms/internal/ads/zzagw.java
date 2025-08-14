package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.primitives.UnsignedBytes;

final class zzagw {
    public final zzace zza;
    public final zzahi zzb = new zzahi();
    public final zzfb zzc = new zzfb();
    public zzahj zzd;
    public zzags zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private final zzfb zzj = new zzfb(1);
    private final zzfb zzk = new zzfb();
    /* access modifiers changed from: private */
    public boolean zzl;

    public zzagw(zzace zzace, zzahj zzahj, zzags zzags) {
        this.zza = zzace;
        this.zzd = zzahj;
        this.zze = zzags;
        zzh(zzahj, zzags);
    }

    public final int zza() {
        int i10;
        if (!this.zzl) {
            i10 = this.zzd.zzg[this.zzf];
        } else if (this.zzb.zzj[this.zzf]) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (zzf() != null) {
            return i10 | 1073741824;
        }
        return i10;
    }

    public final int zzb() {
        if (!this.zzl) {
            return this.zzd.zzd[this.zzf];
        }
        return this.zzb.zzh[this.zzf];
    }

    public final int zzc(int i10, int i11) {
        zzfb zzfb;
        boolean z10;
        int i12;
        zzahh zzf2 = zzf();
        if (zzf2 == null) {
            return 0;
        }
        int i13 = zzf2.zzd;
        if (i13 != 0) {
            zzfb = this.zzb.zzn;
        } else {
            byte[] bArr = zzf2.zze;
            int i14 = zzfk.zza;
            zzfb zzfb2 = this.zzk;
            int length = bArr.length;
            zzfb2.zzE(bArr, length);
            zzfb = this.zzk;
            i13 = length;
        }
        boolean zzb2 = this.zzb.zzb(this.zzf);
        if (zzb2 || i11 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzfb zzfb3 = this.zzj;
        byte[] zzI = zzfb3.zzI();
        if (true != z10) {
            i12 = 0;
        } else {
            i12 = 128;
        }
        zzI[0] = (byte) (i12 | i13);
        zzfb3.zzG(0);
        this.zza.zzr(this.zzj, 1, 1);
        this.zza.zzr(zzfb, i13, 1);
        if (!z10) {
            return i13 + 1;
        }
        if (!zzb2) {
            this.zzc.zzD(8);
            zzfb zzfb4 = this.zzc;
            byte[] zzI2 = zzfb4.zzI();
            zzI2[0] = 0;
            zzI2[1] = 1;
            zzI2[2] = 0;
            zzI2[3] = (byte) i11;
            zzI2[4] = (byte) ((i10 >> 24) & 255);
            zzI2[5] = (byte) ((i10 >> 16) & 255);
            zzI2[6] = (byte) ((i10 >> 8) & 255);
            zzI2[7] = (byte) (i10 & 255);
            this.zza.zzr(zzfb4, 8, 1);
            return i13 + 9;
        }
        zzfb zzfb5 = this.zzb.zzn;
        int zzp = zzfb5.zzp();
        zzfb5.zzH(-2);
        int i15 = (zzp * 6) + 2;
        if (i11 != 0) {
            this.zzc.zzD(i15);
            byte[] zzI3 = this.zzc.zzI();
            zzfb5.zzC(zzI3, 0, i15);
            int i16 = (((zzI3[2] & UnsignedBytes.MAX_VALUE) << 8) | (zzI3[3] & UnsignedBytes.MAX_VALUE)) + i11;
            zzI3[2] = (byte) ((i16 >> 8) & 255);
            zzI3[3] = (byte) (i16 & 255);
            zzfb5 = this.zzc;
        }
        this.zza.zzr(zzfb5, i15, 1);
        return i13 + 1 + i15;
    }

    public final long zzd() {
        if (!this.zzl) {
            return this.zzd.zzc[this.zzf];
        }
        return this.zzb.zzf[this.zzh];
    }

    public final long zze() {
        if (!this.zzl) {
            return this.zzd.zzf[this.zzf];
        }
        zzahi zzahi = this.zzb;
        return zzahi.zzi[this.zzf];
    }

    @Nullable
    public final zzahh zzf() {
        if (!this.zzl) {
            return null;
        }
        zzahi zzahi = this.zzb;
        zzags zzags = zzahi.zza;
        int i10 = zzfk.zza;
        int i11 = zzags.zza;
        zzahh zzahh = zzahi.zzm;
        if (zzahh == null) {
            zzahh = this.zzd.zza.zza(i11);
        }
        if (zzahh == null || !zzahh.zza) {
            return null;
        }
        return zzahh;
    }

    public final void zzh(zzahj zzahj, zzags zzags) {
        this.zzd = zzahj;
        this.zze = zzags;
        this.zza.zzk(zzahj.zza.zzf);
        zzi();
    }

    public final void zzi() {
        zzahi zzahi = this.zzb;
        zzahi.zzd = 0;
        zzahi.zzp = 0;
        zzahi.zzq = false;
        zzahi.zzk = false;
        zzahi.zzo = false;
        zzahi.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzl = false;
    }

    public final boolean zzk() {
        this.zzf++;
        if (!this.zzl) {
            return false;
        }
        int i10 = this.zzg + 1;
        this.zzg = i10;
        int[] iArr = this.zzb.zzg;
        int i11 = this.zzh;
        if (i10 != iArr[i11]) {
            return true;
        }
        this.zzh = i11 + 1;
        this.zzg = 0;
        return false;
    }
}
