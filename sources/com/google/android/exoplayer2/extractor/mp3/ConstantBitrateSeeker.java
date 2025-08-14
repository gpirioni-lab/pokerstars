package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;

@Deprecated
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    public ConstantBitrateSeeker(long j10, long j11, MpegAudioUtil.Header header, boolean z10) {
        super(j10, j11, header.bitrate, header.frameSize, z10);
    }

    public long getDataEndPosition() {
        return -1;
    }

    public long getTimeUs(long j10) {
        return getTimeUsAtPosition(j10);
    }
}
