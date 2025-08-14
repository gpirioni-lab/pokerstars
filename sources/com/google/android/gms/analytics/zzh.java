package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@VisibleForTesting
public final class zzh {
    private final zzk zza;
    private final Clock zzb;
    private boolean zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private final Map zzj;
    private final List zzk;

    zzh(zzh zzh2) {
        this.zza = zzh2.zza;
        this.zzb = zzh2.zzb;
        this.zzd = zzh2.zzd;
        this.zze = zzh2.zze;
        this.zzf = zzh2.zzf;
        this.zzg = zzh2.zzg;
        this.zzh = zzh2.zzh;
        this.zzk = new ArrayList(zzh2.zzk);
        this.zzj = new HashMap(zzh2.zzj.size());
        for (Map.Entry entry : zzh2.zzj.entrySet()) {
            zzj zzn = zzn((Class) entry.getKey());
            ((zzj) entry.getValue()).zzc(zzn);
            this.zzj.put((Class) entry.getKey(), zzn);
        }
    }

    @TargetApi(19)
    private static zzj zzn(Class cls) {
        try {
            return (zzj) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e10) {
            if (e10 instanceof InstantiationException) {
                throw new IllegalArgumentException("dataType doesn't have default constructor", e10);
            } else if (e10 instanceof IllegalAccessException) {
                throw new IllegalArgumentException("dataType default constructor is not accessible", e10);
            } else if (e10 instanceof ReflectiveOperationException) {
                throw new IllegalArgumentException("Linkage exception", e10);
            } else {
                throw new RuntimeException(e10);
            }
        }
    }

    @VisibleForTesting
    public final long zza() {
        return this.zzd;
    }

    @VisibleForTesting
    public final zzj zzb(Class cls) {
        zzj zzj2 = (zzj) this.zzj.get(cls);
        if (zzj2 != null) {
            return zzj2;
        }
        zzj zzn = zzn(cls);
        this.zzj.put(cls, zzn);
        return zzn;
    }

    @VisibleForTesting
    @Nullable
    public final zzj zzc(Class cls) {
        return (zzj) this.zzj.get(cls);
    }

    /* access modifiers changed from: package-private */
    public final zzk zzd() {
        return this.zza;
    }

    @VisibleForTesting
    public final Collection zze() {
        return this.zzj.values();
    }

    public final List zzf() {
        return this.zzk;
    }

    @VisibleForTesting
    public final void zzg(zzj zzj2) {
        Preconditions.checkNotNull(zzj2);
        Class<?> cls = zzj2.getClass();
        if (cls.getSuperclass() == zzj.class) {
            zzj2.zzc(zzb(cls));
            return;
        }
        throw new IllegalArgumentException();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzh() {
        this.zzi = true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzi() {
        this.zzf = this.zzb.elapsedRealtime();
        long j10 = this.zze;
        if (j10 != 0) {
            this.zzd = j10;
        } else {
            this.zzd = this.zzb.currentTimeMillis();
        }
        this.zzc = true;
    }

    @VisibleForTesting
    public final void zzj(long j10) {
        this.zze = j10;
    }

    @VisibleForTesting
    public final void zzk() {
        this.zza.zzm().zzk(this);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final boolean zzl() {
        return this.zzi;
    }

    @VisibleForTesting
    public final boolean zzm() {
        return this.zzc;
    }

    @VisibleForTesting
    zzh(zzk zzk2, Clock clock) {
        Preconditions.checkNotNull(zzk2);
        Preconditions.checkNotNull(clock);
        this.zza = zzk2;
        this.zzb = clock;
        this.zzg = 1800000;
        this.zzh = 3024000000L;
        this.zzj = new HashMap();
        this.zzk = new ArrayList();
    }
}
