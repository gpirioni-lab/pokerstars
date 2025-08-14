package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

@Deprecated
final class RtpAmrReader implements RtpPayloadReader {
    private static final int[] AMR_NB_FRAME_TYPE_INDEX_TO_FRAME_SIZE = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] AMR_WB_FRAME_TYPE_INDEX_TO_FRAME_SIZE = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final String TAG = "RtpAmrReader";
    private long firstReceivedTimestamp = C.TIME_UNSET;
    private final boolean isWideBand;
    private final RtpPayloadFormat payloadFormat;
    private int previousSequenceNumber = -1;
    private final int sampleRate;
    private long startTimeOffsetUs = 0;
    private TrackOutput trackOutput;

    public RtpAmrReader(RtpPayloadFormat rtpPayloadFormat) {
        this.payloadFormat = rtpPayloadFormat;
        this.isWideBand = MimeTypes.AUDIO_AMR_WB.equals(Assertions.checkNotNull(rtpPayloadFormat.format.sampleMimeType));
        this.sampleRate = rtpPayloadFormat.clockRate;
    }

    public static int getFrameSize(int i10, boolean z10) {
        boolean z11;
        String str;
        if ((i10 < 0 || i10 > 8) && i10 != 15) {
            z11 = false;
        } else {
            z11 = true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        if (z10) {
            str = "WB";
        } else {
            str = "NB";
        }
        sb2.append(str);
        sb2.append(" frame type ");
        sb2.append(i10);
        Assertions.checkArgument(z11, sb2.toString());
        if (z10) {
            return AMR_WB_FRAME_TYPE_INDEX_TO_FRAME_SIZE[i10];
        }
        return AMR_NB_FRAME_TYPE_INDEX_TO_FRAME_SIZE[i10];
    }

    public void consume(ParsableByteArray parsableByteArray, long j10, int i10, boolean z10) {
        int nextSequenceNumber;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        int i11 = i10;
        Assertions.checkStateNotNull(this.trackOutput);
        int i12 = this.previousSequenceNumber;
        boolean z11 = false;
        if (!(i12 == -1 || i11 == (nextSequenceNumber = RtpPacket.getNextSequenceNumber(i12)))) {
            Log.w(TAG, Util.formatInvariant("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(nextSequenceNumber), Integer.valueOf(i10)));
        }
        parsableByteArray2.skipBytes(1);
        int frameSize = getFrameSize((parsableByteArray.peekUnsignedByte() >> 3) & 15, this.isWideBand);
        int bytesLeft = parsableByteArray.bytesLeft();
        if (bytesLeft == frameSize) {
            z11 = true;
        }
        Assertions.checkArgument(z11, "compound payload not supported currently");
        this.trackOutput.sampleData(parsableByteArray2, bytesLeft);
        this.trackOutput.sampleMetadata(RtpReaderUtils.toSampleTimeUs(this.startTimeOffsetUs, j10, this.firstReceivedTimestamp, this.sampleRate), 1, bytesLeft, 0, (TrackOutput.CryptoData) null);
        this.previousSequenceNumber = i11;
    }

    public void createTracks(ExtractorOutput extractorOutput, int i10) {
        TrackOutput track = extractorOutput.track(i10, 1);
        this.trackOutput = track;
        track.format(this.payloadFormat.format);
    }

    public void onReceivingFirstPacket(long j10, int i10) {
        this.firstReceivedTimestamp = j10;
    }

    public void seek(long j10, long j11) {
        this.firstReceivedTimestamp = j10;
        this.startTimeOffsetUs = j11;
    }
}
