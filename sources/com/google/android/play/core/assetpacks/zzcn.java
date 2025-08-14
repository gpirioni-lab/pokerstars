package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

final class zzcn extends OutputStream {
    private final zzds zza = new zzds();
    private final File zzb;
    private final zzen zzc;
    private long zzd;
    private long zze;
    private FileOutputStream zzf;
    private zzet zzg;

    zzcn(File file, zzen zzen) {
        this.zzb = file;
        this.zzc = zzen;
    }

    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        while (i11 > 0) {
            if (this.zzd == 0 && this.zze == 0) {
                int zzb2 = this.zza.zzb(bArr, i10, i11);
                if (zzb2 != -1) {
                    i10 += zzb2;
                    i11 -= zzb2;
                    zzet zzc2 = this.zza.zzc();
                    this.zzg = zzc2;
                    if (zzc2.zzd()) {
                        this.zzd = 0;
                        this.zzc.zzl(this.zzg.zzf(), 0, this.zzg.zzf().length);
                        this.zze = (long) this.zzg.zzf().length;
                    } else if (!this.zzg.zzh() || this.zzg.zzg()) {
                        byte[] zzf2 = this.zzg.zzf();
                        this.zzc.zzl(zzf2, 0, zzf2.length);
                        this.zzd = this.zzg.zzb();
                    } else {
                        this.zzc.zzj(this.zzg.zzf());
                        File file = new File(this.zzb, this.zzg.zzc());
                        file.getParentFile().mkdirs();
                        this.zzd = this.zzg.zzb();
                        this.zzf = new FileOutputStream(file);
                    }
                } else {
                    return;
                }
            }
            if (!this.zzg.zzg()) {
                if (this.zzg.zzd()) {
                    this.zzc.zze(this.zze, bArr, i10, i11);
                    this.zze += (long) i11;
                    i12 = i11;
                } else if (this.zzg.zzh()) {
                    i12 = (int) Math.min((long) i11, this.zzd);
                    this.zzf.write(bArr, i10, i12);
                    long j10 = this.zzd - ((long) i12);
                    this.zzd = j10;
                    if (j10 == 0) {
                        this.zzf.close();
                    }
                } else {
                    i12 = (int) Math.min((long) i11, this.zzd);
                    int length = this.zzg.zzf().length;
                    this.zzc.zze((((long) length) + this.zzg.zzb()) - this.zzd, bArr, i10, i12);
                    this.zzd -= (long) i12;
                }
                i10 += i12;
                i11 -= i12;
            }
        }
    }
}
