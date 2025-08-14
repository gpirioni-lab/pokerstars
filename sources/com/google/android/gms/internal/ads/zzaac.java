package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.UnsignedBytes;
import com.plaid.internal.f;
import io.agora.rtc.internal.RtcEngineEvent;
import java.nio.ByteBuffer;
import net.sf.scuba.smartcards.ISO7816;

public final class zzaac {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {OpusUtil.SAMPLE_RATE, 44100, 32000};
    private static final int[] zzd = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, RendererCapabilities.MODE_SUPPORT_MASK, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, 121, 139, f.SDK_ASSET_ILLUSTRATION_NETWORK_SWITCH_VALUE, 208, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_NUMBER_SEARCH_VALUE, 278, 348, 417, 487, 557, 696, 835, 975, RtcEngineEvent.EvtType.EVT_JOIN_PUBILSHER_RESPONSE, 1253, 1393};

    public static int zza(ByteBuffer byteBuffer) {
        int i10 = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) <= 10) {
            return 1536;
        }
        if (((byteBuffer.get(byteBuffer.position() + 4) & ISO7816.INS_GET_RESPONSE) >> 6) != 3) {
            i10 = (byteBuffer.get(byteBuffer.position() + 4) & ISO7816.INS_DECREASE) >> 4;
        }
        return zzb[i10] * 256;
    }

    public static int zzb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            int i10 = ((bArr[3] & UnsignedBytes.MAX_VALUE) | ((bArr[2] & 7) << 8)) + 1;
            return i10 + i10;
        }
        byte b10 = bArr[4];
        return zzf((b10 & ISO7816.INS_GET_RESPONSE) >> 6, b10 & 63);
    }

    public static zzam zzc(zzfb zzfb, String str, String str2, @Nullable zzad zzad) {
        zzfa zzfa = new zzfa();
        zzfa.zzh(zzfb);
        int i10 = zzc[zzfa.zzd(2)];
        zzfa.zzl(8);
        int i11 = zze[zzfa.zzd(3)];
        if (zzfa.zzd(1) != 0) {
            i11++;
        }
        int i12 = zzf[zzfa.zzd(5)] * 1000;
        zzfa.zze();
        zzfb.zzG(zzfa.zzb());
        zzak zzak = new zzak();
        zzak.zzH(str);
        zzak.zzS(MimeTypes.AUDIO_AC3);
        zzak.zzw(i11);
        zzak.zzT(i10);
        zzak.zzB(zzad);
        zzak.zzK(str2);
        zzak.zzv(i12);
        zzak.zzO(i12);
        return zzak.zzY();
    }

    public static zzam zzd(zzfb zzfb, String str, String str2, @Nullable zzad zzad) {
        String str3;
        zzfa zzfa = new zzfa();
        zzfa.zzh(zzfb);
        int zzd2 = zzfa.zzd(13) * 1000;
        zzfa.zzl(3);
        int i10 = zzc[zzfa.zzd(2)];
        zzfa.zzl(10);
        int i11 = zze[zzfa.zzd(3)];
        if (zzfa.zzd(1) != 0) {
            i11++;
        }
        zzfa.zzl(3);
        int zzd3 = zzfa.zzd(4);
        zzfa.zzl(1);
        if (zzd3 > 0) {
            zzfa.zzl(6);
            if (zzfa.zzd(1) != 0) {
                i11 += 2;
            }
            zzfa.zzl(1);
        }
        if (zzfa.zza() > 7) {
            zzfa.zzl(7);
            if (zzfa.zzd(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
                zzfa.zze();
                zzfb.zzG(zzfa.zzb());
                zzak zzak = new zzak();
                zzak.zzH(str);
                zzak.zzS(str3);
                zzak.zzw(i11);
                zzak.zzT(i10);
                zzak.zzB(zzad);
                zzak.zzK(str2);
                zzak.zzO(zzd2);
                return zzak.zzY();
            }
        }
        str3 = MimeTypes.AUDIO_E_AC3;
        zzfa.zze();
        zzfb.zzG(zzfa.zzb());
        zzak zzak2 = new zzak();
        zzak2.zzH(str);
        zzak2.zzS(str3);
        zzak2.zzw(i11);
        zzak2.zzT(i10);
        zzak2.zzB(zzad);
        zzak2.zzK(str2);
        zzak2.zzO(zzd2);
        return zzak2.zzY();
    }

    public static zzaab zze(zzfa zzfa) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str;
        String str2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String str3;
        zzfa zzfa2 = zzfa;
        int zzc2 = zzfa.zzc();
        zzfa2.zzl(40);
        int zzd2 = zzfa2.zzd(5);
        zzfa2.zzj(zzc2);
        int i22 = -1;
        if (zzd2 > 10) {
            zzfa2.zzl(16);
            int zzd3 = zzfa2.zzd(2);
            if (zzd3 == 0) {
                i22 = 0;
            } else if (zzd3 == 1) {
                i22 = 1;
            } else if (zzd3 == 2) {
                i22 = 2;
            }
            zzfa2.zzl(3);
            int zzd4 = zzfa2.zzd(11) + 1;
            int zzd5 = zzfa2.zzd(2);
            if (zzd5 == 3) {
                i19 = zzd[zzfa2.zzd(2)];
                i18 = 3;
                i17 = 6;
            } else {
                int zzd6 = zzfa2.zzd(2);
                int i23 = zzb[zzd6];
                i18 = zzd6;
                i19 = zzc[zzd5];
                i17 = i23;
            }
            int i24 = zzd4 + zzd4;
            int i25 = (i24 * i19) / (i17 * 32);
            int zzd7 = zzfa2.zzd(3);
            boolean zzn = zzfa.zzn();
            int i26 = zze[zzd7] + (zzn ? 1 : 0);
            zzfa2.zzl(10);
            if (zzfa.zzn()) {
                zzfa2.zzl(8);
            }
            if (zzd7 == 0) {
                zzfa2.zzl(5);
                if (zzfa.zzn()) {
                    zzfa2.zzl(8);
                }
                i20 = 0;
                zzd7 = 0;
            } else {
                i20 = zzd7;
            }
            if (i22 == 1) {
                if (zzfa.zzn()) {
                    zzfa2.zzl(16);
                }
                i21 = 1;
            } else {
                i21 = i22;
            }
            if (zzfa.zzn()) {
                if (i20 > 2) {
                    zzfa2.zzl(2);
                }
                if ((i20 & 1) != 0 && i20 > 2) {
                    zzfa2.zzl(6);
                }
                if ((i20 & 4) != 0) {
                    zzfa2.zzl(6);
                }
                if (zzn && zzfa.zzn()) {
                    zzfa2.zzl(5);
                }
                if (i21 == 0) {
                    if (zzfa.zzn()) {
                        zzfa2.zzl(6);
                    }
                    if (i20 == 0 && zzfa.zzn()) {
                        zzfa2.zzl(6);
                    }
                    if (zzfa.zzn()) {
                        zzfa2.zzl(6);
                    }
                    int zzd8 = zzfa2.zzd(2);
                    if (zzd8 == 1) {
                        zzfa2.zzl(5);
                    } else if (zzd8 == 2) {
                        zzfa2.zzl(12);
                    } else if (zzd8 == 3) {
                        int zzd9 = zzfa2.zzd(5);
                        if (zzfa.zzn()) {
                            zzfa2.zzl(5);
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                zzfa2.zzl(4);
                            }
                            if (zzfa.zzn()) {
                                if (zzfa.zzn()) {
                                    zzfa2.zzl(4);
                                }
                                if (zzfa.zzn()) {
                                    zzfa2.zzl(4);
                                }
                            }
                        }
                        if (zzfa.zzn()) {
                            zzfa2.zzl(5);
                            if (zzfa.zzn()) {
                                zzfa2.zzl(7);
                                if (zzfa.zzn()) {
                                    zzfa2.zzl(8);
                                }
                            }
                        }
                        zzfa2.zzl((zzd9 + 2) * 8);
                        zzfa.zze();
                    }
                    if (i20 < 2) {
                        if (zzfa.zzn()) {
                            zzfa2.zzl(14);
                        }
                        if (zzd7 == 0 && zzfa.zzn()) {
                            zzfa2.zzl(14);
                        }
                    }
                    if (zzfa.zzn()) {
                        if (i18 == 0) {
                            zzfa2.zzl(5);
                            i21 = 0;
                            i18 = 0;
                        } else {
                            for (int i27 = 0; i27 < i17; i27++) {
                                if (zzfa.zzn()) {
                                    zzfa2.zzl(5);
                                }
                            }
                        }
                    }
                    i21 = 0;
                }
            }
            if (zzfa.zzn()) {
                zzfa2.zzl(5);
                if (i20 == 2) {
                    zzfa2.zzl(4);
                    i20 = 2;
                }
                if (i20 >= 6) {
                    zzfa2.zzl(2);
                }
                if (zzfa.zzn()) {
                    zzfa2.zzl(8);
                }
                if (i20 == 0 && zzfa.zzn()) {
                    zzfa2.zzl(8);
                }
                if (zzd5 < 3) {
                    zzfa.zzk();
                }
            }
            if (i21 == 0 && i18 != 3) {
                zzfa.zzk();
            }
            if (i21 == 2 && (i18 == 3 || zzfa.zzn())) {
                zzfa2.zzl(6);
            }
            if (zzfa.zzn() && zzfa2.zzd(6) == 1 && zzfa2.zzd(8) == 1) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
            } else {
                str3 = MimeTypes.AUDIO_E_AC3;
            }
            str = str3;
            i15 = i22;
            i12 = i24;
            i13 = i19;
            i11 = i17 * 256;
            i10 = i25;
            i14 = i26;
        } else {
            zzfa2.zzl(32);
            int zzd10 = zzfa2.zzd(2);
            if (zzd10 == 3) {
                str2 = null;
            } else {
                str2 = MimeTypes.AUDIO_AC3;
            }
            int zzd11 = zzfa2.zzd(6);
            int i28 = zzf[zzd11 / 2] * 1000;
            int zzf2 = zzf(zzd10, zzd11);
            zzfa2.zzl(8);
            int zzd12 = zzfa2.zzd(3);
            if (!((zzd12 & 1) == 0 || zzd12 == 1)) {
                zzfa2.zzl(2);
            }
            if ((zzd12 & 4) != 0) {
                zzfa2.zzl(2);
            }
            if (zzd12 == 2) {
                zzfa2.zzl(2);
            }
            if (zzd10 < 3) {
                i16 = zzc[zzd10];
            } else {
                i16 = -1;
            }
            str = str2;
            i10 = i28;
            i12 = zzf2;
            i13 = i16;
            i14 = zze[zzd12] + (zzfa.zzn() ? 1 : 0);
            i15 = -1;
            i11 = 1536;
        }
        return new zzaab(str, i15, i14, i13, i12, i11, i10, (zzaaa) null);
    }

    private static int zzf(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || (i12 = i11 >> 1) >= 19) {
            return -1;
        }
        int i13 = zzc[i10];
        if (i13 == 44100) {
            int i14 = zzg[i12] + (i11 & 1);
            return i14 + i14;
        }
        int i15 = zzf[i12];
        return i13 == 32000 ? i15 * 6 : i15 * 4;
    }
}
