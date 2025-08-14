package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

final class zzapl implements Runnable {
    private zzapl() {
    }

    /* synthetic */ zzapl(zzapk zzapk) {
    }

    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzapm.zzd = MessageDigest.getInstance("MD5");
            countDownLatch = zzapm.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzapm.zzb;
        } catch (Throwable th2) {
            zzapm.zzb.countDown();
            throw th2;
        }
        countDownLatch.countDown();
    }
}
