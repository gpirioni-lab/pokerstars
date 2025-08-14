package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

@Deprecated
final class WavSeekMap implements SeekMap {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final WavFormat wavFormat;

    public WavSeekMap(WavFormat wavFormat2, int i10, long j10, long j11) {
        this.wavFormat = wavFormat2;
        this.framesPerBlock = i10;
        this.firstBlockPosition = j10;
        long j12 = (j11 - j10) / ((long) wavFormat2.blockSize);
        this.blockCount = j12;
        this.durationUs = blockIndexToTimeUs(j12);
    }

    private long blockIndexToTimeUs(long j10) {
        return Util.scaleLargeTimestamp(j10 * ((long) this.framesPerBlock), 1000000, (long) this.wavFormat.frameRateHz);
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public SeekMap.SeekPoints getSeekPoints(long j10) {
        long constrainValue = Util.constrainValue((((long) this.wavFormat.frameRateHz) * j10) / (((long) this.framesPerBlock) * 1000000), 0, this.blockCount - 1);
        long j11 = this.firstBlockPosition + (((long) this.wavFormat.blockSize) * constrainValue);
        long blockIndexToTimeUs = blockIndexToTimeUs(constrainValue);
        SeekPoint seekPoint = new SeekPoint(blockIndexToTimeUs, j11);
        if (blockIndexToTimeUs >= j10 || constrainValue == this.blockCount - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j12 = constrainValue + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(blockIndexToTimeUs(j12), this.firstBlockPosition + (((long) this.wavFormat.blockSize) * j12)));
    }

    public boolean isSeekable() {
        return true;
    }
}
