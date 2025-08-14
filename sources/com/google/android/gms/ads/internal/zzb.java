package com.google.android.gms.ads.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.internal.ads.zzbtt;
import com.google.android.gms.internal.ads.zzbxb;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class zzb {
    private final Context zza;
    private boolean zzb;
    @Nullable
    private final zzbxb zzc;
    private final zzbtt zzd = new zzbtt(false, Collections.emptyList());

    public zzb(Context context, @Nullable zzbxb zzbxb, @Nullable zzbtt zzbtt) {
        this.zza = context;
        this.zzc = zzbxb;
    }

    private final boolean zzd() {
        zzbxb zzbxb = this.zzc;
        return (zzbxb != null && zzbxb.zza().zzf) || this.zzd.zza;
    }

    public final void zza() {
        this.zzb = true;
    }

    public final void zzb(@Nullable String str) {
        List<String> list;
        if (zzd()) {
            if (str == null) {
                str = "";
            }
            zzbxb zzbxb = this.zzc;
            if (zzbxb != null) {
                zzbxb.zzd(str, (Map) null, 3);
                return;
            }
            zzbtt zzbtt = this.zzd;
            if (zzbtt.zza && (list = zzbtt.zzb) != null) {
                for (String str2 : list) {
                    if (!TextUtils.isEmpty(str2)) {
                        String replace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                        zzt.zzp();
                        zzs.zzI(this.zza, "", replace);
                    }
                }
            }
        }
    }

    public final boolean zzc() {
        return !zzd() || this.zzb;
    }
}
