package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class zzflv {
    private final Context zza;
    private final Executor zzb;
    private final zzflc zzc;
    private final zzfle zzd;
    private final zzflu zze;
    private final zzflu zzf;
    private Task zzg;
    private Task zzh;

    @VisibleForTesting
    zzflv(Context context, Executor executor, zzflc zzflc, zzfle zzfle, zzfls zzfls, zzflt zzflt) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzflc;
        this.zzd = zzfle;
        this.zze = zzfls;
        this.zzf = zzflt;
    }

    public static zzflv zze(@NonNull Context context, @NonNull Executor executor, @NonNull zzflc zzflc, @NonNull zzfle zzfle) {
        zzflv zzflv = new zzflv(context, executor, zzflc, zzfle, new zzfls(), new zzflt());
        if (zzflv.zzd.zzd()) {
            zzflv.zzg = zzflv.zzh(new zzflp(zzflv));
        } else {
            zzflv.zzg = Tasks.forResult(zzflv.zze.zza());
        }
        zzflv.zzh = zzflv.zzh(new zzflq(zzflv));
        return zzflv;
    }

    private static zzaos zzg(@NonNull Task task, @NonNull zzaos zzaos) {
        if (!task.isSuccessful()) {
            return zzaos;
        }
        return (zzaos) task.getResult();
    }

    private final Task zzh(@NonNull Callable callable) {
        return Tasks.call(this.zzb, callable).addOnFailureListener(this.zzb, (OnFailureListener) new zzflr(this));
    }

    public final zzaos zza() {
        return zzg(this.zzg, this.zze.zza());
    }

    public final zzaos zzb() {
        return zzg(this.zzh, this.zzf.zza());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzaos zzc() throws Exception {
        Context context = this.zza;
        zzanv zza2 = zzaos.zza();
        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
        String id2 = advertisingIdInfo.getId();
        if (id2 != null && id2.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
            UUID fromString = UUID.fromString(id2);
            byte[] bArr = new byte[16];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.putLong(fromString.getMostSignificantBits());
            wrap.putLong(fromString.getLeastSignificantBits());
            id2 = Base64.encodeToString(bArr, 11);
        }
        if (id2 != null) {
            zza2.zzs(id2);
            zza2.zzr(advertisingIdInfo.isLimitAdTrackingEnabled());
            zza2.zzab(6);
        }
        return (zzaos) zza2.zzal();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzaos zzd() throws Exception {
        Context context = this.zza;
        return zzflk.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        this.zzc.zzc(2025, -1, exc);
    }
}
