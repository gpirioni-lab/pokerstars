package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

@Deprecated
public final class FlacSeekTableSeekMap implements SeekMap {
    private final long firstFrameOffset;
    private final FlacStreamMetadata flacStreamMetadata;

    public FlacSeekTableSeekMap(FlacStreamMetadata flacStreamMetadata2, long j10) {
        this.flacStreamMetadata = flacStreamMetadata2;
        this.firstFrameOffset = j10;
    }

    private SeekPoint getSeekPoint(long j10, long j11) {
        return new SeekPoint((j10 * 1000000) / ((long) this.flacStreamMetadata.sampleRate), this.firstFrameOffset + j11);
    }

    public long getDurationUs() {
        return this.flacStreamMetadata.getDurationUs();
    }

    public SeekMap.SeekPoints getSeekPoints(long j10) {
        long j11;
        Assertions.checkStateNotNull(this.flacStreamMetadata.seekTable);
        FlacStreamMetadata flacStreamMetadata2 = this.flacStreamMetadata;
        FlacStreamMetadata.SeekTable seekTable = flacStreamMetadata2.seekTable;
        long[] jArr = seekTable.pointSampleNumbers;
        long[] jArr2 = seekTable.pointOffsets;
        int binarySearchFloor = Util.binarySearchFloor(jArr, flacStreamMetadata2.getSampleNumber(j10), true, false);
        long j12 = 0;
        if (binarySearchFloor == -1) {
            j11 = 0;
        } else {
            j11 = jArr[binarySearchFloor];
        }
        if (binarySearchFloor != -1) {
            j12 = jArr2[binarySearchFloor];
        }
        SeekPoint seekPoint = getSeekPoint(j11, j12);
        if (seekPoint.timeUs == j10 || binarySearchFloor == jArr.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i10 = binarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, getSeekPoint(jArr[i10], jArr2[i10]));
    }

    public boolean isSeekable() {
        return true;
    }
}
