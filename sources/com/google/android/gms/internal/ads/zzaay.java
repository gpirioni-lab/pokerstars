package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.internal.ViewUtils;
import java.util.Arrays;

public final class zzaay {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] zzc = {-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};
    private static final int[] zzd = {64, 112, 128, 192, 224, 256, RendererCapabilities.MODE_SUPPORT_MASK, 448, 512, 640, ViewUtils.EDGE_TO_EDGE_FLAGS, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static zzam zza(byte[] bArr, @Nullable String str, @Nullable String str2, @Nullable zzad zzad) {
        zzfa zzfa;
        int i10 = 0;
        int i11 = -1;
        if (bArr[0] == Byte.MAX_VALUE) {
            zzfa = new zzfa(bArr, bArr.length);
        } else {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            byte b10 = copyOf[0];
            if (b10 == -2 || b10 == -1) {
                for (int i12 = 0; i12 < copyOf.length - 1; i12 += 2) {
                    byte b11 = copyOf[i12];
                    int i13 = i12 + 1;
                    copyOf[i12] = copyOf[i13];
                    copyOf[i13] = b11;
                }
            }
            int length = copyOf.length;
            zzfa = new zzfa(copyOf, length);
            if (copyOf[0] == 31) {
                zzfa zzfa2 = new zzfa(copyOf, length);
                while (zzfa2.zza() >= 16) {
                    zzfa2.zzl(2);
                    zzfa.zzf(zzfa2.zzd(14), 14);
                }
            }
            zzfa.zzi(copyOf, copyOf.length);
        }
        zzfa.zzl(60);
        int i14 = zzb[zzfa.zzd(6)];
        int i15 = zzc[zzfa.zzd(4)];
        int zzd2 = zzfa.zzd(5);
        if (zzd2 < 29) {
            i11 = (zzd[zzd2] * 1000) / 2;
        }
        zzfa.zzl(10);
        if (zzfa.zzd(2) > 0) {
            i10 = 1;
        }
        int i16 = i14 + i10;
        zzak zzak = new zzak();
        zzak.zzH(str);
        zzak.zzS(MimeTypes.AUDIO_DTS);
        zzak.zzv(i11);
        zzak.zzw(i16);
        zzak.zzT(i15);
        zzak.zzB((zzad) null);
        zzak.zzK(str2);
        return zzak.zzY();
    }
}
