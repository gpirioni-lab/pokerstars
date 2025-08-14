package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public final class zzajy {
    public final int zza;
    @Nullable
    public final String zzb;
    public final List zzc;
    public final byte[] zzd;

    public zzajy(int i10, @Nullable String str, @Nullable List list, byte[] bArr) {
        List list2;
        this.zza = i10;
        this.zzb = str;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.zzc = list2;
        this.zzd = bArr;
    }
}
