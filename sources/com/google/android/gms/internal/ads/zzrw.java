package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.MimeTypes;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public final class zzrw {
    public final String zza;
    public final String zzb;
    public final String zzc;
    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    private final boolean zzh;

    @VisibleForTesting
    zzrw(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z10;
        this.zze = z13;
        this.zzf = z15;
        this.zzh = zzcc.zzg(str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r12) == false) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        if ("Nexus 10".equals(r3) == false) goto L_0x003b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzrw zzc(java.lang.String r12, java.lang.String r13, java.lang.String r14, @androidx.annotation.Nullable android.media.MediaCodecInfo.CodecCapabilities r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        /*
            r1 = r12
            r4 = r15
            com.google.android.gms.internal.ads.zzrw r11 = new com.google.android.gms.internal.ads.zzrw
            r0 = 1
            r2 = 0
            if (r4 == 0) goto L_0x003d
            int r3 = com.google.android.gms.internal.ads.zzfk.zza
            java.lang.String r3 = "adaptive-playback"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L_0x003d
            int r3 = com.google.android.gms.internal.ads.zzfk.zza
            r5 = 22
            if (r3 > r5) goto L_0x003b
            java.lang.String r3 = com.google.android.gms.internal.ads.zzfk.zzd
            java.lang.String r5 = "ODROID-XU3"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x002a
            java.lang.String r5 = "Nexus 10"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L_0x003b
        L_0x002a:
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x003d
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r3 = r3.equals(r12)
            if (r3 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r8 = 1
            goto L_0x003e
        L_0x003d:
            r8 = 0
        L_0x003e:
            r3 = 21
            if (r4 == 0) goto L_0x0050
            int r5 = com.google.android.gms.internal.ads.zzfk.zza
            if (r5 < r3) goto L_0x0050
            java.lang.String r5 = "tunneled-playback"
            boolean r5 = r15.isFeatureSupported(r5)
            if (r5 == 0) goto L_0x0050
            r9 = 1
            goto L_0x0051
        L_0x0050:
            r9 = 0
        L_0x0051:
            if (r20 != 0) goto L_0x0064
            if (r4 == 0) goto L_0x0062
            int r5 = com.google.android.gms.internal.ads.zzfk.zza
            if (r5 < r3) goto L_0x0062
            java.lang.String r3 = "secure-playback"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L_0x0062
            goto L_0x0064
        L_0x0062:
            r10 = 0
            goto L_0x0065
        L_0x0064:
            r10 = 1
        L_0x0065:
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzrw.zzc(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.internal.ads.zzrw");
    }

    @RequiresApi
    private static Point zzi(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i12 = zzfk.zza;
        return new Point((((i10 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i11 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzj(String str) {
        String str2 = this.zza;
        String str3 = this.zzb;
        String str4 = zzfk.zze;
        zzes.zzb(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + str2 + ", " + str3 + "] [" + str4 + "]");
    }

    @RequiresApi
    private static boolean zzk(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point zzi = zzi(videoCapabilities, i10, i11);
        int i12 = zzi.x;
        int i13 = zzi.y;
        if (d10 == -1.0d || d10 < 1.0d) {
            return videoCapabilities.isSizeSupported(i12, i13);
        }
        return videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    private final boolean zzl(zzam zzam, boolean z10) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair zzb2 = zzsp.zzb(zzam);
        if (zzb2 == null) {
            return true;
        }
        int intValue = ((Integer) zzb2.first).intValue();
        int intValue2 = ((Integer) zzb2.second).intValue();
        int i11 = 8;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(zzam.zzm)) {
            if (MimeTypes.VIDEO_H264.equals(this.zzb)) {
                intValue2 = 0;
                intValue = 8;
            } else if (MimeTypes.VIDEO_H265.equals(this.zzb)) {
                intValue2 = 0;
                intValue = 2;
            }
        }
        if (!this.zzh && intValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] zzh2 = zzh();
        if (zzfk.zza <= 23 && MimeTypes.VIDEO_VP9.equals(this.zzb) && zzh2.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                i10 = 0;
            } else {
                i10 = videoCapabilities.getBitrateRange().getUpper().intValue();
            }
            if (i10 >= 180000000) {
                i11 = 1024;
            } else if (i10 >= 120000000) {
                i11 = 512;
            } else if (i10 >= 60000000) {
                i11 = 256;
            } else if (i10 >= 30000000) {
                i11 = 128;
            } else if (i10 >= 18000000) {
                i11 = 64;
            } else if (i10 >= 12000000) {
                i11 = 32;
            } else if (i10 >= 7200000) {
                i11 = 16;
            } else if (i10 < 3600000) {
                if (i10 >= 1800000) {
                    i11 = 4;
                } else if (i10 >= 800000) {
                    i11 = 2;
                } else {
                    i11 = 1;
                }
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i11;
            zzh2 = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : zzh2) {
            if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z10)) {
                if (MimeTypes.VIDEO_H265.equals(this.zzb) && intValue == 2) {
                    String str = zzfk.zzb;
                    if (!"sailfish".equals(str) && !"marlin".equals(str)) {
                    }
                }
                return true;
            }
        }
        zzj("codec.profileLevel, " + zzam.zzj + ", " + this.zzc);
        return false;
    }

    private final boolean zzm(zzam zzam) {
        if (this.zzb.equals(zzam.zzm) || this.zzb.equals(zzsp.zze(zzam))) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.zza;
    }

    @RequiresApi
    @Nullable
    public final Point zza(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzi(videoCapabilities, i10, i11);
    }

    public final zzie zzb(zzam zzam, zzam zzam2) {
        int i10;
        int i11;
        if (true != zzfk.zzD(zzam.zzm, zzam2.zzm)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        if (this.zzh) {
            if (zzam.zzu != zzam2.zzu) {
                i10 |= 1024;
            }
            if (!this.zze && !(zzam.zzr == zzam2.zzr && zzam.zzs == zzam2.zzs)) {
                i10 |= 512;
            }
            if (!zzfk.zzD(zzam.zzy, zzam2.zzy)) {
                i10 |= 2048;
            }
            String str = this.zza;
            if (zzfk.zzd.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzam.zzd(zzam2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                String str2 = this.zza;
                if (true != zzam.zzd(zzam2)) {
                    i11 = 2;
                } else {
                    i11 = 3;
                }
                return new zzie(str2, zzam, zzam2, i11, 0);
            }
        } else {
            if (zzam.zzz != zzam2.zzz) {
                i10 |= 4096;
            }
            if (zzam.zzA != zzam2.zzA) {
                i10 |= 8192;
            }
            if (zzam.zzB != zzam2.zzB) {
                i10 |= 16384;
            }
            if (i10 == 0 && MimeTypes.AUDIO_AAC.equals(this.zzb)) {
                Pair zzb2 = zzsp.zzb(zzam);
                Pair zzb3 = zzsp.zzb(zzam2);
                if (!(zzb2 == null || zzb3 == null)) {
                    int intValue = ((Integer) zzb2.first).intValue();
                    int intValue2 = ((Integer) zzb3.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new zzie(this.zza, zzam, zzam2, 3, 0);
                    }
                }
            }
            if (!zzam.zzd(zzam2)) {
                i10 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(this.zzb)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new zzie(this.zza, zzam, zzam2, 1, 0);
            }
        }
        return new zzie(this.zza, zzam, zzam2, 0, i10);
    }

    public final boolean zzd(zzam zzam) {
        if (!zzm(zzam) || !zzl(zzam, false)) {
            return false;
        }
        return true;
    }

    public final boolean zze(zzam zzam) throws zzsj {
        int i10;
        int i11;
        boolean z10 = false;
        if (!zzm(zzam) || !zzl(zzam, true)) {
            return false;
        }
        if (this.zzh) {
            int i12 = zzam.zzr;
            if (i12 <= 0 || (i11 = zzam.zzs) <= 0) {
                return true;
            }
            if (zzfk.zza >= 21) {
                return zzg(i12, i11, (double) zzam.zzt);
            }
            if (i12 * i11 <= zzsp.zza()) {
                z10 = true;
            }
            if (!z10) {
                int i13 = zzam.zzr;
                int i14 = zzam.zzs;
                zzj("legacyFrameSize, " + i13 + "x" + i14);
            }
            return z10;
        }
        int i15 = zzfk.zza;
        if (i15 >= 21) {
            int i16 = zzam.zzA;
            if (i16 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
                if (codecCapabilities == null) {
                    zzj("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    zzj("sampleRate.aCaps");
                    return false;
                } else if (!audioCapabilities.isSampleRateSupported(i16)) {
                    zzj("sampleRate.support, " + i16);
                    return false;
                }
            }
            int i17 = zzam.zzz;
            if (i17 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
                if (codecCapabilities2 == null) {
                    zzj("channelCount.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        zzj("channelCount.aCaps");
                    } else {
                        String str = this.zza;
                        String str2 = this.zzb;
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && ((i15 < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
                            if (MimeTypes.AUDIO_AC3.equals(str2)) {
                                i10 = 6;
                            } else if (MimeTypes.AUDIO_E_AC3.equals(str2)) {
                                i10 = 16;
                            } else {
                                i10 = 30;
                            }
                            zzes.zzf(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i10 + "]");
                            maxInputChannelCount = i10;
                        }
                        if (maxInputChannelCount < i17) {
                            zzj("channelCount.support, " + i17);
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean zzf(zzam zzam) {
        if (this.zzh) {
            return this.zze;
        }
        Pair zzb2 = zzsp.zzb(zzam);
        if (zzb2 == null || ((Integer) zzb2.first).intValue() != 42) {
            return false;
        }
        return true;
    }

    @RequiresApi
    public final boolean zzg(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzj("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzj("sizeAndRate.vCaps");
            return false;
        }
        if (zzfk.zza >= 29) {
            int zza2 = zzrv.zza(videoCapabilities, i10, i11, d10);
            if (zza2 == 2) {
                return true;
            }
            if (zza2 == 1) {
                zzj("sizeAndRate.cover, " + i10 + "x" + i11 + StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + d10);
                return false;
            }
        }
        if (!zzk(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(this.zza) && "mcv5a".equals(zzfk.zzb)) || !zzk(videoCapabilities, i11, i10, d10))) {
                zzj("sizeAndRate.support, " + i10 + "x" + i11 + StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + d10);
                return false;
            }
            zzes.zzb(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + ("sizeAndRate.rotated, " + i10 + "x" + i11 + StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + d10) + "] [" + this.zza + ", " + this.zzb + "] [" + zzfk.zze + "]");
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.profileLevels;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.media.MediaCodecInfo.CodecProfileLevel[] zzh() {
        /*
            r1 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r1.zzd
            if (r0 == 0) goto L_0x0008
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = r0.profileLevels
            if (r0 != 0) goto L_0x000b
        L_0x0008:
            r0 = 0
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = new android.media.MediaCodecInfo.CodecProfileLevel[r0]
        L_0x000b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzrw.zzh():android.media.MediaCodecInfo$CodecProfileLevel[]");
    }
}
