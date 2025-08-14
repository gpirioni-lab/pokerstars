package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@VisibleForTesting
public class TagManager {
    private static TagManager zza;
    private final zzfo zzb;
    private final Context zzc;
    private final DataLayer zzd;
    private final zzex zze;
    private final ConcurrentMap zzf = new ConcurrentHashMap();
    private final zzao zzg;

    @VisibleForTesting
    TagManager(Context context, zzfo zzfo, DataLayer dataLayer, zzex zzex) {
        Context applicationContext = context.getApplicationContext();
        this.zzc = applicationContext;
        this.zze = zzex;
        this.zzb = zzfo;
        this.zzd = dataLayer;
        dataLayer.zzg(new zzfl(this));
        dataLayer.zzg(new zzg(applicationContext));
        this.zzg = new zzao();
        Preconditions.checkNotNull(applicationContext);
        applicationContext.registerComponentCallbacks(new zzfn(this));
        Preconditions.checkNotNull(applicationContext);
        zzd.zzb(applicationContext);
    }

    @NonNull
    public static TagManager getInstance(@NonNull Context context) {
        TagManager tagManager;
        synchronized (TagManager.class) {
            if (zza == null) {
                if (context != null) {
                    zza = new TagManager(context, new zzfm(), new DataLayer(new zzbd(context)), zzfe.zzg());
                } else {
                    Log.e("GoogleTagManager", "TagManager.getInstance requires non-null context.");
                    throw null;
                }
            }
            tagManager = zza;
        }
        return tagManager;
    }

    static /* bridge */ /* synthetic */ void zzb(TagManager tagManager, String str) {
        Preconditions.checkNotNull(tagManager.zzf);
        for (zzz zzd2 : tagManager.zzf.values()) {
            zzd2.zzd(str);
        }
    }

    public void dispatch() {
        this.zze.zza();
    }

    @NonNull
    public DataLayer getDataLayer() {
        return this.zzd;
    }

    @NonNull
    public PendingResult<ContainerHolder> loadContainerDefaultOnly(@NonNull String str, int i10) {
        zzak zzak = new zzak(this.zzc, this, (Looper) null, str, i10, this.zzg);
        zzak.zzl();
        return zzak;
    }

    @NonNull
    public PendingResult<ContainerHolder> loadContainerPreferFresh(@NonNull String str, int i10) {
        zzak zzak = new zzak(this.zzc, this, (Looper) null, str, i10, this.zzg);
        zzak.zzm();
        return zzak;
    }

    @NonNull
    public PendingResult<ContainerHolder> loadContainerPreferNonDefault(@NonNull String str, int i10) {
        zzak zzak = new zzak(this.zzc, this, (Looper) null, str, i10, this.zzg);
        zzak.zzn();
        return zzak;
    }

    public void setVerboseLoggingEnabled(boolean z10) {
        int i10 = true != z10 ? 5 : 2;
        zzdg.zza = i10;
        zzdg.zzb.zzc(i10);
    }

    @VisibleForTesting
    public final int zza(zzz zzz) {
        this.zzf.put(zzz.zza(), zzz);
        return this.zzf.size();
    }

    @VisibleForTesting
    public final boolean zzc(zzz zzz) {
        return this.zzf.remove(zzz.zza()) != null;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006e, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean zzd(android.net.Uri r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            com.google.android.gms.tagmanager.zzdz r0 = com.google.android.gms.tagmanager.zzdz.zza()     // Catch:{ all -> 0x0073 }
            boolean r7 = r0.zzd(r7)     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x0070
            java.lang.String r7 = r0.zzc()     // Catch:{ all -> 0x0073 }
            int r1 = r0.zze()     // Catch:{ all -> 0x0073 }
            int r2 = r1 + -1
            r3 = 0
            if (r1 == 0) goto L_0x006f
            r1 = 1
            if (r2 == 0) goto L_0x005d
            if (r2 == r1) goto L_0x0021
            r4 = 2
            if (r2 == r4) goto L_0x0021
            goto L_0x006d
        L_0x0021:
            java.util.concurrent.ConcurrentMap r2 = r6.zzf     // Catch:{ all -> 0x0073 }
            java.util.Set r2 = r2.keySet()     // Catch:{ all -> 0x0073 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0073 }
        L_0x002b:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0073 }
            if (r4 == 0) goto L_0x006d
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0073 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0073 }
            java.util.concurrent.ConcurrentMap r5 = r6.zzf     // Catch:{ all -> 0x0073 }
            java.lang.Object r5 = r5.get(r4)     // Catch:{ all -> 0x0073 }
            com.google.android.gms.tagmanager.zzz r5 = (com.google.android.gms.tagmanager.zzz) r5     // Catch:{ all -> 0x0073 }
            boolean r4 = r4.equals(r7)     // Catch:{ all -> 0x0073 }
            if (r4 == 0) goto L_0x0050
            java.lang.String r4 = r0.zzb()     // Catch:{ all -> 0x0073 }
            r5.zze(r4)     // Catch:{ all -> 0x0073 }
            r5.refresh()     // Catch:{ all -> 0x0073 }
            goto L_0x002b
        L_0x0050:
            java.lang.String r4 = r5.zzb()     // Catch:{ all -> 0x0073 }
            if (r4 == 0) goto L_0x002b
            r5.zze(r3)     // Catch:{ all -> 0x0073 }
            r5.refresh()     // Catch:{ all -> 0x0073 }
            goto L_0x002b
        L_0x005d:
            java.util.concurrent.ConcurrentMap r0 = r6.zzf     // Catch:{ all -> 0x0073 }
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x0073 }
            com.google.android.gms.tagmanager.zzz r7 = (com.google.android.gms.tagmanager.zzz) r7     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x006d
            r7.zze(r3)     // Catch:{ all -> 0x0073 }
            r7.refresh()     // Catch:{ all -> 0x0073 }
        L_0x006d:
            monitor-exit(r6)
            return r1
        L_0x006f:
            throw r3     // Catch:{ all -> 0x0073 }
        L_0x0070:
            r7 = 0
            monitor-exit(r6)
            return r7
        L_0x0073:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.TagManager.zzd(android.net.Uri):boolean");
    }

    @NonNull
    public PendingResult<ContainerHolder> loadContainerDefaultOnly(@NonNull String str, int i10, @NonNull Handler handler) {
        zzak zzak = new zzak(this.zzc, this, handler.getLooper(), str, i10, this.zzg);
        zzak.zzl();
        return zzak;
    }

    @NonNull
    public PendingResult<ContainerHolder> loadContainerPreferFresh(@NonNull String str, int i10, @NonNull Handler handler) {
        zzak zzak = new zzak(this.zzc, this, handler.getLooper(), str, i10, this.zzg);
        zzak.zzm();
        return zzak;
    }

    @NonNull
    public PendingResult<ContainerHolder> loadContainerPreferNonDefault(@NonNull String str, int i10, @NonNull Handler handler) {
        zzak zzak = new zzak(this.zzc, this, handler.getLooper(), str, i10, this.zzg);
        zzak.zzn();
        return zzak;
    }
}
