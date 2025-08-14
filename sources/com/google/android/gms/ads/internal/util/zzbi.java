package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzakx;
import com.google.android.gms.internal.ads.zzalt;
import com.google.android.gms.internal.ads.zzalu;
import com.google.android.gms.internal.ads.zzamt;
import com.google.android.gms.internal.ads.zzbzz;
import java.util.Collections;
import java.util.Map;

final class zzbi extends zzamt {
    final /* synthetic */ byte[] zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ zzbzz zzc;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzbi(zzbo zzbo, int i10, String str, zzalu zzalu, zzalt zzalt, byte[] bArr, Map map, zzbzz zzbzz) {
        super(i10, str, zzalu, zzalt);
        this.zza = bArr;
        this.zzb = map;
        this.zzc = zzbzz;
    }

    public final Map zzl() throws zzakx {
        Map map = this.zzb;
        return map == null ? Collections.emptyMap() : map;
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ void zzo(Object obj) {
        zzo((String) obj);
    }

    public final byte[] zzx() throws zzakx {
        byte[] bArr = this.zza;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    /* access modifiers changed from: protected */
    public final void zzz(String str) {
        this.zzc.zzg(str);
        super.zzo(str);
    }
}
