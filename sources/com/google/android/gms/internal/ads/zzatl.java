package com.google.android.gms.internal.ads;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class zzatl {
    protected static final String zza = "zzatl";
    private final zzary zzb;
    private final String zzc;
    private final String zzd;
    private volatile Method zze = null;
    private final Class[] zzf;
    private final CountDownLatch zzg = new CountDownLatch(1);

    public zzatl(zzary zzary, String str, String str2, Class... clsArr) {
        this.zzb = zzary;
        this.zzc = str;
        this.zzd = str2;
        this.zzf = clsArr;
        zzary.zzk().submit(new zzatk(this));
    }

    static /* bridge */ /* synthetic */ void zzb(zzatl zzatl) {
        CountDownLatch countDownLatch;
        try {
            zzary zzary = zzatl.zzb;
            Class<?> loadClass = zzary.zzi().loadClass(zzatl.zzc(zzary.zzu(), zzatl.zzc));
            if (loadClass == null) {
                countDownLatch = zzatl.zzg;
            } else {
                zzatl.zze = loadClass.getMethod(zzatl.zzc(zzatl.zzb.zzu(), zzatl.zzd), zzatl.zzf);
                if (zzatl.zze == null) {
                    countDownLatch = zzatl.zzg;
                }
                countDownLatch = zzatl.zzg;
            }
        } catch (zzarc | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException unused) {
        } catch (NullPointerException unused2) {
            countDownLatch = zzatl.zzg;
        } catch (Throwable th2) {
            zzatl.zzg.countDown();
            throw th2;
        }
        countDownLatch.countDown();
    }

    private final String zzc(byte[] bArr, String str) throws zzarc, UnsupportedEncodingException {
        return new String(this.zzb.zze().zzb(bArr, str), WebComponentsConstants.UTF_8);
    }

    public final Method zza() {
        if (this.zze != null) {
            return this.zze;
        }
        try {
            if (!this.zzg.await(2, TimeUnit.SECONDS)) {
                return null;
            }
            return this.zze;
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
