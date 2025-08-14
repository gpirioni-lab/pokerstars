package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

public final /* synthetic */ class zzato implements PackageManager$OnChecksumsReadyListener {
    public final /* synthetic */ zzfyw zza;

    public /* synthetic */ zzato(zzfyw zzfyw) {
        this.zza = zzfyw;
    }

    public final void onChecksumsReady(List list) {
        zzfyw zzfyw = this.zza;
        if (list == null) {
            zzfyw.zzc((Object) null);
            return;
        }
        try {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ApkChecksum apkChecksum = (ApkChecksum) list.get(i10);
                if (apkChecksum.getType() == 8) {
                    zzfyw.zzc(zzasb.zzb(apkChecksum.getValue()));
                    return;
                }
            }
            zzfyw.zzc((Object) null);
        } catch (Throwable unused) {
            zzfyw.zzc((Object) null);
        }
    }
}
