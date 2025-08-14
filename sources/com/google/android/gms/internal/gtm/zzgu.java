package com.google.android.gms.internal.gtm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.remotedata.RemoteData;
import java.util.Random;

@ShowFirstParty
public final class zzgu {
    private final Context zza;
    private final Random zzb;
    private final String zzc;

    public zzgu(Context context, String str) {
        Random random = new Random();
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzc = (String) Preconditions.checkNotNull(str);
        this.zzb = random;
    }

    private final long zzg(long j10, long j11) {
        SharedPreferences zzh = zzh();
        long max = Math.max(0, zzh.getLong("FORBIDDEN_COUNT", 0));
        return (long) (this.zzb.nextFloat() * ((float) (j10 + ((long) ((((float) max) / ((float) ((max + Math.max(0, zzh.getLong("SUCCESSFUL_COUNT", 0))) + 1))) * ((float) (j11 - j10)))))));
    }

    private final SharedPreferences zzh() {
        return this.zza.getSharedPreferences("v5_gtmContainerRefreshPolicy_".concat(String.valueOf(this.zzc)), 0);
    }

    public final long zza() {
        if (Math.max(0, zzh().getLong("FORBIDDEN_COUNT", 0)) == 0) {
            return 0;
        }
        return zzg(RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS, AudienceOverridesProvider.EXPIRY_MS) + RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
    }

    public final long zzb() {
        return zzg(7200000, 259200000) + 43200000;
    }

    public final long zzc() {
        return zzg(AudienceOverridesProvider.EXPIRY_MS, 86400000) + 3600000;
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zzd() {
        long j10;
        SharedPreferences zzh = zzh();
        long j11 = zzh.getLong("FORBIDDEN_COUNT", 0);
        long j12 = zzh.getLong("SUCCESSFUL_COUNT", 0);
        SharedPreferences.Editor edit = zzh.edit();
        if (j11 == 0) {
            j10 = 3;
        } else {
            j10 = Math.min(10, j11 + 1);
        }
        long max = Math.max(0, Math.min(j12, 10 - j10));
        edit.putLong("FORBIDDEN_COUNT", j10);
        edit.putLong("SUCCESSFUL_COUNT", max);
        edit.apply();
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zze() {
        SharedPreferences zzh = zzh();
        long j10 = zzh.getLong("SUCCESSFUL_COUNT", 0);
        long j11 = zzh.getLong("FORBIDDEN_COUNT", 0);
        long min = Math.min(10, j10 + 1);
        long max = Math.max(0, Math.min(j11, 10 - min));
        SharedPreferences.Editor edit = zzh.edit();
        edit.putLong("SUCCESSFUL_COUNT", min);
        edit.putLong("FORBIDDEN_COUNT", max);
        edit.apply();
    }

    public final boolean zzf() {
        if (Math.max(0, zzh().getLong("FORBIDDEN_COUNT", 0)) > 0) {
            return true;
        }
        return false;
    }
}
