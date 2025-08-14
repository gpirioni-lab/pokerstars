package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

public final class zzfkt extends zzfkp {
    public zzfkt(zzfki zzfki, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(zzfki, hashSet, jSONObject, j10);
    }

    private final void zzc(String str) {
        zzfjh zza = zzfjh.zza();
        if (zza != null) {
            for (zzfit zzfit : zza.zzc()) {
                if (this.zza.contains(zzfit.zzh())) {
                    zzfit.zzg().zzd(str, this.zzc);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.zzb.toString();
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        zzc(str);
        super.onPostExecute(str);
    }

    /* access modifiers changed from: protected */
    public final void zza(String str) {
        zzc(str);
        super.onPostExecute(str);
    }
}
