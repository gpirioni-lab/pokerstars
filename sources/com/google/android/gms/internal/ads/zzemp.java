package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzemp implements zzesj {
    private final zzesj zza;
    private final zzfca zzb;
    private final Context zzc;
    private final zzbzj zzd;

    public zzemp(zzeoj zzeoj, zzfca zzfca, Context context, zzbzj zzbzj) {
        this.zza = zzeoj;
        this.zzb = zzfca;
        this.zzc = context;
        this.zzd = zzbzj;
    }

    public final int zza() {
        return 7;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzm(this.zza.zzb(), new zzemo(this), zzcan.zzf);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzemq zzc(zzeso zzeso) {
        boolean z10;
        String str;
        String str2;
        int i10;
        float f10;
        int i11;
        int i12;
        DisplayMetrics displayMetrics;
        zzq zzq = this.zzb.zze;
        zzq[] zzqArr = zzq.zzg;
        if (zzqArr != null) {
            str = null;
            boolean z11 = false;
            boolean z12 = false;
            z10 = false;
            for (zzq zzq2 : zzqArr) {
                boolean z13 = zzq2.zzi;
                if (!z13 && !z11) {
                    str = zzq2.zza;
                    z11 = true;
                }
                if (z13) {
                    if (!z12) {
                        z12 = true;
                        z10 = true;
                    } else {
                        z12 = true;
                    }
                }
                if (z11 && z12) {
                    break;
                }
            }
        } else {
            str = zzq.zza;
            z10 = zzq.zzi;
        }
        Resources resources = this.zzc.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            str2 = null;
            i11 = 0;
            f10 = 0.0f;
            i10 = 0;
        } else {
            float f11 = displayMetrics.density;
            int i13 = displayMetrics.widthPixels;
            i11 = displayMetrics.heightPixels;
            str2 = this.zzd.zzh().zzm();
            i10 = i13;
            f10 = f11;
        }
        StringBuilder sb2 = new StringBuilder();
        zzq[] zzqArr2 = zzq.zzg;
        if (zzqArr2 != null) {
            boolean z14 = false;
            for (zzq zzq3 : zzqArr2) {
                if (zzq3.zzi) {
                    z14 = true;
                } else {
                    if (sb2.length() != 0) {
                        sb2.append("|");
                    }
                    int i14 = zzq3.zze;
                    if (i14 == -1) {
                        if (f10 != 0.0f) {
                            i14 = (int) (((float) zzq3.zzf) / f10);
                        } else {
                            i14 = -1;
                        }
                    }
                    sb2.append(i14);
                    sb2.append("x");
                    int i15 = zzq3.zzb;
                    if (i15 == -2) {
                        if (f10 != 0.0f) {
                            i15 = (int) (((float) zzq3.zzc) / f10);
                        } else {
                            i15 = -2;
                        }
                    }
                    sb2.append(i15);
                }
            }
            if (z14) {
                if (sb2.length() != 0) {
                    i12 = 0;
                    sb2.insert(0, "|");
                } else {
                    i12 = 0;
                }
                sb2.insert(i12, "320x50");
            }
        }
        return new zzemq(zzq, str, z10, sb2.toString(), f10, i10, i11, str2, this.zzb.zzp);
    }
}
