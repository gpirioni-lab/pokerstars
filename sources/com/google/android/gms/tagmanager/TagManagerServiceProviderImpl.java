package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.gtm.zzhm;
import com.google.android.gms.internal.gtm.zzjl;

@DynamiteApi
public class TagManagerServiceProviderImpl extends zzct {
    private static volatile zzjl zza;

    public zzhm getService(IObjectWrapper iObjectWrapper, zzco zzco, zzcf zzcf) throws RemoteException {
        zzjl zzjl = zza;
        if (zzjl == null) {
            synchronized (TagManagerServiceProviderImpl.class) {
                zzjl = zza;
                if (zzjl == null) {
                    zzjl = new zzjl((Context) ObjectWrapper.unwrap(iObjectWrapper), zzco, zzcf);
                    zza = zzjl;
                }
            }
        }
        return zzjl;
    }
}
