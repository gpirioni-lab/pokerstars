package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.SignedBytes;

@Deprecated
final class RtpH265Reader implements RtpPayloadReader {
    private static final int FU_PAYLOAD_OFFSET = 3;
    private static final int MEDIA_CLOCK_FREQUENCY = 90000;
    private static final int NAL_IDR_N_LP = 20;
    private static final int NAL_IDR_W_RADL = 19;
    private static final int RTP_PACKET_TYPE_AP = 48;
    private static final int RTP_PACKET_TYPE_FU = 49;
    private static final String TAG = "RtpH265Reader";
    private int bufferFlags;
    private long firstReceivedTimestamp;
    private int fragmentedSampleSizeBytes;
    private final ParsableByteArray fuScratchBuffer = new ParsableByteArray();
    private final ParsableByteArray nalStartCodeArray = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
    private final RtpPayloadFormat payloadFormat;
    private int previousSequenceNumber;
    private long startTimeOffsetUs;
    private TrackOutput trackOutput;

    public RtpH265Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.payloadFormat = rtpPayloadFormat;
        this.firstReceivedTimestamp = C.TIME_UNSET;
        this.previousSequenceNumber = -1;
    }

    private static int getBufferFlagsFromNalType(int i10) {
        return (i10 == 19 || i10 == 20) ? 1 : 0;
    }

    private void processFragmentationUnitPacket(ParsableByteArray parsableByteArray, int i10) throws ParserException {
        boolean z10;
        boolean z11;
        if (parsableByteArray.getData().length >= 3) {
            byte b10 = parsableByteArray.getData()[1] & 7;
            byte b11 = parsableByteArray.getData()[2];
            byte b12 = b11 & 63;
            if ((b11 & 128) > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((b11 & SignedBytes.MAX_POWER_OF_TWO) > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10) {
                this.fragmentedSampleSizeBytes += writeStartCode();
                parsableByteArray.getData()[1] = (byte) ((b12 << 1) & 127);
                parsableByteArray.getData()[2] = (byte) b10;
                this.fuScratchBuffer.reset(parsableByteArray.getData());
                this.fuScratchBuffer.setPosition(1);
            } else {
                int i11 = (this.previousSequenceNumber + 1) % 65535;
                if (i10 != i11) {
                    Log.w(TAG, Util.formatInvariant("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i11), Integer.valueOf(i10)));
                    return;
                }
                this.fuScratchBuffer.reset(parsableByteArray.getData());
                this.fuScratchBuffer.setPosition(3);
            }
            int bytesLeft = this.fuScratchBuffer.bytesLeft();
            this.trackOutput.sampleData(this.fuScratchBuffer, bytesLeft);
            this.fragmentedSampleSizeBytes += bytesLeft;
            if (z11) {
                this.bufferFlags = getBufferFlagsFromNalType(b12);
                return;
            }
            return;
        }
        throw ParserException.createForMalformedManifest("Malformed FU header.", (Throwable) null);
    }

    private void processSingleNalUnitPacket(ParsableByteArray parsableByteArray) {
        int bytesLeft = parsableByteArray.bytesLeft();
        this.fragmentedSampleSizeBytes += writeStartCode();
        this.trackOutput.sampleData(parsableByteArray, bytesLeft);
        this.fragmentedSampleSizeBytes += bytesLeft;
        this.bufferFlags = getBufferFlagsFromNalType((parsableByteArray.getData()[0] >> 1) & 63);
    }

    private int writeStartCode() {
        this.nalStartCodeArray.setPosition(0);
        int bytesLeft = this.nalStartCodeArray.bytesLeft();
        ((TrackOutput) Assertions.checkNotNull(this.trackOutput)).sampleData(this.nalStartCodeArray, bytesLeft);
        return bytesLeft;
    }

    public void consume(ParsableByteArray parsableByteArray, long j10, int i10, boolean z10) throws ParserException {
        int i11 = i10;
        if (parsableByteArray.getData().length != 0) {
            int i12 = (parsableByteArray.getData()[0] >> 1) & 63;
            Assertions.checkStateNotNull(this.trackOutput);
            if (i12 >= 0 && i12 < 48) {
                processSingleNalUnitPacket(parsableByteArray);
            } else if (i12 == 48) {
                throw new UnsupportedOperationException("need to implement processAggregationPacket");
            } else if (i12 == 49) {
                processFragmentationUnitPacket(parsableByteArray, i11);
            } else {
                throw ParserException.createForMalformedManifest(String.format("RTP H265 payload type [%d] not supported.", new Object[]{Integer.valueOf(i12)}), (Throwable) null);
            }
            if (z10) {
                long j11 = j10;
                if (this.firstReceivedTimestamp == C.TIME_UNSET) {
                    this.firstReceivedTimestamp = j11;
                }
                long sampleTimeUs = RtpReaderUtils.toSampleTimeUs(this.startTimeOffsetUs, j10, this.firstReceivedTimestamp, MEDIA_CLOCK_FREQUENCY);
                this.trackOutput.sampleMetadata(sampleTimeUs, this.bufferFlags, this.fragmentedSampleSizeBytes, 0, (TrackOutput.CryptoData) null);
                this.fragmentedSampleSizeBytes = 0;
            }
            this.previousSequenceNumber = i11;
            return;
        }
        throw ParserException.createForMalformedManifest("Empty RTP data packet.", (Throwable) null);
    }

    public void createTracks(ExtractorOutput extractorOutput, int i10) {
        TrackOutput track = extractorOutput.track(i10, 2);
        this.trackOutput = track;
        track.format(this.payloadFormat.format);
    }

    public void onReceivingFirstPacket(long j10, int i10) {
    }

    public void seek(long j10, long j11) {
        this.firstReceivedTimestamp = j10;
        this.fragmentedSampleSizeBytes = 0;
        this.startTimeOffsetUs = j11;
    }
}
