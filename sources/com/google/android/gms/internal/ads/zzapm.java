package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import com.plaid.internal.f;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

final class zzapm {
    static boolean zza = false;
    static final CountDownLatch zzb = new CountDownLatch(1);
    public static final /* synthetic */ int zzc = 0;
    /* access modifiers changed from: private */
    public static MessageDigest zzd;
    private static final Object zze = new Object();
    private static final Object zzf = new Object();

    static String zza(byte[] bArr, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        byte[] bArr2;
        Vector zzb2 = zzb(bArr, 255);
        if (zzb2 == null || zzb2.isEmpty()) {
            bArr2 = zzg(zzf(4096).zzax(), str, true);
        } else {
            zzape zza2 = zzapf.zza();
            int size = zzb2.size();
            for (int i10 = 0; i10 < size; i10++) {
                zza2.zza(zzgqi.zzv(zzg((byte[]) zzb2.get(i10), str, false), 0, 256));
            }
            byte[] zze2 = zze(bArr);
            zzgqi zzgqi = zzgqi.zzb;
            zza2.zzb(zzgqi.zzv(zze2, 0, zze2.length));
            bArr2 = ((zzapf) zza2.zzal()).zzax();
        }
        return zzapi.zza(bArr2, true);
    }

    static Vector zzb(byte[] bArr, int i10) {
        int length = bArr.length;
        if (length <= 0) {
            return null;
        }
        int i11 = length + 254;
        Vector vector = new Vector();
        int i12 = 0;
        while (i12 < i11 / 255) {
            int i13 = i12 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i13 > 255) {
                    length2 = i13 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i13, length2));
                i12++;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    static void zzd() {
        synchronized (zzf) {
            if (!zza) {
                zza = true;
                new Thread(new zzapl((zzapk) null)).start();
            }
        }
    }

    public static byte[] zze(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] digest;
        synchronized (zze) {
            zzd();
            MessageDigest messageDigest = null;
            try {
                if (zzb.await(2, TimeUnit.SECONDS)) {
                    MessageDigest messageDigest2 = zzd;
                    if (messageDigest2 != null) {
                        messageDigest = messageDigest2;
                    }
                }
            } catch (InterruptedException unused) {
            }
            if (messageDigest != null) {
                messageDigest.reset();
                messageDigest.update(bArr);
                digest = zzd.digest();
            } else {
                throw new NoSuchAlgorithmException("Cannot compute hash");
            }
        }
        return digest;
    }

    static zzaos zzf(int i10) {
        zzanv zza2 = zzaos.zza();
        zza2.zzD(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
        return (zzaos) zza2.zzal();
    }

    private static byte[] zzg(byte[] bArr, String str, boolean z10) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        int i10;
        byte[] bArr2;
        int length = bArr.length;
        if (true != z10) {
            i10 = 255;
        } else {
            i10 = f.SDK_ASSET_ILLUSTRATION_MD_ERROR_ATTEMPT_03_VALUE;
        }
        if (length > i10) {
            bArr = zzf(4096).zzax();
        }
        int length2 = bArr.length;
        if (length2 < i10) {
            byte[] bArr3 = new byte[(i10 - length2)];
            new SecureRandom().nextBytes(bArr3);
            bArr2 = ByteBuffer.allocate(i10 + 1).put((byte) length2).put(bArr).put(bArr3).array();
        } else {
            bArr2 = ByteBuffer.allocate(i10 + 1).put((byte) length2).put(bArr).array();
        }
        if (z10) {
            bArr2 = ByteBuffer.allocate(256).put(zze(bArr2)).put(bArr2).array();
        }
        byte[] bArr4 = new byte[256];
        zzapn[] zzapnArr = new zzaqm().zzcG;
        int length3 = zzapnArr.length;
        for (int i11 = 0; i11 < 12; i11++) {
            zzapnArr[i11].zza(bArr2, bArr4);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzapg(str.getBytes(WebComponentsConstants.UTF_8)).zza(bArr4);
        }
        return bArr4;
    }
}
