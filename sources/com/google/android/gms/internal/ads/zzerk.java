package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.nonagon.signalgeneration.zzf;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

public final class zzerk implements zzesj {
    final String zza;
    private final zzfyo zzb;
    private final ScheduledExecutorService zzc;
    private final zzejt zzd;
    private final Context zze;
    private final zzfca zzf;
    private final zzejp zzg;
    private final zzdpc zzh;
    private final zzdtl zzi;

    zzerk(zzfyo zzfyo, ScheduledExecutorService scheduledExecutorService, String str, zzejt zzejt, Context context, zzfca zzfca, zzejp zzejp, zzdpc zzdpc, zzdtl zzdtl) {
        this.zzb = zzfyo;
        this.zzc = scheduledExecutorService;
        this.zza = str;
        this.zzd = zzejt;
        this.zze = context;
        this.zzf = zzfca;
        this.zzg = zzejp;
        this.zzh = zzdpc;
        this.zzi = zzdtl;
    }

    public static /* synthetic */ ListenableFuture zzc(zzerk zzerk) {
        String str;
        Bundle bundle;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjO)).booleanValue()) {
            str = zzerk.zzf.zzf.toLowerCase(Locale.ROOT);
        } else {
            str = zzerk.zzf.zzf;
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbA)).booleanValue()) {
            bundle = zzerk.zzi.zzg();
        } else {
            bundle = new Bundle();
        }
        ArrayList arrayList = new ArrayList();
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzbJ)).booleanValue()) {
            for (Map.Entry entry : ((zzfug) zzerk.zzd.zzb(zzerk.zza, str)).entrySet()) {
                String str2 = (String) entry.getKey();
                arrayList.add(zzerk.zzg(str2, (List) entry.getValue(), zzerk.zzf(str2), true, true));
            }
            zzerk.zzi(arrayList, zzerk.zzd.zzc());
        } else {
            zzerk.zzi(arrayList, zzerk.zzd.zza(zzerk.zza, str));
        }
        return zzfye.zzb(arrayList).zza(new zzerj(arrayList, bundle), zzerk.zzb);
    }

    @Nullable
    private final Bundle zzf(String str) {
        Bundle bundle = this.zzf.zzd.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    private final zzfxv zzg(String str, List list, Bundle bundle, boolean z10, boolean z11) {
        zzfxv zzu = zzfxv.zzu(zzfye.zzk(new zzerh(this, str, list, bundle, z10, z11), this.zzb));
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzbw)).booleanValue()) {
            zzu = (zzfxv) zzfye.zzo(zzu, ((Long) zzba.zzc().zzb(zzbbr.zzbp)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return (zzfxv) zzfye.zze(zzu, Throwable.class, new zzeri(str), this.zzb);
    }

    private final void zzh(zzbqc zzbqc, Bundle bundle, @NonNull List list, zzejw zzejw) throws RemoteException {
        zzbqc.zzh(ObjectWrapper.wrap(this.zze), this.zza, bundle, (Bundle) list.get(0), this.zzf.zze, zzejw);
    }

    private final void zzi(List list, Map map) {
        for (Map.Entry value : map.entrySet()) {
            zzejx zzejx = (zzejx) value.getValue();
            String str = zzejx.zza;
            list.add(zzg(str, Collections.singletonList(zzejx.zze), zzf(str), zzejx.zzb, zzejx.zzc));
        }
    }

    public final int zza() {
        return 32;
    }

    public final ListenableFuture zzb() {
        zzfca zzfca = this.zzf;
        if (zzfca.zzq) {
            if (!Arrays.asList(((String) zzba.zzc().zzb(zzbbr.zzbC)).split(",")).contains(zzf.zza(zzf.zzb(zzfca.zzd)))) {
                return zzfye.zzh(new zzerl(new JSONArray().toString(), new Bundle()));
            }
        }
        return zzfye.zzk(new zzere(this), this.zzb);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ com.google.common.util.concurrent.ListenableFuture zzd(java.lang.String r9, java.util.List r10, android.os.Bundle r11, boolean r12, boolean r13) throws java.lang.Exception {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.zzcas r7 = new com.google.android.gms.internal.ads.zzcas
            r7.<init>()
            r0 = 0
            if (r13 == 0) goto L_0x0026
            com.google.android.gms.internal.ads.zzbbj r13 = com.google.android.gms.internal.ads.zzbbr.zzbB
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r13 = r1.zzb(r13)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L_0x0026
            com.google.android.gms.internal.ads.zzejp r13 = r8.zzg
            r13.zzb(r9)
            com.google.android.gms.internal.ads.zzejp r13 = r8.zzg
            com.google.android.gms.internal.ads.zzbqc r13 = r13.zza(r9)
            goto L_0x0034
        L_0x0026:
            com.google.android.gms.internal.ads.zzdpc r13 = r8.zzh     // Catch:{ RemoteException -> 0x002d }
            com.google.android.gms.internal.ads.zzbqc r13 = r13.zzb(r9)     // Catch:{ RemoteException -> 0x002d }
            goto L_0x0034
        L_0x002d:
            r13 = move-exception
            java.lang.String r1 = "Couldn't create RTB adapter : "
            com.google.android.gms.internal.ads.zzcaa.zzh(r1, r13)
            r13 = r0
        L_0x0034:
            if (r13 != 0) goto L_0x004e
            com.google.android.gms.internal.ads.zzbbj r10 = com.google.android.gms.internal.ads.zzbbr.zzbr
            com.google.android.gms.internal.ads.zzbbp r11 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r10 = r11.zzb(r10)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x004d
            com.google.android.gms.internal.ads.zzejw.zzb(r9, r7)
            goto L_0x00ba
        L_0x004d:
            throw r0
        L_0x004e:
            com.google.android.gms.internal.ads.zzejw r6 = new com.google.android.gms.internal.ads.zzejw
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzt.zzB()
            long r4 = r0.elapsedRealtime()
            r0 = r6
            r1 = r9
            r2 = r13
            r3 = r7
            r0.<init>(r1, r2, r3, r4)
            com.google.android.gms.internal.ads.zzbbj r9 = com.google.android.gms.internal.ads.zzbbr.zzbw
            com.google.android.gms.internal.ads.zzbbp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r9 = r0.zzb(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x008d
            java.util.concurrent.ScheduledExecutorService r9 = r8.zzc
            com.google.android.gms.internal.ads.zzerf r0 = new com.google.android.gms.internal.ads.zzerf
            r0.<init>(r6)
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zzbp
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r9.schedule(r0, r1, r3)
        L_0x008d:
            if (r12 == 0) goto L_0x00b7
            com.google.android.gms.internal.ads.zzbbj r9 = com.google.android.gms.internal.ads.zzbbr.zzbD
            com.google.android.gms.internal.ads.zzbbp r12 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r9 = r12.zzb(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00b3
            com.google.android.gms.internal.ads.zzfyo r9 = r8.zzb
            com.google.android.gms.internal.ads.zzerg r12 = new com.google.android.gms.internal.ads.zzerg
            r0 = r12
            r1 = r8
            r2 = r13
            r3 = r11
            r4 = r10
            r5 = r6
            r6 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.zza(r12)
            goto L_0x00ba
        L_0x00b3:
            r8.zzh(r13, r11, r10, r6)
            goto L_0x00ba
        L_0x00b7:
            r6.zzd()
        L_0x00ba:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzerk.zzd(java.lang.String, java.util.List, android.os.Bundle, boolean, boolean):com.google.common.util.concurrent.ListenableFuture");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zze(zzbqc zzbqc, Bundle bundle, List list, zzejw zzejw, zzcas zzcas) {
        try {
            zzh(zzbqc, bundle, list, zzejw);
        } catch (RemoteException e10) {
            zzcas.zzd(e10);
        }
    }
}
