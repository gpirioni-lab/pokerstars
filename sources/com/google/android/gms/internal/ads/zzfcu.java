package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzck;
import com.google.android.gms.ads.internal.client.zzcl;
import com.google.android.gms.ads.internal.client.zzen;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

public final class zzfcu {
    private static zzfcu zza;
    private final Context zzb;
    private final zzcl zzc;
    private final AtomicReference zzd = new AtomicReference();

    @VisibleForTesting
    zzfcu(Context context, zzcl zzcl) {
        this.zzb = context;
        this.zzc = zzcl;
    }

    @VisibleForTesting
    static zzcl zza(Context context) {
        try {
            return zzck.asInterface((IBinder) context.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context}));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            zzcaa.zzh("Failed to retrieve lite SDK info.", e10);
            return null;
        }
    }

    public static zzfcu zzd(Context context) {
        synchronized (zzfcu.class) {
            zzfcu zzfcu = zza;
            if (zzfcu != null) {
                return zzfcu;
            }
            Context applicationContext = context.getApplicationContext();
            long longValue = ((Long) zzbdm.zzb.zze()).longValue();
            zzcl zzcl = null;
            if (longValue > 0 && longValue <= 233012802) {
                zzcl = zza(applicationContext);
            }
            zzfcu zzfcu2 = new zzfcu(applicationContext, zzcl);
            zza = zzfcu2;
            return zzfcu2;
        }
    }

    private final zzen zzg() {
        zzcl zzcl = this.zzc;
        if (zzcl != null) {
            try {
                return zzcl.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
        }
        return null;
    }

    public final zzbof zzb() {
        return (zzbof) this.zzd.get();
    }

    public final zzcag zzc(int i10, boolean z10, int i11) {
        zzen zzg;
        zzt.zzp();
        boolean zzB = zzs.zzB(this.zzb);
        zzcag zzcag = new zzcag(233012000, i11, true, zzB);
        if (((Boolean) zzbdm.zzc.zze()).booleanValue() && (zzg = zzg()) != null) {
            return new zzcag(233012000, zzg.zza(), true, zzB);
        }
        return zzcag;
    }

    public final String zze() {
        zzen zzg = zzg();
        if (zzg != null) {
            return zzg.zzb();
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzf(com.google.android.gms.internal.ads.zzbof r4) {
        /*
            r3 = this;
            com.google.android.gms.internal.ads.zzbcw r0 = com.google.android.gms.internal.ads.zzbdm.zza
            java.lang.Object r0 = r0.zze()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L_0x0025
            com.google.android.gms.ads.internal.client.zzcl r0 = r3.zzc
            if (r0 != 0) goto L_0x0015
        L_0x0013:
            r0 = r1
            goto L_0x001c
        L_0x0015:
            com.google.android.gms.internal.ads.zzbof r0 = r0.getAdapterCreator()     // Catch:{ RemoteException -> 0x001a }
            goto L_0x001c
        L_0x001a:
            goto L_0x0013
        L_0x001c:
            java.util.concurrent.atomic.AtomicReference r2 = r3.zzd
            if (r0 == 0) goto L_0x0021
            r4 = r0
        L_0x0021:
            com.google.android.gms.internal.ads.zzfct.zza(r2, r1, r4)
            return
        L_0x0025:
            java.util.concurrent.atomic.AtomicReference r0 = r3.zzd
            com.google.android.gms.internal.ads.zzfct.zza(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfcu.zzf(com.google.android.gms.internal.ads.zzbof):void");
    }
}
