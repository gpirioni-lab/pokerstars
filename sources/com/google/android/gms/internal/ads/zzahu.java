package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.UnsignedBytes;
import java.util.Arrays;
import java.util.List;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

final class zzahu extends zzahy {
    private static final byte[] zza = {79, ISO7816.INS_MANAGE_CHANNEL, 117, 115, 72, 101, 97, ISOFileInfo.FMD_BYTE};
    private static final byte[] zzb = {79, ISO7816.INS_MANAGE_CHANNEL, 117, 115, 84, 97, 103, 115};
    private boolean zzc;

    zzahu() {
    }

    public static boolean zzd(zzfb zzfb) {
        return zzk(zzfb, zza);
    }

    private static boolean zzk(zzfb zzfb, byte[] bArr) {
        if (zzfb.zza() < 8) {
            return false;
        }
        int zzc2 = zzfb.zzc();
        byte[] bArr2 = new byte[8];
        zzfb.zzC(bArr2, 0, 8);
        zzfb.zzG(zzc2);
        return Arrays.equals(bArr2, bArr);
    }

    /* access modifiers changed from: protected */
    public final long zza(zzfb zzfb) {
        return zzg(zzabw.zzc(zzfb.zzI()));
    }

    /* access modifiers changed from: protected */
    public final void zzb(boolean z10) {
        super.zzb(z10);
        if (z10) {
            this.zzc = false;
        }
    }

    /* access modifiers changed from: protected */
    public final boolean zzc(zzfb zzfb, long j10, zzahv zzahv) throws zzcd {
        if (zzk(zzfb, zza)) {
            byte[] copyOf = Arrays.copyOf(zzfb.zzI(), zzfb.zzd());
            byte b10 = copyOf[9] & UnsignedBytes.MAX_VALUE;
            List zzd = zzabw.zzd(copyOf);
            if (zzahv.zza != null) {
                return true;
            }
            zzak zzak = new zzak();
            zzak.zzS(MimeTypes.AUDIO_OPUS);
            zzak.zzw(b10);
            zzak.zzT(OpusUtil.SAMPLE_RATE);
            zzak.zzI(zzd);
            zzahv.zza = zzak.zzY();
            return true;
        } else if (zzk(zzfb, zzb)) {
            zzdy.zzb(zzahv.zza);
            if (this.zzc) {
                return true;
            }
            this.zzc = true;
            zzfb.zzH(8);
            zzbz zzb2 = zzack.zzb(zzfud.zzk(zzack.zzc(zzfb, false, false).zzb));
            if (zzb2 == null) {
                return true;
            }
            zzak zzb3 = zzahv.zza.zzb();
            zzb3.zzM(zzb2.zzd(zzahv.zza.zzk));
            zzahv.zza = zzb3.zzY();
            return true;
        } else {
            zzdy.zzb(zzahv.zza);
            return false;
        }
    }
}
