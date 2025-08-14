package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public final class zzabr {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final float zzf;
    @Nullable
    public final String zzg;

    private zzabr(List list, int i10, int i11, int i12, int i13, int i14, int i15, float f10, @Nullable String str) {
        this.zza = list;
        this.zzb = i10;
        this.zzc = i13;
        this.zzd = i14;
        this.zze = i15;
        this.zzf = f10;
        this.zzg = str;
    }

    public static zzabr zza(zzfb zzfb) throws zzcd {
        List list;
        int i10;
        int i11;
        zzfb zzfb2 = zzfb;
        try {
            zzfb2.zzH(21);
            int zzl = zzfb.zzl() & 3;
            int zzl2 = zzfb.zzl();
            int zzc2 = zzfb.zzc();
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < zzl2; i14++) {
                zzfb2.zzH(1);
                int zzp = zzfb.zzp();
                for (int i15 = 0; i15 < zzp; i15++) {
                    int zzp2 = zzfb.zzp();
                    i13 += zzp2 + 4;
                    zzfb2.zzH(zzp2);
                }
            }
            zzfb2.zzG(zzc2);
            byte[] bArr = new byte[i13];
            String str = null;
            int i16 = 0;
            int i17 = 0;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            float f10 = 1.0f;
            while (i16 < zzl2) {
                int zzl3 = zzfb.zzl() & 63;
                int zzp3 = zzfb.zzp();
                int i23 = 0;
                while (i23 < zzp3) {
                    int zzp4 = zzfb.zzp();
                    int i24 = zzl2;
                    System.arraycopy(zzfy.zza, i12, bArr, i17, 4);
                    int i25 = i17 + 4;
                    System.arraycopy(zzfb.zzI(), zzfb.zzc(), bArr, i25, zzp4);
                    if (zzl3 == 33 && i23 == 0) {
                        zzfv zzc3 = zzfy.zzc(bArr, i25 + 2, i25 + zzp4);
                        i18 = zzc3.zzg;
                        i19 = zzc3.zzh;
                        i20 = zzc3.zzj;
                        int i26 = zzc3.zzk;
                        int i27 = zzc3.zzl;
                        float f11 = zzc3.zzi;
                        i11 = zzl3;
                        i10 = zzp3;
                        int i28 = i27;
                        str = zzea.zzb(zzc3.zza, zzc3.zzb, zzc3.zzc, zzc3.zzd, zzc3.zze, zzc3.zzf);
                        i23 = 0;
                        int i29 = i28;
                        f10 = f11;
                        i21 = i26;
                        i22 = i29;
                    } else {
                        i11 = zzl3;
                        i10 = zzp3;
                    }
                    i17 = i25 + zzp4;
                    zzfb2.zzH(zzp4);
                    i23++;
                    zzl2 = i24;
                    zzl3 = i11;
                    zzp3 = i10;
                    i12 = 0;
                }
                int i30 = zzl2;
                i16++;
                i12 = 0;
            }
            if (i13 == 0) {
                list = Collections.emptyList();
            } else {
                list = Collections.singletonList(bArr);
            }
            return new zzabr(list, zzl + 1, i18, i19, i20, i21, i22, f10, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw zzcd.zza("Error parsing HEVC config", e10);
        }
    }
}
