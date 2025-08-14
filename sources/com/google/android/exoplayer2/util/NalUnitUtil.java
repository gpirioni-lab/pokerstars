package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.util.Arrays;

@Deprecated
public final class NalUnitUtil {
    public static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final int EXTENDED_SAR = 255;
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final int NAL_UNIT_TYPE_AUD = 9;
    public static final int NAL_UNIT_TYPE_IDR = 5;
    public static final int NAL_UNIT_TYPE_NON_IDR = 1;
    public static final int NAL_UNIT_TYPE_PARTITION_A = 2;
    public static final int NAL_UNIT_TYPE_PPS = 8;
    public static final int NAL_UNIT_TYPE_SEI = 6;
    public static final int NAL_UNIT_TYPE_SPS = 7;
    private static final String TAG = "NalUnitUtil";
    private static int[] scratchEscapePositions = new int[10];
    private static final Object scratchEscapePositionsLock = new Object();

    public static final class H265SpsData {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int chromaFormatIdc;
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;
        public final int[] constraintBytes;
        public final int generalLevelIdc;
        public final int generalProfileCompatibilityFlags;
        public final int generalProfileIdc;
        public final int generalProfileSpace;
        public final boolean generalTierFlag;
        public final int height;
        public final float pixelWidthHeightRatio;
        public final int seqParameterSetId;
        public final int width;

        public H265SpsData(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int[] iArr, int i16, int i17, int i18, int i19, float f10, int i20, int i21, int i22) {
            this.generalProfileSpace = i10;
            this.generalTierFlag = z10;
            this.generalProfileIdc = i11;
            this.generalProfileCompatibilityFlags = i12;
            this.chromaFormatIdc = i13;
            this.bitDepthLumaMinus8 = i14;
            this.bitDepthChromaMinus8 = i15;
            this.constraintBytes = iArr;
            this.generalLevelIdc = i16;
            this.seqParameterSetId = i17;
            this.width = i18;
            this.height = i19;
            this.pixelWidthHeightRatio = f10;
            this.colorSpace = i20;
            this.colorRange = i21;
            this.colorTransfer = i22;
        }
    }

    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int i10, int i11, boolean z10) {
            this.picParameterSetId = i10;
            this.seqParameterSetId = i11;
            this.bottomFieldPicOrderInFramePresentFlag = z10;
        }
    }

    public static final class SpsData {
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;
        public final int constraintsFlagsAndReservedZero2Bits;
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int levelIdc;
        public final int maxNumRefFrames;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthHeightRatio;
        public final int profileIdc;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10, boolean z10, boolean z11, int i17, int i18, int i19, boolean z12, int i20, int i21, int i22) {
            this.profileIdc = i10;
            this.constraintsFlagsAndReservedZero2Bits = i11;
            this.levelIdc = i12;
            this.seqParameterSetId = i13;
            this.maxNumRefFrames = i14;
            this.width = i15;
            this.height = i16;
            this.pixelWidthHeightRatio = f10;
            this.separateColorPlaneFlag = z10;
            this.frameMbsOnlyFlag = z11;
            this.frameNumLength = i17;
            this.picOrderCountType = i18;
            this.picOrderCntLsbLength = i19;
            this.deltaPicOrderAlwaysZeroFlag = z12;
            this.colorSpace = i20;
            this.colorRange = i21;
            this.colorTransfer = i22;
        }
    }

    private NalUnitUtil() {
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 < position) {
                byte b10 = byteBuffer.get(i10) & UnsignedBytes.MAX_VALUE;
                if (i11 == 3) {
                    if (b10 == 1 && (byteBuffer.get(i12) & Ascii.US) == 7) {
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        duplicate.position(i10 - 3);
                        duplicate.limit(position);
                        byteBuffer.position(0);
                        byteBuffer.put(duplicate);
                        return;
                    }
                } else if (b10 == 0) {
                    i11++;
                }
                if (b10 != 0) {
                    i11 = 0;
                }
                i10 = i12;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    public static int findNalUnit(byte[] bArr, int i10, int i11, boolean[] zArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i12 = i11 - i10;
        boolean z13 = false;
        if (i12 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkState(z10);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i10 - 3;
        } else if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            clearPrefixFlags(zArr);
            return i10 - 2;
        } else if (i12 <= 2 || !zArr[2] || bArr[i10] != 0 || bArr[i10 + 1] != 1) {
            int i13 = i11 - 1;
            int i14 = i10 + 2;
            while (i14 < i13) {
                byte b10 = bArr[i14];
                if ((b10 & 254) == 0) {
                    int i15 = i14 - 2;
                    if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                        clearPrefixFlags(zArr);
                        return i15;
                    }
                    i14 -= 2;
                }
                i14 += 3;
            }
            if (i12 <= 2 ? i12 != 2 ? !zArr[1] || bArr[i13] != 1 : !(zArr[2] && bArr[i11 - 2] == 0 && bArr[i13] == 1) : !(bArr[i11 - 3] == 0 && bArr[i11 - 2] == 0 && bArr[i13] == 1)) {
                z11 = false;
            } else {
                z11 = true;
            }
            zArr[0] = z11;
            if (i12 <= 1 ? !zArr[2] || bArr[i13] != 0 : !(bArr[i11 - 2] == 0 && bArr[i13] == 0)) {
                z12 = false;
            } else {
                z12 = true;
            }
            zArr[1] = z12;
            if (bArr[i13] == 0) {
                z13 = true;
            }
            zArr[2] = z13;
            return i11;
        } else {
            clearPrefixFlags(zArr);
            return i10 - 1;
        }
    }

    private static int findNextUnescapeIndex(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static int getH265NalUnitType(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    public static int getNalUnitType(byte[] bArr, int i10) {
        return bArr[i10 + 3] & Ascii.US;
    }

    public static boolean isNalUnitSei(@Nullable String str, byte b10) {
        if (MimeTypes.VIDEO_H264.equals(str) && (b10 & Ascii.US) == 6) {
            return true;
        }
        if (!MimeTypes.VIDEO_H265.equals(str) || ((b10 & 126) >> 1) != 39) {
            return false;
        }
        return true;
    }

    public static H265SpsData parseH265SpsNalUnit(byte[] bArr, int i10, int i11) {
        return parseH265SpsNalUnitPayload(bArr, i10 + 2, i11);
    }

    /* JADX WARNING: Removed duplicated region for block: B:74:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01cf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.exoplayer2.util.NalUnitUtil.H265SpsData parseH265SpsNalUnitPayload(byte[] r25, int r26, int r27) {
        /*
            com.google.android.exoplayer2.util.ParsableNalUnitBitArray r0 = new com.google.android.exoplayer2.util.ParsableNalUnitBitArray
            r1 = r25
            r2 = r26
            r3 = r27
            r0.<init>(r1, r2, r3)
            r1 = 4
            r0.skipBits(r1)
            r2 = 3
            int r3 = r0.readBits(r2)
            r0.skipBit()
            r4 = 2
            int r6 = r0.readBits(r4)
            boolean r7 = r0.readBit()
            r5 = 5
            int r8 = r0.readBits(r5)
            r9 = 0
            r10 = 0
        L_0x0027:
            r11 = 32
            r12 = 1
            if (r10 >= r11) goto L_0x0038
            boolean r11 = r0.readBit()
            if (r11 == 0) goto L_0x0035
            int r11 = r12 << r10
            r9 = r9 | r11
        L_0x0035:
            int r10 = r10 + 1
            goto L_0x0027
        L_0x0038:
            r10 = 6
            int[] r13 = new int[r10]
            r11 = 0
        L_0x003c:
            r14 = 8
            if (r11 >= r10) goto L_0x0049
            int r14 = r0.readBits(r14)
            r13[r11] = r14
            int r11 = r11 + 1
            goto L_0x003c
        L_0x0049:
            int r15 = r0.readBits(r14)
            r10 = 0
            r11 = 0
        L_0x004f:
            if (r10 >= r3) goto L_0x0064
            boolean r16 = r0.readBit()
            if (r16 == 0) goto L_0x0059
            int r11 = r11 + 89
        L_0x0059:
            boolean r16 = r0.readBit()
            if (r16 == 0) goto L_0x0061
            int r11 = r11 + 8
        L_0x0061:
            int r10 = r10 + 1
            goto L_0x004f
        L_0x0064:
            r0.skipBits(r11)
            if (r3 <= 0) goto L_0x0070
            int r10 = 8 - r3
            int r10 = r10 * 2
            r0.skipBits(r10)
        L_0x0070:
            int r16 = r0.readUnsignedExpGolombCodedInt()
            int r10 = r0.readUnsignedExpGolombCodedInt()
            if (r10 != r2) goto L_0x007d
            r0.skipBit()
        L_0x007d:
            int r11 = r0.readUnsignedExpGolombCodedInt()
            int r17 = r0.readUnsignedExpGolombCodedInt()
            boolean r18 = r0.readBit()
            if (r18 == 0) goto L_0x00b8
            int r18 = r0.readUnsignedExpGolombCodedInt()
            int r19 = r0.readUnsignedExpGolombCodedInt()
            int r20 = r0.readUnsignedExpGolombCodedInt()
            int r21 = r0.readUnsignedExpGolombCodedInt()
            if (r10 == r12) goto L_0x00a3
            if (r10 != r4) goto L_0x00a0
            goto L_0x00a3
        L_0x00a0:
            r22 = 1
            goto L_0x00a5
        L_0x00a3:
            r22 = 2
        L_0x00a5:
            if (r10 != r12) goto L_0x00aa
            r23 = 2
            goto L_0x00ac
        L_0x00aa:
            r23 = 1
        L_0x00ac:
            int r18 = r18 + r19
            int r22 = r22 * r18
            int r11 = r11 - r22
            int r20 = r20 + r21
            int r23 = r23 * r20
            int r17 = r17 - r23
        L_0x00b8:
            r24 = r17
            r17 = r11
            r11 = r24
            int r18 = r0.readUnsignedExpGolombCodedInt()
            int r19 = r0.readUnsignedExpGolombCodedInt()
            int r20 = r0.readUnsignedExpGolombCodedInt()
            boolean r21 = r0.readBit()
            if (r21 == 0) goto L_0x00d3
            r21 = 0
            goto L_0x00d5
        L_0x00d3:
            r21 = r3
        L_0x00d5:
            r5 = r21
        L_0x00d7:
            if (r5 > r3) goto L_0x00e5
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            int r5 = r5 + 1
            goto L_0x00d7
        L_0x00e5:
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x0106
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x0106
            skipH265ScalingList(r0)
        L_0x0106:
            r0.skipBits(r4)
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x011b
            r0.skipBits(r14)
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
        L_0x011b:
            skipShortTermReferencePictureSets(r0)
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x0136
            int r3 = r0.readUnsignedExpGolombCodedInt()
            r5 = 0
        L_0x0129:
            if (r5 >= r3) goto L_0x0136
            int r21 = r20 + 4
            int r1 = r21 + 1
            r0.skipBits(r1)
            int r5 = r5 + 1
            r1 = 4
            goto L_0x0129
        L_0x0136:
            r0.skipBits(r4)
            boolean r3 = r0.readBit()
            r5 = -1
            if (r3 == 0) goto L_0x01d8
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x017f
            int r3 = r0.readBits(r14)
            r1 = 255(0xff, float:3.57E-43)
            if (r3 != r1) goto L_0x0161
            r1 = 16
            int r3 = r0.readBits(r1)
            int r1 = r0.readBits(r1)
            if (r3 == 0) goto L_0x017f
            if (r1 == 0) goto L_0x017f
            float r3 = (float) r3
            float r1 = (float) r1
            float r1 = r3 / r1
            goto L_0x0181
        L_0x0161:
            float[] r1 = ASPECT_RATIO_IDC_VALUES
            int r4 = r1.length
            if (r3 >= r4) goto L_0x0169
            r1 = r1[r3]
            goto L_0x0181
        L_0x0169:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Unexpected aspect_ratio_idc value: "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "NalUnitUtil"
            com.google.android.exoplayer2.util.Log.w(r3, r1)
        L_0x017f:
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x0181:
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x018a
            r0.skipBit()
        L_0x018a:
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x01b8
            r0.skipBits(r2)
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L_0x019b
            r4 = 1
            goto L_0x019c
        L_0x019b:
            r4 = 2
        L_0x019c:
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L_0x01b6
            int r2 = r0.readBits(r14)
            int r3 = r0.readBits(r14)
            r0.skipBits(r14)
            int r5 = com.google.android.exoplayer2.video.ColorInfo.isoColorPrimariesToColorSpace(r2)
            int r2 = com.google.android.exoplayer2.video.ColorInfo.isoTransferCharacteristicsToColorTransfer(r3)
            goto L_0x01ba
        L_0x01b6:
            r2 = -1
            goto L_0x01ba
        L_0x01b8:
            r2 = -1
            r4 = -1
        L_0x01ba:
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L_0x01c6
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
        L_0x01c6:
            r0.skipBit()
            boolean r0 = r0.readBit()
            if (r0 == 0) goto L_0x01d1
            int r11 = r11 * 2
        L_0x01d1:
            r21 = r2
            r20 = r4
            r2 = r5
            r0 = r11
            goto L_0x01e0
        L_0x01d8:
            r0 = r11
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = -1
            r20 = -1
            r21 = -1
        L_0x01e0:
            com.google.android.exoplayer2.util.NalUnitUtil$H265SpsData r3 = new com.google.android.exoplayer2.util.NalUnitUtil$H265SpsData
            r5 = r3
            r11 = r18
            r12 = r19
            r14 = r15
            r15 = r16
            r16 = r17
            r17 = r0
            r18 = r1
            r19 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.NalUnitUtil.parseH265SpsNalUnitPayload(byte[], int, int):com.google.android.exoplayer2.util.NalUnitUtil$H265SpsData");
    }

    public static PpsData parsePpsNalUnit(byte[] bArr, int i10, int i11) {
        return parsePpsNalUnitPayload(bArr, i10 + 1, i11);
    }

    public static PpsData parsePpsNalUnitPayload(byte[] bArr, int i10, int i11) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i10, i11);
        int readUnsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int readUnsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.skipBit();
        return new PpsData(readUnsignedExpGolombCodedInt, readUnsignedExpGolombCodedInt2, parsableNalUnitBitArray.readBit());
    }

    public static SpsData parseSpsNalUnit(byte[] bArr, int i10, int i11) {
        return parseSpsNalUnitPayload(bArr, i10 + 1, i11);
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01b2  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01b4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.exoplayer2.util.NalUnitUtil.SpsData parseSpsNalUnitPayload(byte[] r24, int r25, int r26) {
        /*
            com.google.android.exoplayer2.util.ParsableNalUnitBitArray r0 = new com.google.android.exoplayer2.util.ParsableNalUnitBitArray
            r1 = r24
            r2 = r25
            r3 = r26
            r0.<init>(r1, r2, r3)
            r1 = 8
            int r3 = r0.readBits(r1)
            int r4 = r0.readBits(r1)
            int r5 = r0.readBits(r1)
            int r6 = r0.readUnsignedExpGolombCodedInt()
            r2 = 3
            r9 = 1
            r10 = 100
            if (r3 == r10) goto L_0x004b
            r10 = 110(0x6e, float:1.54E-43)
            if (r3 == r10) goto L_0x004b
            r10 = 122(0x7a, float:1.71E-43)
            if (r3 == r10) goto L_0x004b
            r10 = 244(0xf4, float:3.42E-43)
            if (r3 == r10) goto L_0x004b
            r10 = 44
            if (r3 == r10) goto L_0x004b
            r10 = 83
            if (r3 == r10) goto L_0x004b
            r10 = 86
            if (r3 == r10) goto L_0x004b
            r10 = 118(0x76, float:1.65E-43)
            if (r3 == r10) goto L_0x004b
            r10 = 128(0x80, float:1.794E-43)
            if (r3 == r10) goto L_0x004b
            r10 = 138(0x8a, float:1.93E-43)
            if (r3 != r10) goto L_0x0048
            goto L_0x004b
        L_0x0048:
            r10 = 1
            r11 = 0
            goto L_0x0084
        L_0x004b:
            int r10 = r0.readUnsignedExpGolombCodedInt()
            if (r10 != r2) goto L_0x0056
            boolean r11 = r0.readBit()
            goto L_0x0057
        L_0x0056:
            r11 = 0
        L_0x0057:
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
            boolean r12 = r0.readBit()
            if (r12 == 0) goto L_0x0084
            if (r10 == r2) goto L_0x006b
            r12 = 8
            goto L_0x006d
        L_0x006b:
            r12 = 12
        L_0x006d:
            r13 = 0
        L_0x006e:
            if (r13 >= r12) goto L_0x0084
            boolean r14 = r0.readBit()
            if (r14 == 0) goto L_0x0081
            r14 = 6
            if (r13 >= r14) goto L_0x007c
            r14 = 16
            goto L_0x007e
        L_0x007c:
            r14 = 64
        L_0x007e:
            skipScalingList(r0, r14)
        L_0x0081:
            int r13 = r13 + 1
            goto L_0x006e
        L_0x0084:
            int r12 = r0.readUnsignedExpGolombCodedInt()
            int r13 = r12 + 4
            int r14 = r0.readUnsignedExpGolombCodedInt()
            if (r14 != 0) goto L_0x0098
            int r12 = r0.readUnsignedExpGolombCodedInt()
            int r12 = r12 + 4
            r15 = r12
            goto L_0x00ba
        L_0x0098:
            if (r14 != r9) goto L_0x00b9
            boolean r12 = r0.readBit()
            r0.readSignedExpGolombCodedInt()
            r0.readSignedExpGolombCodedInt()
            int r15 = r0.readUnsignedExpGolombCodedInt()
            long r1 = (long) r15
            r15 = 0
        L_0x00aa:
            long r7 = (long) r15
            int r17 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r17 >= 0) goto L_0x00b5
            r0.readUnsignedExpGolombCodedInt()
            int r15 = r15 + 1
            goto L_0x00aa
        L_0x00b5:
            r16 = r12
            r15 = 0
            goto L_0x00bc
        L_0x00b9:
            r15 = 0
        L_0x00ba:
            r16 = 0
        L_0x00bc:
            int r7 = r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
            int r1 = r0.readUnsignedExpGolombCodedInt()
            int r1 = r1 + r9
            int r2 = r0.readUnsignedExpGolombCodedInt()
            int r2 = r2 + r9
            boolean r12 = r0.readBit()
            int r8 = 2 - r12
            int r8 = r8 * r2
            if (r12 != 0) goto L_0x00da
            r0.skipBit()
        L_0x00da:
            r0.skipBit()
            r2 = 16
            int r1 = r1 * 16
            int r8 = r8 * 16
            boolean r2 = r0.readBit()
            r17 = 2
            if (r2 == 0) goto L_0x0120
            int r2 = r0.readUnsignedExpGolombCodedInt()
            int r18 = r0.readUnsignedExpGolombCodedInt()
            int r19 = r0.readUnsignedExpGolombCodedInt()
            int r20 = r0.readUnsignedExpGolombCodedInt()
            if (r10 != 0) goto L_0x0102
            int r10 = 2 - r12
            r21 = 1
            goto L_0x0115
        L_0x0102:
            r9 = 3
            if (r10 != r9) goto L_0x0109
            r9 = 1
            r21 = 1
            goto L_0x010c
        L_0x0109:
            r9 = 1
            r21 = 2
        L_0x010c:
            if (r10 != r9) goto L_0x0110
            r10 = 2
            goto L_0x0111
        L_0x0110:
            r10 = 1
        L_0x0111:
            int r22 = 2 - r12
            int r10 = r10 * r22
        L_0x0115:
            int r2 = r2 + r18
            int r2 = r2 * r21
            int r1 = r1 - r2
            int r19 = r19 + r20
            int r19 = r19 * r10
            int r8 = r8 - r19
        L_0x0120:
            r23 = r8
            r8 = r1
            r1 = r23
            boolean r10 = r0.readBit()
            r18 = -1
            if (r10 == 0) goto L_0x01b4
            boolean r10 = r0.readBit()
            if (r10 == 0) goto L_0x016d
            r10 = 8
            int r2 = r0.readBits(r10)
            r10 = 255(0xff, float:3.57E-43)
            if (r2 != r10) goto L_0x014f
            r10 = 16
            int r2 = r0.readBits(r10)
            int r10 = r0.readBits(r10)
            if (r2 == 0) goto L_0x016d
            if (r10 == 0) goto L_0x016d
            float r2 = (float) r2
            float r10 = (float) r10
            float r2 = r2 / r10
            goto L_0x016f
        L_0x014f:
            float[] r10 = ASPECT_RATIO_IDC_VALUES
            int r9 = r10.length
            if (r2 >= r9) goto L_0x0157
            r2 = r10[r2]
            goto L_0x016f
        L_0x0157:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Unexpected aspect_ratio_idc value: "
            r9.append(r10)
            r9.append(r2)
            java.lang.String r2 = r9.toString()
            java.lang.String r9 = "NalUnitUtil"
            com.google.android.exoplayer2.util.Log.w(r9, r2)
        L_0x016d:
            r2 = 1065353216(0x3f800000, float:1.0)
        L_0x016f:
            boolean r9 = r0.readBit()
            if (r9 == 0) goto L_0x0178
            r0.skipBit()
        L_0x0178:
            boolean r9 = r0.readBit()
            if (r9 == 0) goto L_0x01b2
            r9 = 3
            r0.skipBits(r9)
            boolean r9 = r0.readBit()
            if (r9 == 0) goto L_0x018a
            r9 = 1
            goto L_0x018b
        L_0x018a:
            r9 = 2
        L_0x018b:
            boolean r10 = r0.readBit()
            if (r10 == 0) goto L_0x01ae
            r10 = 8
            int r17 = r0.readBits(r10)
            int r18 = r0.readBits(r10)
            r0.skipBits(r10)
            int r0 = com.google.android.exoplayer2.video.ColorInfo.isoColorPrimariesToColorSpace(r17)
            int r10 = com.google.android.exoplayer2.video.ColorInfo.isoTransferCharacteristicsToColorTransfer(r18)
            r17 = r0
            r18 = r9
            r19 = r10
            r10 = r2
            goto L_0x01ba
        L_0x01ae:
            r10 = r2
            r18 = r9
            goto L_0x01b6
        L_0x01b2:
            r10 = r2
            goto L_0x01b6
        L_0x01b4:
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x01b6:
            r17 = -1
            r19 = -1
        L_0x01ba:
            com.google.android.exoplayer2.util.NalUnitUtil$SpsData r0 = new com.google.android.exoplayer2.util.NalUnitUtil$SpsData
            r2 = r0
            r9 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.NalUnitUtil.parseSpsNalUnitPayload(byte[], int, int):com.google.android.exoplayer2.util.NalUnitUtil$SpsData");
    }

    private static void skipH265ScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (!parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                } else {
                    int min = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                    }
                    for (int i13 = 0; i13 < min; i13++) {
                        parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                    }
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    private static void skipScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray, int i10) {
        int i11 = 8;
        int i12 = 8;
        for (int i13 = 0; i13 < i10; i13++) {
            if (i11 != 0) {
                i11 = ((parsableNalUnitBitArray.readSignedExpGolombCodedInt() + i12) + 256) % 256;
            }
            if (i11 != 0) {
                i12 = i11;
            }
        }
    }

    private static void skipShortTermReferencePictureSets(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        boolean z10;
        int i10;
        int i11;
        int readUnsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int[] iArr = new int[0];
        int[] iArr2 = new int[0];
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < readUnsignedExpGolombCodedInt; i14++) {
            if (i14 == 0 || !parsableNalUnitBitArray.readBit()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                int i15 = i12 + i13;
                int readUnsignedExpGolombCodedInt2 = (1 - ((parsableNalUnitBitArray.readBit() ? 1 : 0) * true)) * (parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1);
                int i16 = i15 + 1;
                boolean[] zArr = new boolean[i16];
                for (int i17 = 0; i17 <= i15; i17++) {
                    if (!parsableNalUnitBitArray.readBit()) {
                        zArr[i17] = parsableNalUnitBitArray.readBit();
                    } else {
                        zArr[i17] = true;
                    }
                }
                int[] iArr3 = new int[i16];
                int[] iArr4 = new int[i16];
                int i18 = 0;
                for (int i19 = i13 - 1; i19 >= 0; i19--) {
                    int i20 = iArr2[i19] + readUnsignedExpGolombCodedInt2;
                    if (i20 < 0 && zArr[i12 + i19]) {
                        iArr3[i18] = i20;
                        i18++;
                    }
                }
                if (readUnsignedExpGolombCodedInt2 < 0 && zArr[i15]) {
                    iArr3[i18] = readUnsignedExpGolombCodedInt2;
                    i18++;
                }
                for (int i21 = 0; i21 < i12; i21++) {
                    int i22 = iArr[i21] + readUnsignedExpGolombCodedInt2;
                    if (i22 < 0 && zArr[i21]) {
                        iArr3[i18] = i22;
                        i18++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr3, i18);
                int i23 = 0;
                for (int i24 = i12 - 1; i24 >= 0; i24--) {
                    int i25 = iArr[i24] + readUnsignedExpGolombCodedInt2;
                    if (i25 > 0 && zArr[i24]) {
                        iArr4[i23] = i25;
                        i23++;
                    }
                }
                if (readUnsignedExpGolombCodedInt2 > 0 && zArr[i15]) {
                    iArr4[i23] = readUnsignedExpGolombCodedInt2;
                    i23++;
                }
                for (int i26 = 0; i26 < i13; i26++) {
                    int i27 = iArr2[i26] + readUnsignedExpGolombCodedInt2;
                    if (i27 > 0 && zArr[i12 + i26]) {
                        iArr4[i23] = i27;
                        i23++;
                    }
                }
                iArr2 = Arrays.copyOf(iArr4, i23);
                iArr = copyOf;
                i12 = i18;
                i13 = i23;
            } else {
                int readUnsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int readUnsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int[] iArr5 = new int[readUnsignedExpGolombCodedInt3];
                for (int i28 = 0; i28 < readUnsignedExpGolombCodedInt3; i28++) {
                    if (i28 > 0) {
                        i11 = iArr5[i28 - 1];
                    } else {
                        i11 = 0;
                    }
                    iArr5[i28] = i11 - (parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1);
                    parsableNalUnitBitArray.skipBit();
                }
                int[] iArr6 = new int[readUnsignedExpGolombCodedInt4];
                for (int i29 = 0; i29 < readUnsignedExpGolombCodedInt4; i29++) {
                    if (i29 > 0) {
                        i10 = iArr6[i29 - 1];
                    } else {
                        i10 = 0;
                    }
                    iArr6[i29] = i10 + parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
                    parsableNalUnitBitArray.skipBit();
                }
                int[] iArr7 = iArr5;
                i12 = readUnsignedExpGolombCodedInt3;
                iArr = iArr7;
                int[] iArr8 = iArr6;
                i13 = readUnsignedExpGolombCodedInt4;
                iArr2 = iArr8;
            }
        }
    }

    public static int unescapeStream(byte[] bArr, int i10) {
        int i11;
        synchronized (scratchEscapePositionsLock) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                try {
                    i12 = findNextUnescapeIndex(bArr, i12, i10);
                    if (i12 < i10) {
                        int[] iArr = scratchEscapePositions;
                        if (iArr.length <= i13) {
                            scratchEscapePositions = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        scratchEscapePositions[i13] = i12;
                        i12 += 3;
                        i13++;
                    }
                } finally {
                }
            }
            i11 = i10 - i13;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = scratchEscapePositions[i16] - i15;
                System.arraycopy(bArr, i15, bArr, i14, i17);
                int i18 = i14 + i17;
                int i19 = i18 + 1;
                bArr[i18] = 0;
                i14 = i19 + 1;
                bArr[i19] = 0;
                i15 += i17 + 3;
            }
            System.arraycopy(bArr, i15, bArr, i14, i11 - i14);
        }
        return i11;
    }
}
