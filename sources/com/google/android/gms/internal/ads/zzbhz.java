package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;

final class zzbhz implements zzbir {
    zzbhz() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        if (TextUtils.isEmpty((CharSequence) map.get(RemoteConfigConstants.RequestFieldKey.APP_ID))) {
            zze.zza("Missing App Id, cannot show LMD Overlay without it");
            return;
        }
        zzfpl zzj = zzfpm.zzj();
        zzj.zzb((String) map.get(RemoteConfigConstants.RequestFieldKey.APP_ID));
        zzj.zzh(zzcfi.getWidth());
        zzj.zzg(zzcfi.zzF().getWindowToken());
        if (!map.containsKey("gravityX") || !map.containsKey("gravityY")) {
            zzj.zzd(81);
        } else {
            zzj.zzd(Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY")));
        }
        if (map.containsKey("verticalMargin")) {
            zzj.zze(Float.parseFloat((String) map.get("verticalMargin")));
        } else {
            zzj.zze(0.02f);
        }
        if (map.containsKey("enifd")) {
            zzj.zza((String) map.get("enifd"));
        }
        try {
            zzt.zzj().zzj(zzcfi, zzj.zzi());
        } catch (NullPointerException e10) {
            zzt.zzo().zzu(e10, "DefaultGmsgHandlers.ShowLMDOverlay");
            zze.zza("Missing parameters for LMD Overlay show request");
        }
    }
}
