package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

public class zzhb extends zzgj {
    public final zzgn zzb;
    public final int zzc;

    public zzhb(zzgn zzgn, int i10, int i11) {
        super(zzb(2008, 1));
        this.zzb = zzgn;
        this.zzc = 1;
    }

    public static zzhb zza(IOException iOException, zzgn zzgn, int i10) {
        String message = iOException.getMessage();
        boolean z10 = iOException instanceof SocketTimeoutException;
        int i11 = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
        if (z10) {
            i11 = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else if (message != null && zzfqo.zza(message).matches("cleartext.*not permitted.*")) {
            i11 = PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED;
        }
        if (i11 == 2007) {
            return new zzha(iOException, zzgn);
        }
        return new zzhb(iOException, zzgn, i11, i10);
    }

    private static int zzb(int i10, int i11) {
        if (i10 != 2000) {
            return i10;
        }
        if (i11 != 1) {
            return 2000;
        }
        return PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
    }

    public zzhb(IOException iOException, zzgn zzgn, int i10, int i11) {
        super((Throwable) iOException, zzb(i10, i11));
        this.zzb = zzgn;
        this.zzc = i11;
    }

    public zzhb(String str, zzgn zzgn, int i10, int i11) {
        super(str, zzb(i10, i11));
        this.zzb = zzgn;
        this.zzc = i11;
    }

    public zzhb(String str, @Nullable IOException iOException, zzgn zzgn, int i10, int i11) {
        super(str, iOException, zzb(i10, i11));
        this.zzb = zzgn;
        this.zzc = i11;
    }
}
