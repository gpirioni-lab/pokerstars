package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class zzgb extends zzgc {
    private final AssetManager zza;
    @Nullable
    private Uri zzb;
    @Nullable
    private InputStream zzc;
    private long zzd;
    private boolean zze;

    public zzgb(Context context) {
        super(false);
        this.zza = context.getAssets();
    }

    public final int zza(byte[] bArr, int i10, int i11) throws zzga {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.zzd;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, (long) i11);
            } catch (IOException e10) {
                throw new zzga(e10, 2000);
            }
        }
        InputStream inputStream = this.zzc;
        int i12 = zzfk.zza;
        int read = inputStream.read(bArr, i10, i11);
        if (read == -1) {
            return -1;
        }
        long j11 = this.zzd;
        if (j11 != -1) {
            this.zzd = j11 - ((long) read);
        }
        zzg(read);
        return read;
    }

    public final long zzb(zzgn zzgn) throws zzga {
        int i10;
        try {
            Uri uri = zzgn.zza;
            this.zzb = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            zzi(zzgn);
            InputStream open = this.zza.open(path, 1);
            this.zzc = open;
            if (open.skip(zzgn.zzf) >= zzgn.zzf) {
                long j10 = zzgn.zzg;
                if (j10 != -1) {
                    this.zzd = j10;
                } else {
                    long available = (long) this.zzc.available();
                    this.zzd = available;
                    if (available == 2147483647L) {
                        this.zzd = -1;
                    }
                }
                this.zze = true;
                zzj(zzgn);
                return this.zzd;
            }
            throw new zzga((Throwable) null, 2008);
        } catch (zzga e10) {
            throw e10;
        } catch (IOException e11) {
            if (true != (e11 instanceof FileNotFoundException)) {
                i10 = 2000;
            } else {
                i10 = PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND;
            }
            throw new zzga(e11, i10);
        }
    }

    @Nullable
    public final Uri zzc() {
        return this.zzb;
    }

    public final void zzd() throws zzga {
        this.zzb = null;
        try {
            InputStream inputStream = this.zzc;
            if (inputStream != null) {
                inputStream.close();
            }
            this.zzc = null;
            if (this.zze) {
                this.zze = false;
                zzh();
            }
        } catch (IOException e10) {
            throw new zzga(e10, 2000);
        } catch (Throwable th2) {
            this.zzc = null;
            if (this.zze) {
                this.zze = false;
                zzh();
            }
            throw th2;
        }
    }
}
