package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Util;

@Deprecated
final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        private Results(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.offsets = jArr;
            this.sizes = iArr;
            this.maximumSize = i10;
            this.timestamps = jArr2;
            this.flags = iArr2;
            this.duration = j10;
        }
    }

    private FixedSampleSizeRechunker() {
    }

    public static Results rechunk(int i10, long[] jArr, int[] iArr, long j10) {
        int[] iArr2 = iArr;
        int i11 = 8192 / i10;
        int i12 = 0;
        for (int ceilDivide : iArr2) {
            i12 += Util.ceilDivide(ceilDivide, i11);
        }
        long[] jArr2 = new long[i12];
        int[] iArr3 = new int[i12];
        long[] jArr3 = new long[i12];
        int[] iArr4 = new int[i12];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < iArr2.length; i16++) {
            int i17 = iArr2[i16];
            long j11 = jArr[i16];
            while (i17 > 0) {
                int min = Math.min(i11, i17);
                jArr2[i14] = j11;
                int i18 = i10 * min;
                iArr3[i14] = i18;
                i15 = Math.max(i15, i18);
                jArr3[i14] = ((long) i13) * j10;
                iArr4[i14] = 1;
                j11 += (long) iArr3[i14];
                i13 += min;
                i17 -= min;
                i14++;
            }
        }
        return new Results(jArr2, iArr3, i15, jArr3, iArr4, j10 * ((long) i13));
    }
}
