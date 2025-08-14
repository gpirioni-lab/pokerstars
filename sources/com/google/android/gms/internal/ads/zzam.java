package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class zzam {
    private static final zzam zzG = new zzam(new zzak());
    private static final String zzH = Integer.toString(0, 36);
    private static final String zzI = Integer.toString(1, 36);
    private static final String zzJ = Integer.toString(2, 36);
    private static final String zzK = Integer.toString(3, 36);
    private static final String zzL = Integer.toString(4, 36);
    private static final String zzM = Integer.toString(5, 36);
    private static final String zzN = Integer.toString(6, 36);
    private static final String zzO = Integer.toString(7, 36);
    private static final String zzP = Integer.toString(8, 36);
    private static final String zzQ = Integer.toString(9, 36);
    private static final String zzR = Integer.toString(10, 36);
    private static final String zzS = Integer.toString(11, 36);
    private static final String zzT = Integer.toString(12, 36);
    private static final String zzU = Integer.toString(13, 36);
    private static final String zzV = Integer.toString(14, 36);
    private static final String zzW = Integer.toString(15, 36);
    private static final String zzX = Integer.toString(16, 36);
    private static final String zzY = Integer.toString(17, 36);
    private static final String zzZ = Integer.toString(18, 36);
    public static final zzn zza = zzai.zza;
    private static final String zzaa = Integer.toString(19, 36);
    private static final String zzab = Integer.toString(20, 36);
    private static final String zzac = Integer.toString(21, 36);
    private static final String zzad = Integer.toString(22, 36);
    private static final String zzae = Integer.toString(23, 36);
    private static final String zzaf = Integer.toString(24, 36);
    private static final String zzag = Integer.toString(25, 36);
    private static final String zzah = Integer.toString(26, 36);
    private static final String zzai = Integer.toString(27, 36);
    private static final String zzaj = Integer.toString(28, 36);
    private static final String zzak = Integer.toString(29, 36);
    private static final String zzal = Integer.toString(30, 36);
    private static final String zzam = Integer.toString(31, 36);
    public final int zzA;
    public final int zzB;
    public final int zzC;
    public final int zzD;
    public final int zzE;
    public final int zzF;
    private int zzan;
    @Nullable
    public final String zzb;
    @Nullable
    public final String zzc;
    @Nullable
    public final String zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    @Nullable
    public final String zzj;
    @Nullable
    public final zzbz zzk;
    @Nullable
    public final String zzl;
    @Nullable
    public final String zzm;
    public final int zzn;
    public final List zzo;
    @Nullable
    public final zzad zzp;
    public final long zzq;
    public final int zzr;
    public final int zzs;
    public final float zzt;
    public final int zzu;
    public final float zzv;
    @Nullable
    public final byte[] zzw;
    public final int zzx;
    @Nullable
    public final zzs zzy;
    public final int zzz;

    private zzam(zzak zzak2) {
        List list;
        int i10;
        float f10;
        int i11;
        int zzf2;
        this.zzb = zzak2.zza;
        this.zzc = zzak2.zzb;
        this.zzd = zzfk.zzA(zzak2.zzc);
        this.zze = zzak2.zzd;
        int i12 = 0;
        this.zzf = 0;
        int zzd2 = zzak2.zze;
        this.zzg = zzd2;
        int zzl2 = zzak2.zzf;
        this.zzh = zzl2;
        this.zzi = zzl2 != -1 ? zzl2 : zzd2;
        this.zzj = zzak2.zzg;
        this.zzk = zzak2.zzh;
        this.zzl = zzak2.zzi;
        this.zzm = zzak2.zzj;
        this.zzn = zzak2.zzk;
        if (zzak2.zzl == null) {
            list = Collections.emptyList();
        } else {
            list = zzak2.zzl;
        }
        this.zzo = list;
        zzad zzt2 = zzak2.zzm;
        this.zzp = zzt2;
        this.zzq = zzak2.zzn;
        this.zzr = zzak2.zzo;
        this.zzs = zzak2.zzp;
        this.zzt = zzak2.zzq;
        if (zzak2.zzr == -1) {
            i10 = 0;
        } else {
            i10 = zzak2.zzr;
        }
        this.zzu = i10;
        if (zzak2.zzs == -1.0f) {
            f10 = 1.0f;
        } else {
            f10 = zzak2.zzs;
        }
        this.zzv = f10;
        this.zzw = zzak2.zzt;
        this.zzx = zzak2.zzu;
        this.zzy = zzak2.zzv;
        this.zzz = zzak2.zzw;
        this.zzA = zzak2.zzx;
        this.zzB = zzak2.zzy;
        if (zzak2.zzz == -1) {
            i11 = 0;
        } else {
            i11 = zzak2.zzz;
        }
        this.zzC = i11;
        this.zzD = zzak2.zzA != -1 ? zzak2.zzA : i12;
        this.zzE = zzak2.zzB;
        if (zzak2.zzC != 0 || zzt2 == null) {
            zzf2 = zzak2.zzC;
        } else {
            zzf2 = 1;
        }
        this.zzF = zzf2;
    }

    public final boolean equals(@Nullable Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj != null && zzam.class == obj.getClass()) {
            zzam zzam2 = (zzam) obj;
            int i11 = this.zzan;
            if ((i11 == 0 || (i10 = zzam2.zzan) == 0 || i11 == i10) && this.zze == zzam2.zze && this.zzg == zzam2.zzg && this.zzh == zzam2.zzh && this.zzn == zzam2.zzn && this.zzq == zzam2.zzq && this.zzr == zzam2.zzr && this.zzs == zzam2.zzs && this.zzu == zzam2.zzu && this.zzx == zzam2.zzx && this.zzz == zzam2.zzz && this.zzA == zzam2.zzA && this.zzB == zzam2.zzB && this.zzC == zzam2.zzC && this.zzD == zzam2.zzD && this.zzE == zzam2.zzE && this.zzF == zzam2.zzF && Float.compare(this.zzt, zzam2.zzt) == 0 && Float.compare(this.zzv, zzam2.zzv) == 0 && zzfk.zzD(this.zzb, zzam2.zzb) && zzfk.zzD(this.zzc, zzam2.zzc) && zzfk.zzD(this.zzj, zzam2.zzj) && zzfk.zzD(this.zzl, zzam2.zzl) && zzfk.zzD(this.zzm, zzam2.zzm) && zzfk.zzD(this.zzd, zzam2.zzd) && Arrays.equals(this.zzw, zzam2.zzw) && zzfk.zzD(this.zzk, zzam2.zzk) && zzfk.zzD(this.zzy, zzam2.zzy) && zzfk.zzD(this.zzp, zzam2.zzp) && zzd(zzam2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = this.zzan;
        if (i16 != 0) {
            return i16;
        }
        String str = this.zzb;
        int i17 = 0;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        String str2 = this.zzc;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i18 = i10 + 527;
        String str3 = this.zzd;
        if (str3 == null) {
            i12 = 0;
        } else {
            i12 = str3.hashCode();
        }
        int i19 = (((((((((i18 * 31) + i11) * 31) + i12) * 31) + this.zze) * 961) + this.zzg) * 31) + this.zzh;
        String str4 = this.zzj;
        if (str4 == null) {
            i13 = 0;
        } else {
            i13 = str4.hashCode();
        }
        int i20 = ((i19 * 31) + i13) * 31;
        zzbz zzbz = this.zzk;
        if (zzbz == null) {
            i14 = 0;
        } else {
            i14 = zzbz.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str5 = this.zzl;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        String str6 = this.zzm;
        if (str6 != null) {
            i17 = str6.hashCode();
        }
        int floatToIntBits = ((((((((((((((((((((((((((((((((((i22 + i17) * 31) + this.zzn) * 31) + ((int) this.zzq)) * 31) + this.zzr) * 31) + this.zzs) * 31) + Float.floatToIntBits(this.zzt)) * 31) + this.zzu) * 31) + Float.floatToIntBits(this.zzv)) * 31) + this.zzx) * 31) + this.zzz) * 31) + this.zzA) * 31) + this.zzB) * 31) + this.zzC) * 31) + this.zzD) * 31) + this.zzE) * 31) - 1) * 31) - 1) * 31) + this.zzF;
        this.zzan = floatToIntBits;
        return floatToIntBits;
    }

    public final String toString() {
        String str = this.zzb;
        String str2 = this.zzc;
        String str3 = this.zzl;
        String str4 = this.zzm;
        String str5 = this.zzj;
        int i10 = this.zzi;
        String str6 = this.zzd;
        int i11 = this.zzr;
        int i12 = this.zzs;
        float f10 = this.zzt;
        String valueOf = String.valueOf(this.zzy);
        int i13 = this.zzz;
        int i14 = this.zzA;
        return "Format(" + str + ", " + str2 + ", " + str3 + ", " + str4 + ", " + str5 + ", " + i10 + ", " + str6 + ", [" + i11 + ", " + i12 + ", " + f10 + ", " + valueOf + "], [" + i13 + ", " + i14 + "])";
    }

    public final int zza() {
        int i10;
        int i11 = this.zzr;
        if (i11 == -1 || (i10 = this.zzs) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    public final zzak zzb() {
        return new zzak(this, (zzaj) null);
    }

    public final zzam zzc(int i10) {
        zzak zzak2 = new zzak(this, (zzaj) null);
        zzak2.zzA(i10);
        return new zzam(zzak2);
    }

    public final boolean zzd(zzam zzam2) {
        if (this.zzo.size() != zzam2.zzo.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.zzo.size(); i10++) {
            if (!Arrays.equals((byte[]) this.zzo.get(i10), (byte[]) zzam2.zzo.get(i10))) {
                return false;
            }
        }
        return true;
    }
}
