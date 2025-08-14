package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.HashMap;

@ShowFirstParty
public final class zzbf extends zzj {
    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put(OTUXParamsKeys.OT_UX_DESCRIPTION, (Object) null);
        hashMap.put("fatal", Boolean.FALSE);
        return zzj.zza(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzc(zzj zzj) {
        zzbf zzbf = (zzbf) zzj;
        TextUtils.isEmpty((CharSequence) null);
    }
}
