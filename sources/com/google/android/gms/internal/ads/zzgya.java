package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

public abstract class zzgya implements zzanb {
    private static final zzgyl zza = zzgyl.zzb(zzgya.class);
    protected final String zzb;
    boolean zzc;
    boolean zzd;
    long zze;
    long zzf = -1;
    zzgyf zzg;
    private zzanc zzh;
    private ByteBuffer zzi;
    private ByteBuffer zzj = null;

    protected zzgya(String str) {
        this.zzb = str;
        this.zzd = true;
        this.zzc = true;
    }

    private final synchronized void zzd() {
        String str;
        if (!this.zzd) {
            try {
                zzgyl zzgyl = zza;
                String str2 = this.zzb;
                if (str2.length() != 0) {
                    str = "mem mapping ".concat(str2);
                } else {
                    str = new String("mem mapping ");
                }
                zzgyl.zza(str);
                this.zzi = this.zzg.zzd(this.zze, this.zzf);
                this.zzd = true;
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final String zza() {
        return this.zzb;
    }

    public final void zzb(zzgyf zzgyf, ByteBuffer byteBuffer, long j10, zzamy zzamy) throws IOException {
        this.zze = zzgyf.zzb();
        byteBuffer.remaining();
        this.zzf = j10;
        this.zzg = zzgyf;
        zzgyf.zze(zzgyf.zzb() + j10);
        this.zzd = false;
        this.zzc = false;
        zzg();
    }

    public final void zzc(zzanc zzanc) {
        this.zzh = zzanc;
    }

    /* access modifiers changed from: protected */
    public abstract void zzf(ByteBuffer byteBuffer);

    public final synchronized void zzg() {
        String str;
        zzd();
        zzgyl zzgyl = zza;
        String str2 = this.zzb;
        if (str2.length() != 0) {
            str = "parsing details of ".concat(str2);
        } else {
            str = new String("parsing details of ");
        }
        zzgyl.zza(str);
        ByteBuffer byteBuffer = this.zzi;
        if (byteBuffer != null) {
            this.zzc = true;
            byteBuffer.rewind();
            zzf(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                this.zzj = byteBuffer.slice();
            }
            this.zzi = null;
        }
    }
}
