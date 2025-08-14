package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.plaid.internal.f;

@Deprecated
public final class MpegAudioUtil {
    /* access modifiers changed from: private */
    public static final int[] BITRATE_V1_L1 = {32000, 64000, 96000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};
    /* access modifiers changed from: private */
    public static final int[] BITRATE_V1_L2 = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};
    /* access modifiers changed from: private */
    public static final int[] BITRATE_V1_L3 = {32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};
    /* access modifiers changed from: private */
    public static final int[] BITRATE_V2 = {8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};
    /* access modifiers changed from: private */
    public static final int[] BITRATE_V2_L1 = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    public static final int MAX_RATE_BYTES_PER_SECOND = 40000;
    /* access modifiers changed from: private */
    public static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    /* access modifiers changed from: private */
    public static final int[] SAMPLING_RATE_V1 = {44100, OpusUtil.SAMPLE_RATE, 32000};

    public static final class Header {
        public int bitrate;
        public int channels;
        public int frameSize;
        @Nullable
        public String mimeType;
        public int sampleRate;
        public int samplesPerFrame;
        public int version;

        public boolean setForHeaderData(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            if (!MpegAudioUtil.isMagicPresent(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.version = i11;
            this.mimeType = MpegAudioUtil.MIME_TYPE_BY_LAYER[3 - i12];
            int i17 = MpegAudioUtil.SAMPLING_RATE_V1[i14];
            this.sampleRate = i17;
            int i18 = 2;
            if (i11 == 2) {
                this.sampleRate = i17 / 2;
            } else if (i11 == 0) {
                this.sampleRate = i17 / 4;
            }
            int i19 = (i10 >>> 9) & 1;
            this.samplesPerFrame = MpegAudioUtil.getFrameSizeInSamples(i11, i12);
            if (i12 == 3) {
                if (i11 == 3) {
                    i16 = MpegAudioUtil.BITRATE_V1_L1[i13 - 1];
                } else {
                    i16 = MpegAudioUtil.BITRATE_V2_L1[i13 - 1];
                }
                this.bitrate = i16;
                this.frameSize = (((i16 * 12) / this.sampleRate) + i19) * 4;
            } else {
                int i20 = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE;
                if (i11 == 3) {
                    if (i12 == 2) {
                        i15 = MpegAudioUtil.BITRATE_V1_L2[i13 - 1];
                    } else {
                        i15 = MpegAudioUtil.BITRATE_V1_L3[i13 - 1];
                    }
                    this.bitrate = i15;
                    this.frameSize = ((i15 * f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE) / this.sampleRate) + i19;
                } else {
                    int i21 = MpegAudioUtil.BITRATE_V2[i13 - 1];
                    this.bitrate = i21;
                    if (i12 == 1) {
                        i20 = 72;
                    }
                    this.frameSize = ((i20 * i21) / this.sampleRate) + i19;
                }
            }
            if (((i10 >> 6) & 3) == 3) {
                i18 = 1;
            }
            this.channels = i18;
            return true;
        }
    }

    private MpegAudioUtil() {
    }

    public static int getFrameSize(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (!isMagicPresent(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i17 = SAMPLING_RATE_V1[i14];
        if (i11 == 2) {
            i17 /= 2;
        } else if (i11 == 0) {
            i17 /= 4;
        }
        int i18 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            if (i11 == 3) {
                i16 = BITRATE_V1_L1[i13 - 1];
            } else {
                i16 = BITRATE_V2_L1[i13 - 1];
            }
            return (((i16 * 12) / i17) + i18) * 4;
        }
        if (i11 != 3) {
            i15 = BITRATE_V2[i13 - 1];
        } else if (i12 == 2) {
            i15 = BITRATE_V1_L2[i13 - 1];
        } else {
            i15 = BITRATE_V1_L3[i13 - 1];
        }
        int i19 = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE;
        if (i11 == 3) {
            return ((i15 * f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE) / i17) + i18;
        }
        if (i12 == 1) {
            i19 = 72;
        }
        return ((i19 * i15) / i17) + i18;
    }

    /* access modifiers changed from: private */
    public static int getFrameSizeInSamples(int i10, int i11) {
        if (i11 != 1) {
            if (i11 == 2) {
                return 1152;
            }
            if (i11 == 3) {
                return 384;
            }
            throw new IllegalArgumentException();
        } else if (i10 == 3) {
            return 1152;
        } else {
            return SAMPLES_PER_FRAME_L3_V2;
        }
    }

    /* access modifiers changed from: private */
    public static boolean isMagicPresent(int i10) {
        return (i10 & -2097152) == -2097152;
    }

    public static int parseMpegAudioFrameSampleCount(int i10) {
        int i11;
        int i12;
        if (!isMagicPresent(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return getFrameSizeInSamples(i11, i12);
    }
}
