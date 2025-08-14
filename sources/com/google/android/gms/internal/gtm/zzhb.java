package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.util.Map;

@VisibleForTesting
final class zzhb {
    private final long zza;
    private final long zzb;
    private String zzc;
    private String zzd;
    private Map zze;
    private String zzf;

    zzhb(long j10, long j11, long j12) {
        this.zza = j10;
        this.zzb = j12;
    }

    /* access modifiers changed from: package-private */
    public final long zza() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final long zzb() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final String zzc() {
        return this.zzf;
    }

    /* access modifiers changed from: package-private */
    public final String zzd() {
        return this.zzd;
    }

    /* access modifiers changed from: package-private */
    public final String zze() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final Map zzf() {
        return this.zze;
    }

    /* access modifiers changed from: package-private */
    public final void zzg(String str) {
        this.zzf = str;
    }

    /* access modifiers changed from: package-private */
    public final void zzh(Map map) {
        this.zze = map;
    }

    /* access modifiers changed from: package-private */
    public final void zzi(String str) {
        this.zzd = str;
    }

    /* access modifiers changed from: package-private */
    public final void zzj(String str) {
        if (str != null && !TextUtils.isEmpty(str.trim())) {
            this.zzc = str;
        }
    }
}
