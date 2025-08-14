package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
public final class zzflm {
    public static zzfmv zza(Context context, int i10, int i11, String str, String str2, String str3, zzflc zzflc) {
        return new zzfll(context, 1, i11, str, str2, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, zzflc).zzb(50000);
    }
}
