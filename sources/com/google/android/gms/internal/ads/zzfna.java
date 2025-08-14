package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

public final class zzfna {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzfnb zzc;
    private final zzflc zzd;
    private final zzfkx zze;
    @Nullable
    private zzfmp zzf;
    private final Object zzg = new Object();

    public zzfna(@NonNull Context context, @NonNull zzfnb zzfnb, @NonNull zzflc zzflc, @NonNull zzfkx zzfkx) {
        this.zzb = context;
        this.zzc = zzfnb;
        this.zzd = zzflc;
        this.zze = zzfkx;
    }

    private final synchronized Class zzd(@NonNull zzfmq zzfmq) throws zzfmz {
        String zzk = zzfmq.zza().zzk();
        HashMap hashMap = zza;
        Class cls = (Class) hashMap.get(zzk);
        if (cls != null) {
            return cls;
        }
        try {
            if (this.zze.zza(zzfmq.zzc())) {
                File zzb2 = zzfmq.zzb();
                if (!zzb2.exists()) {
                    zzb2.mkdirs();
                }
                Class<?> loadClass = new DexClassLoader(zzfmq.zzc().getAbsolutePath(), zzb2.getAbsolutePath(), (String) null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                hashMap.put(zzk, loadClass);
                return loadClass;
            }
            throw new zzfmz(2026, "VM did not pass signature verification");
        } catch (GeneralSecurityException e10) {
            throw new zzfmz(2026, (Throwable) e10);
        } catch (ClassNotFoundException | IllegalArgumentException | SecurityException e11) {
            throw new zzfmz(2008, e11);
        }
    }

    @Nullable
    public final zzflf zza() {
        zzfmp zzfmp;
        synchronized (this.zzg) {
            zzfmp = this.zzf;
        }
        return zzfmp;
    }

    @Nullable
    public final zzfmq zzb() {
        synchronized (this.zzg) {
            zzfmp zzfmp = this.zzf;
            if (zzfmp == null) {
                return null;
            }
            zzfmq zzf2 = zzfmp.zzf();
            return zzf2;
        }
    }

    public final boolean zzc(@NonNull zzfmq zzfmq) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Class zzd2 = zzd(zzfmq);
            zzfmp zzfmp = new zzfmp(zzd2.getDeclaredConstructor(new Class[]{Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE}).newInstance(new Object[]{this.zzb, "msa-r", zzfmq.zze(), null, new Bundle(), 2}), zzfmq, this.zzc, this.zzd);
            if (zzfmp.zzh()) {
                int zze2 = zzfmp.zze();
                if (zze2 == 0) {
                    synchronized (this.zzg) {
                        zzfmp zzfmp2 = this.zzf;
                        if (zzfmp2 != null) {
                            try {
                                zzfmp2.zzg();
                            } catch (zzfmz e10) {
                                this.zzd.zzc(e10.zza(), -1, e10);
                            }
                        }
                        this.zzf = zzfmp;
                    }
                    this.zzd.zzd(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, System.currentTimeMillis() - currentTimeMillis);
                    return true;
                }
                throw new zzfmz((int) PlaybackException.ERROR_CODE_DECODER_INIT_FAILED, "ci: " + zze2);
            }
            throw new zzfmz(4000, "init failed");
        } catch (Exception e11) {
            throw new zzfmz((int) PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, (Throwable) e11);
        } catch (zzfmz e12) {
            this.zzd.zzc(e12.zza(), System.currentTimeMillis() - currentTimeMillis, e12);
            return false;
        } catch (Exception e13) {
            this.zzd.zzc(4010, System.currentTimeMillis() - currentTimeMillis, e13);
            return false;
        }
    }
}
