package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.util.Map;

public final class zzhd extends zzhb {
    public final int zzd;
    @Nullable
    public final String zze;
    public final Map zzf;
    public final byte[] zzg;

    public zzhd(int i10, @Nullable String str, @Nullable IOException iOException, Map map, zzgn zzgn, byte[] bArr) {
        super("Response code: " + i10, iOException, zzgn, PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, 1);
        this.zzd = i10;
        this.zze = str;
        this.zzf = map;
        this.zzg = bArr;
    }
}
