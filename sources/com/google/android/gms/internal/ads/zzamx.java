package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.i18n.LocalizedMessage;

public abstract class zzamx implements zzamy {
    private static final Logger zzb = Logger.getLogger(zzamx.class.getName());
    final ThreadLocal zza = new zzamw(this);

    public abstract zzanb zza(String str, byte[] bArr, String str2);

    public final zzanb zzb(zzgyf zzgyf, zzanc zzanc) throws IOException {
        int zza2;
        long j10;
        String str;
        long zzb2 = zzgyf.zzb();
        ((ByteBuffer) this.zza.get()).rewind().limit(8);
        do {
            zza2 = zzgyf.zza((ByteBuffer) this.zza.get());
            if (zza2 == 8) {
                ((ByteBuffer) this.zza.get()).rewind();
                long zze = zzana.zze((ByteBuffer) this.zza.get());
                byte[] bArr = null;
                if (zze >= 8 || zze <= 1) {
                    byte[] bArr2 = new byte[4];
                    ((ByteBuffer) this.zza.get()).get(bArr2);
                    try {
                        String str2 = new String(bArr2, LocalizedMessage.DEFAULT_ENCODING);
                        if (zze == 1) {
                            ((ByteBuffer) this.zza.get()).limit(16);
                            zzgyf.zza((ByteBuffer) this.zza.get());
                            ((ByteBuffer) this.zza.get()).position(8);
                            j10 = zzana.zzf((ByteBuffer) this.zza.get()) - 16;
                        } else if (zze == 0) {
                            j10 = zzgyf.zzc() - zzgyf.zzb();
                        } else {
                            j10 = zze - 8;
                        }
                        if ("uuid".equals(str2)) {
                            ((ByteBuffer) this.zza.get()).limit(((ByteBuffer) this.zza.get()).limit() + 16);
                            zzgyf.zza((ByteBuffer) this.zza.get());
                            bArr = new byte[16];
                            for (int position = ((ByteBuffer) this.zza.get()).position() - 16; position < ((ByteBuffer) this.zza.get()).position(); position++) {
                                bArr[position - (((ByteBuffer) this.zza.get()).position() - 16)] = ((ByteBuffer) this.zza.get()).get(position);
                            }
                            j10 -= 16;
                        }
                        long j11 = j10;
                        if (zzanc instanceof zzanb) {
                            str = ((zzanb) zzanc).zza();
                        } else {
                            str = "";
                        }
                        zzanb zza3 = zza(str2, bArr, str);
                        zza3.zzc(zzanc);
                        ((ByteBuffer) this.zza.get()).rewind();
                        zza3.zzb(zzgyf, (ByteBuffer) this.zza.get(), j11, this);
                        return zza3;
                    } catch (UnsupportedEncodingException e10) {
                        throw new RuntimeException(e10);
                    }
                } else {
                    Logger logger = zzb;
                    Level level = Level.SEVERE;
                    StringBuilder sb2 = new StringBuilder(80);
                    sb2.append("Plausibility check failed: size < 8 (size = ");
                    sb2.append(zze);
                    sb2.append("). Stop parsing!");
                    logger.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb2.toString());
                    return null;
                }
            }
        } while (zza2 >= 0);
        zzgyf.zze(zzb2);
        throw new EOFException();
    }
}
