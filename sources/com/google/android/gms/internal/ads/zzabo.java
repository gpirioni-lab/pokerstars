package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.asn1.cmc.BodyPartID;

public final class zzabo {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final long zzj;
    @Nullable
    public final zzabn zzk;
    @Nullable
    private final zzbz zzl;

    private zzabo(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, @Nullable zzabn zzabn, @Nullable zzbz zzbz) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = i14;
        this.zzf = zzi(i14);
        this.zzg = i15;
        this.zzh = i16;
        this.zzi = zzh(i16);
        this.zzj = j10;
        this.zzk = zzabn;
        this.zzl = zzbz;
    }

    public zzabo(byte[] bArr, int i10) {
        zzfa zzfa = new zzfa(bArr, bArr.length);
        zzfa.zzj(i10 * 8);
        this.zza = zzfa.zzd(16);
        this.zzb = zzfa.zzd(16);
        this.zzc = zzfa.zzd(24);
        this.zzd = zzfa.zzd(24);
        int zzd2 = zzfa.zzd(20);
        this.zze = zzd2;
        this.zzf = zzi(zzd2);
        this.zzg = zzfa.zzd(3) + 1;
        int zzd3 = zzfa.zzd(5) + 1;
        this.zzh = zzd3;
        this.zzi = zzh(zzd3);
        int zzd4 = zzfa.zzd(4);
        int zzd5 = zzfa.zzd(32);
        int i11 = zzfk.zza;
        this.zzj = ((((long) zzd4) & BodyPartID.bodyIdMax) << 32) | (((long) zzd5) & BodyPartID.bodyIdMax);
        this.zzk = null;
        this.zzl = null;
    }

    private static int zzh(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int zzi(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case OpusUtil.SAMPLE_RATE:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND:
                return 3;
            default:
                return -1;
        }
    }

    public final long zza() {
        long j10 = this.zzj;
        return j10 == 0 ? C.TIME_UNSET : (j10 * 1000000) / ((long) this.zze);
    }

    public final long zzb(long j10) {
        return Math.max(0, Math.min((j10 * ((long) this.zze)) / 1000000, this.zzj - 1));
    }

    public final zzam zzc(byte[] bArr, @Nullable zzbz zzbz) {
        bArr[4] = Byte.MIN_VALUE;
        int i10 = this.zzd;
        if (i10 <= 0) {
            i10 = -1;
        }
        zzbz zzd2 = zzd(zzbz);
        zzak zzak = new zzak();
        zzak.zzS(MimeTypes.AUDIO_FLAC);
        zzak.zzL(i10);
        zzak.zzw(this.zzg);
        zzak.zzT(this.zze);
        zzak.zzI(Collections.singletonList(bArr));
        zzak.zzM(zzd2);
        return zzak.zzY();
    }

    @Nullable
    public final zzbz zzd(@Nullable zzbz zzbz) {
        zzbz zzbz2 = this.zzl;
        return zzbz2 == null ? zzbz : zzbz2.zzd(zzbz);
    }

    public final zzabo zze(List list) {
        return new zzabo(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, this.zzk, zzd(new zzbz(list)));
    }

    public final zzabo zzf(@Nullable zzabn zzabn) {
        return new zzabo(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, zzabn, this.zzl);
    }

    public final zzabo zzg(List list) {
        return new zzabo(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, this.zzk, zzd(zzack.zzb(list)));
    }
}
