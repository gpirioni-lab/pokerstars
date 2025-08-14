package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfhg;
import com.google.android.gms.internal.ads.zzfhu;
import com.google.android.gms.internal.ads.zzfxl;
import com.google.android.gms.internal.ads.zzfye;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

public final /* synthetic */ class zzd implements zzfxl {
    public final /* synthetic */ zzfhu zza;
    public final /* synthetic */ zzfhg zzb;

    public /* synthetic */ zzd(zzfhu zzfhu, zzfhg zzfhg) {
        this.zza = zzfhu;
        this.zzb = zzfhg;
    }

    public final ListenableFuture zza(Object obj) {
        zzfhu zzfhu = this.zza;
        zzfhg zzfhg = this.zzb;
        JSONObject jSONObject = (JSONObject) obj;
        boolean optBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (optBoolean) {
            zzt.zzo().zzh().zzu(jSONObject.getString("appSettingsJson"));
        }
        zzfhg.zzf(optBoolean);
        zzfhu.zzb(zzfhg.zzl());
        return zzfye.zzh((Object) null);
    }
}
