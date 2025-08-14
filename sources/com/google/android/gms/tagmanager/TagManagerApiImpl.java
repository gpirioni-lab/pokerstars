package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.gtm.zzho;
import com.google.android.gms.internal.gtm.zzhu;
import com.google.android.gms.internal.gtm.zzjh;

@DynamiteApi
public class TagManagerApiImpl extends zzcq {
    private zzjh zza;

    public void initialize(IObjectWrapper iObjectWrapper, zzco zzco, zzcf zzcf) throws RemoteException {
        zzjh zzf = zzjh.zzf((Context) ObjectWrapper.unwrap(iObjectWrapper), zzco, zzcf);
        this.zza = zzf;
        zzf.zzm((String[]) null);
    }

    @Deprecated
    public void preview(@NonNull Intent intent, @NonNull IObjectWrapper iObjectWrapper) {
        zzho.zze("Deprecated. Please use previewIntent instead.");
    }

    public void previewIntent(Intent intent, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, zzco zzco, zzcf zzcf) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzjh zzf = zzjh.zzf(context, zzco, zzcf);
        this.zza = zzf;
        new zzhu(intent, context, (Context) ObjectWrapper.unwrap(iObjectWrapper2), zzf).zzb();
    }
}
