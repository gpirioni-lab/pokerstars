package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

public final class zzfku extends zzfkp {
    public zzfku(zzfki zzfki, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(zzfki, hashSet, jSONObject, j10);
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (zzfjz.zzg(this.zzb, this.zzd.zza())) {
            return null;
        }
        this.zzd.zze(this.zzb);
        return this.zzb.toString();
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        onPostExecute((String) obj);
    }

    /* access modifiers changed from: protected */
    public final void zza(String str) {
        zzfjh zza;
        if (!TextUtils.isEmpty(str) && (zza = zzfjh.zza()) != null) {
            for (zzfit zzfit : zza.zzc()) {
                if (this.zza.contains(zzfit.zzh())) {
                    zzfit.zzg().zzf(str, this.zzc);
                }
            }
        }
        super.onPostExecute(str);
    }
}
