package com.google.android.gms.internal.ads;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import com.google.common.base.Ascii;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

public final class zzfkx {
    @VisibleForTesting
    protected static final byte[] zza = {61, 122, Ascii.DC2, 35, 1, -102, -93, -99, -98, ISOFileInfo.A0, -29, 67, 106, -73, ISO7816.INS_GET_RESPONSE, -119, 107, -5, 79, ISO7816.INS_READ_RECORD_STAMPED, 121, -12, -34, 95, -25, ISO7816.INS_ENVELOPE, 63, ISO7816.INS_INCREASE, 108, -113, -103, 74};
    @VisibleForTesting
    protected static final byte[] zzb = {-110, -13, -34, 70, -83, 43, 97, Ascii.NAK, -44, 16, ISO7816.INS_GET_DATA, ISOFileInfo.FILE_IDENTIFIER, ISO7816.INS_DELETE_FILE, -57, ISOFileInfo.FILE_IDENTIFIER, ISOFileInfo.DATA_BYTES2, -7, 17, 102, -69, 116, ISOFileInfo.FCI_EXT, ISO7816.INS_READ_BINARY2, 43, -13, 120, 58, 55, -29, -108, 95, 83};
    private final byte[] zzc = zzb;
    private final byte[] zzd = zza;

    public final boolean zza(File file) throws GeneralSecurityException {
        try {
            X509Certificate[][] zza2 = zzakv.zza(file.getAbsolutePath());
            if (zza2.length == 1) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(zza2[0][0].getEncoded());
                if (Arrays.equals(this.zzd, digest)) {
                    return true;
                }
                if ("user".equals(Build.TYPE) || !Arrays.equals(this.zzc, digest)) {
                    return false;
                }
                return true;
            }
            throw new GeneralSecurityException("APK has more than one signature.");
        } catch (zzaks e10) {
            throw new GeneralSecurityException("Package is not signed", e10);
        } catch (IOException | RuntimeException e11) {
            throw new GeneralSecurityException("Failed to verify signatures", e11);
        }
    }
}
