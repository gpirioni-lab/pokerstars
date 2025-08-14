package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.b;
import androidx.work.c;
import androidx.work.e;
import androidx.work.q;
import androidx.work.r;
import androidx.work.z;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzcaa;

@KeepForSdk
public class WorkManagerUtil extends zzbq {
    private static void zzb(Context context) {
        try {
            z.g(context.getApplicationContext(), new b.C0108b().a());
        } catch (IllegalStateException unused) {
        }
    }

    public final void zze(@NonNull IObjectWrapper iObjectWrapper) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb(context);
        try {
            z f10 = z.f(context);
            f10.a("offline_ping_sender_work");
            f10.b((r) ((r.a) ((r.a) new r.a(OfflinePingSender.class).j(new c.a().b(q.CONNECTED).a())).a("offline_ping_sender_work")).b());
        } catch (IllegalStateException e10) {
            zzcaa.zzk("Failed to instantiate WorkManager.", e10);
        }
    }

    public final boolean zzf(@NonNull IObjectWrapper iObjectWrapper, @NonNull String str, @NonNull String str2) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb(context);
        c a10 = new c.a().b(q.CONNECTED).a();
        try {
            z.f(context).b((r) ((r.a) ((r.a) ((r.a) new r.a(OfflineNotificationPoster.class).j(a10)).m(new e.a().h("uri", str).h("gws_query_id", str2).a())).a("offline_notification_work")).b());
            return true;
        } catch (IllegalStateException e10) {
            zzcaa.zzk("Failed to instantiate WorkManager.", e10);
            return false;
        }
    }
}
