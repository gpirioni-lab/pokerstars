package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.HashMap;
import java.util.Map;
import p9.c;

final class zzfmp implements zzflf {
    private final Object zza;
    private final zzfmq zzb;
    private final zzfnb zzc;
    private final zzflc zzd;

    zzfmp(@NonNull Object obj, @NonNull zzfmq zzfmq, @NonNull zzfnb zzfnb, @NonNull zzflc zzflc) {
        this.zza = obj;
        this.zzb = zzfmq;
        this.zzc = zzfnb;
        this.zzd = zzflc;
    }

    @Nullable
    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzape zza2 = zzapf.zza();
        zza2.zzc(5);
        zza2.zza(zzgqi.zzv(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzapf) zza2.zzal()).zzax(), 11);
    }

    @Nullable
    private final synchronized byte[] zzj(Map map, Map map2) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e10) {
            this.zzd.zzc(PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, System.currentTimeMillis() - currentTimeMillis, e10);
            return null;
        }
        return (byte[]) this.zza.getClass().getDeclaredMethod("xss", new Class[]{Map.class, Map.class}).invoke(this.zza, new Object[]{null, map2});
    }

    @Nullable
    public final synchronized String zza(Context context, String str, String str2, View view, Activity activity) {
        Map zza2;
        zza2 = this.zzc.zza();
        zza2.put("f", c.f27618a);
        zza2.put("ctx", context);
        zza2.put("cs", str2);
        zza2.put("aid", (Object) null);
        zza2.put(Promotion.ACTION_VIEW, view);
        zza2.put("act", activity);
        return zzi(zzj((Map) null, zza2));
    }

    @Nullable
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map zzc2;
        zzc2 = this.zzc.zzc();
        zzc2.put("f", "v");
        zzc2.put("ctx", context);
        zzc2.put("aid", (Object) null);
        zzc2.put(Promotion.ACTION_VIEW, view);
        zzc2.put("act", activity);
        return zzi(zzj((Map) null, zzc2));
    }

    @Nullable
    public final synchronized String zzc(Context context, String str) {
        Map zzb2;
        zzb2 = this.zzc.zzb();
        zzb2.put("f", "q");
        zzb2.put("ctx", context);
        zzb2.put("aid", (Object) null);
        return zzi(zzj((Map) null, zzb2));
    }

    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzfmz {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put("t", new Throwable());
            hashMap.put("aid", (Object) null);
            hashMap.put("evt", motionEvent);
            this.zza.getClass().getDeclaredMethod("he", new Class[]{Map.class}).invoke(this.zza, new Object[]{hashMap});
            this.zzd.zzd(3003, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e10) {
            throw new zzfmz((int) PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND, (Throwable) e10);
        }
    }

    public final synchronized int zze() throws zzfmz {
        try {
        } catch (Exception e10) {
            throw new zzfmz((int) PlaybackException.ERROR_CODE_IO_NO_PERMISSION, (Throwable) e10);
        }
        return ((Integer) this.zza.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(this.zza, new Object[0])).intValue();
    }

    /* access modifiers changed from: package-private */
    public final zzfmq zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() throws zzfmz {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.zza.getClass().getDeclaredMethod("close", new Class[0]).invoke(this.zza, new Object[0]);
            this.zzd.zzd(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e10) {
            throw new zzfmz((int) PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE, (Throwable) e10);
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzh() throws zzfmz {
        try {
        } catch (Exception e10) {
            throw new zzfmz((int) PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, (Throwable) e10);
        }
        return ((Boolean) this.zza.getClass().getDeclaredMethod("init", new Class[0]).invoke(this.zza, new Object[0])).booleanValue();
    }
}
