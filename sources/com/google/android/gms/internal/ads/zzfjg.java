package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;

public final class zzfjg extends zzfjj {
    @SuppressLint({"StaticFieldLeak"})
    private static final zzfjg zzb = new zzfjg();

    private zzfjg() {
    }

    public static zzfjg zza() {
        return zzb;
    }

    public final void zzb(boolean z10) {
        String str;
        for (zzfit zzg : zzfjh.zza().zzc()) {
            zzfju zzg2 = zzg.zzg();
            if (zzg2.zzl()) {
                if (true != z10) {
                    str = "backgrounded";
                } else {
                    str = "foregrounded";
                }
                zzfjn.zza().zzb(zzg2.zza(), "setState", str);
            }
        }
    }

    public final boolean zzc() {
        for (zzfit zzf : zzfjh.zza().zzb()) {
            View zzf2 = zzf.zzf();
            if (zzf2 != null && zzf2.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
