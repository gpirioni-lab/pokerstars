package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.HashMap;

public final /* synthetic */ class zzdlt implements zzauf {
    public final /* synthetic */ zzcfi zza;

    public /* synthetic */ zzdlt(zzcfi zzcfi) {
        this.zza = zzcfi;
    }

    public final void zzbt(zzaue zzaue) {
        String str;
        zzcfi zzcfi = this.zza;
        HashMap hashMap = new HashMap();
        if (true != zzaue.zzj) {
            str = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        }
        hashMap.put("isVisible", str);
        zzcfi.zzd("onAdVisibilityChanged", hashMap);
    }
}
