package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONArray;
import org.json.JSONException;

public final class zznj extends zzjy {
    private final int zza;
    private final zzie zzb;

    public zznj(int i10, zzie zzie) {
        this.zza = i10;
        this.zzb = zzie;
    }

    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10 = true;
        Preconditions.checkArgument(true);
        if (zzqzArr.length != 1) {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        try {
            zzjv zza2 = zzpj.zza(new JSONArray(zzqzArr[0].zzk()).getJSONArray(0));
            zza2.zzc(this.zzb);
            zzqz zzd = zza2.zzd(zzie, new zzqz[0]);
            if (this.zza == 0) {
                return zzrd.zze;
            }
            return zzd;
        } catch (JSONException e10) {
            zzho.zzb("Unable to convert Custom Pixie to instruction", e10);
            return zzrd.zze;
        }
    }
}
