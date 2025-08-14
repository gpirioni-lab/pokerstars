package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

public abstract class zzxi extends zzxl {
    @Nullable
    private zzxh zza;

    /* access modifiers changed from: protected */
    public abstract Pair zzb(zzxh zzxh, int[][][] iArr, int[] iArr2, zzts zzts, zzcw zzcw) throws zzil;

    public final zzxm zzo(zzlp[] zzlpArr, zzvs zzvs, zzts zzts, zzcw zzcw) throws zzil {
        boolean z10;
        boolean z11;
        zzfud zzfud;
        int[] iArr;
        boolean z12;
        zzvs zzvs2 = zzvs;
        int[] iArr2 = new int[3];
        zzcy[][] zzcyArr = new zzcy[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = zzvs2.zzc;
            zzcyArr[i10] = new zzcy[i11];
            iArr3[i10] = new int[i11][];
        }
        int i12 = 2;
        int[] iArr4 = new int[2];
        for (int i13 = 0; i13 < 2; i13++) {
            iArr4[i13] = zzlpArr[i13].zze();
        }
        int i14 = 0;
        while (i14 < zzvs2.zzc) {
            zzcy zzb = zzvs2.zzb(i14);
            int i15 = zzb.zzd;
            int i16 = 0;
            int i17 = 2;
            int i18 = 0;
            boolean z13 = true;
            while (i16 < i12) {
                zzlp zzlp = zzlpArr[i16];
                int i19 = 0;
                for (int i20 = 0; i20 <= 0; i20++) {
                    i19 = Math.max(i19, zzlp.zzU(zzb.zzb(i20)) & 7);
                }
                if (iArr2[i16] == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (i19 > i18) {
                    z13 = z12;
                    i17 = i16;
                    i18 = i19;
                } else if (i19 == i18 && i15 == 5 && !z13 && z12) {
                    i17 = i16;
                    i18 = i19;
                    z13 = true;
                }
                i16++;
                i12 = 2;
            }
            if (i17 == i12) {
                iArr = new int[1];
            } else {
                zzlp zzlp2 = zzlpArr[i17];
                int[] iArr5 = new int[1];
                for (int i21 = 0; i21 <= 0; i21++) {
                    iArr5[i21] = zzlp2.zzU(zzb.zzb(i21));
                }
                iArr = iArr5;
            }
            int i22 = iArr2[i17];
            zzcyArr[i17][i22] = zzb;
            iArr3[i17][i22] = iArr;
            iArr2[i17] = i22 + 1;
            i14++;
            i12 = 2;
        }
        zzvs[] zzvsArr = new zzvs[i12];
        String[] strArr = new String[i12];
        int[] iArr6 = new int[i12];
        int i23 = 0;
        while (i23 < i12) {
            int i24 = iArr2[i23];
            zzvsArr[i23] = new zzvs((zzcy[]) zzfk.zzH(zzcyArr[i23], i24));
            iArr3[i23] = (int[][]) zzfk.zzH(iArr3[i23], i24);
            strArr[i23] = zzlpArr[i23].zzQ();
            iArr6[i23] = zzlpArr[i23].zzb();
            i23++;
            i12 = 2;
        }
        int[] iArr7 = iArr4;
        int[][][] iArr8 = iArr3;
        zzxh zzxh = new zzxh(strArr, iArr6, zzvsArr, iArr7, iArr8, new zzvs((zzcy[]) zzfk.zzH(zzcyArr[2], iArr2[2])));
        Pair zzb2 = zzb(zzxh, iArr3, iArr4, zzts, zzcw);
        zzxj[] zzxjArr = (zzxj[]) zzb2.second;
        List[] listArr = new List[zzxjArr.length];
        for (int i25 = 0; i25 < zzxjArr.length; i25++) {
            zzxj zzxj = zzxjArr[i25];
            if (zzxj != null) {
                zzfud = zzfud.zzm(zzxj);
            } else {
                zzfud = zzfud.zzl();
            }
            listArr[i25] = zzfud;
        }
        zzfua zzfua = new zzfua();
        for (int i26 = 0; i26 < 2; i26++) {
            zzvs zzd = zzxh.zzd(i26);
            List list = listArr[i26];
            for (int i27 = 0; i27 < zzd.zzc; i27++) {
                zzcy zzb3 = zzd.zzb(i27);
                if (zzxh.zza(i26, i27, false) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int i28 = zzb3.zzb;
                int[] iArr9 = new int[1];
                boolean[] zArr = new boolean[1];
                for (int i29 = 0; i29 <= 0; i29++) {
                    iArr9[i29] = zzxh.zzb(i26, i27, i29) & 7;
                    int i30 = 0;
                    while (true) {
                        if (i30 >= list.size()) {
                            z11 = false;
                            break;
                        }
                        zzxj zzxj2 = (zzxj) list.get(i30);
                        if (zzxj2.zze().equals(zzb3) && zzxj2.zzb(i29) != -1) {
                            z11 = true;
                            break;
                        }
                        i30++;
                    }
                    zArr[i29] = z11;
                }
                zzfua.zzf(new zzdg(zzb3, z10, iArr9, zArr));
            }
        }
        zzvs zze = zzxh.zze();
        for (int i31 = 0; i31 < zze.zzc; i31++) {
            zzcy zzb4 = zze.zzb(i31);
            int i32 = zzb4.zzb;
            int[] iArr10 = new int[1];
            Arrays.fill(iArr10, 0);
            zzfua.zzf(new zzdg(zzb4, false, iArr10, new boolean[1]));
        }
        return new zzxm((zzlq[]) zzb2.first, (zzxf[]) zzb2.second, new zzdh(zzfua.zzi()), zzxh);
    }

    public final void zzp(@Nullable Object obj) {
        this.zza = (zzxh) obj;
    }
}
