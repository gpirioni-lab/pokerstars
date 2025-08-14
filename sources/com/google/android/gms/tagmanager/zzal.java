package com.google.android.gms.tagmanager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.urbanairship.audience.AudienceOverridesProvider;
import java.util.Random;

@ShowFirstParty
public final class zzal {
    private final Context zza;
    private final Random zzb;
    private final String zzc;

    public zzal(Context context, String str) {
        Random random = new Random();
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzc = (String) Preconditions.checkNotNull(str);
        this.zzb = random;
    }

    private final long zze(long j10, long j11) {
        SharedPreferences zzf = zzf();
        long max = Math.max(0, zzf.getLong("FORBIDDEN_COUNT", 0));
        return (long) (this.zzb.nextFloat() * ((float) (j10 + ((long) ((((float) max) / ((float) ((max + Math.max(0, zzf.getLong("SUCCESSFUL_COUNT", 0))) + 1))) * ((float) (j11 - j10)))))));
    }

    private final SharedPreferences zzf() {
        return this.zza.getSharedPreferences("_gtmContainerRefreshPolicy_".concat(String.valueOf(this.zzc)), 0);
    }

    public final long zza() {
        return zze(7200000, 259200000) + 43200000;
    }

    public final long zzb() {
        return zze(AudienceOverridesProvider.EXPIRY_MS, 86400000) + 3600000;
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zzc() {
        long j10;
        SharedPreferences zzf = zzf();
        long j11 = zzf.getLong("FORBIDDEN_COUNT", 0);
        long j12 = zzf.getLong("SUCCESSFUL_COUNT", 0);
        SharedPreferences.Editor edit = zzf.edit();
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
    public final void zzd() {
        SharedPreferences zzf = zzf();
        long j10 = zzf.getLong("SUCCESSFUL_COUNT", 0);
        long j11 = zzf.getLong("FORBIDDEN_COUNT", 0);
        long min = Math.min(10, j10 + 1);
        long max = Math.max(0, Math.min(j11, 10 - min));
        SharedPreferences.Editor edit = zzf.edit();
        edit.putLong("SUCCESSFUL_COUNT", min);
        edit.putLong("FORBIDDEN_COUNT", max);
        edit.apply();
    }
}
