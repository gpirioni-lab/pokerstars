package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

@Deprecated
final class VbriSeeker implements Seeker {
    private static final String TAG = "VbriSeeker";
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] jArr, long[] jArr2, long j10, long j11) {
        this.timesUs = jArr;
        this.positions = jArr2;
        this.durationUs = j10;
        this.dataEndPosition = j11;
    }

    @Nullable
    public static VbriSeeker create(long j10, long j11, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int i10;
        int i11;
        long j12 = j10;
        MpegAudioUtil.Header header2 = header;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        parsableByteArray2.skipBytes(10);
        int readInt = parsableByteArray.readInt();
        if (readInt <= 0) {
            return null;
        }
        int i12 = header2.sampleRate;
        long j13 = (long) readInt;
        if (i12 >= 32000) {
            i10 = 1152;
        } else {
            i10 = 576;
        }
        long scaleLargeTimestamp = Util.scaleLargeTimestamp(j13, 1000000 * ((long) i10), (long) i12);
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
        int readUnsignedShort3 = parsableByteArray.readUnsignedShort();
        parsableByteArray2.skipBytes(2);
        long j14 = j11 + ((long) header2.frameSize);
        long[] jArr = new long[readUnsignedShort];
        long[] jArr2 = new long[readUnsignedShort];
        int i13 = 0;
        long j15 = j11;
        while (i13 < readUnsignedShort) {
            int i14 = readUnsignedShort2;
            jArr[i13] = (((long) i13) * scaleLargeTimestamp) / ((long) readUnsignedShort);
            long j16 = j14;
            jArr2[i13] = Math.max(j15, j16);
            if (readUnsignedShort3 == 1) {
                i11 = parsableByteArray.readUnsignedByte();
            } else if (readUnsignedShort3 == 2) {
                i11 = parsableByteArray.readUnsignedShort();
            } else if (readUnsignedShort3 == 3) {
                i11 = parsableByteArray.readUnsignedInt24();
            } else if (readUnsignedShort3 != 4) {
                return null;
            } else {
                i11 = parsableByteArray.readUnsignedIntToInt();
            }
            long j17 = (long) i11;
            int i15 = i14;
            j15 += j17 * ((long) i15);
            i13++;
            jArr = jArr;
            readUnsignedShort2 = i15;
            j14 = j16;
        }
        long[] jArr3 = jArr;
        if (!(j12 == -1 || j12 == j15)) {
            Log.w(TAG, "VBRI data size mismatch: " + j12 + ", " + j15);
        }
        return new VbriSeeker(jArr3, jArr2, scaleLargeTimestamp, j15);
    }

    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public SeekMap.SeekPoints getSeekPoints(long j10) {
        int binarySearchFloor = Util.binarySearchFloor(this.timesUs, j10, true, true);
        SeekPoint seekPoint = new SeekPoint(this.timesUs[binarySearchFloor], this.positions[binarySearchFloor]);
        if (seekPoint.timeUs >= j10 || binarySearchFloor == this.timesUs.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i10 = binarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.timesUs[i10], this.positions[i10]));
    }

    public long getTimeUs(long j10) {
        return this.timesUs[Util.binarySearchFloor(this.positions, j10, true, true)];
    }

    public boolean isSeekable() {
        return true;
    }
}
