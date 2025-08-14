package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.plaid.internal.f;

@Deprecated
final class RtpH263Reader implements RtpPayloadReader {
    private static final int I_VOP = 0;
    private static final int MEDIA_CLOCK_FREQUENCY = 90000;
    private static final int PICTURE_START_CODE = 128;
    private static final String TAG = "RtpH263Reader";
    private long firstReceivedTimestamp = C.TIME_UNSET;
    private int fragmentedSampleSizeBytes;
    private long fragmentedSampleTimeUs;
    private boolean gotFirstPacketOfH263Frame;
    private int height;
    private boolean isKeyFrame;
    private boolean isOutputFormatSet;
    private final RtpPayloadFormat payloadFormat;
    private int previousSequenceNumber = -1;
    private long startTimeOffsetUs;
    private TrackOutput trackOutput;
    private int width;

    public RtpH263Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.payloadFormat = rtpPayloadFormat;
    }

    private void outputSampleMetadataForFragmentedPackets() {
        long j10 = this.fragmentedSampleTimeUs;
        boolean z10 = this.isKeyFrame;
        ((TrackOutput) Assertions.checkNotNull(this.trackOutput)).sampleMetadata(j10, z10 ? 1 : 0, this.fragmentedSampleSizeBytes, 0, (TrackOutput.CryptoData) null);
        this.fragmentedSampleSizeBytes = 0;
        this.fragmentedSampleTimeUs = C.TIME_UNSET;
        this.isKeyFrame = false;
        this.gotFirstPacketOfH263Frame = false;
    }

    private void parseVopHeader(ParsableByteArray parsableByteArray, boolean z10) {
        int position = parsableByteArray.getPosition();
        boolean z11 = false;
        if (((parsableByteArray.readUnsignedInt() >> 10) & 63) == 32) {
            int peekUnsignedByte = parsableByteArray.peekUnsignedByte();
            int i10 = (peekUnsignedByte >> 1) & 1;
            if (!z10 && i10 == 0) {
                int i11 = (peekUnsignedByte >> 2) & 7;
                if (i11 == 1) {
                    this.width = 128;
                    this.height = 96;
                } else {
                    int i12 = i11 - 2;
                    this.width = f.SDK_ASSET_ILLUSTRATION_PLAID_LOGO_NAVBAR_DARK_APPEARANCE_VALUE << i12;
                    this.height = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE << i12;
                }
            }
            parsableByteArray.setPosition(position);
            if (i10 == 0) {
                z11 = true;
            }
            this.isKeyFrame = z11;
            return;
        }
        parsableByteArray.setPosition(position);
        this.isKeyFrame = false;
    }

    public void consume(ParsableByteArray parsableByteArray, long j10, int i10, boolean z10) {
        boolean z11;
        Assertions.checkStateNotNull(this.trackOutput);
        int position = parsableByteArray.getPosition();
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        if ((readUnsignedShort & 1024) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((readUnsignedShort & 512) == 0 && (readUnsignedShort & 504) == 0 && (readUnsignedShort & 7) == 0) {
            if (z11) {
                if (this.gotFirstPacketOfH263Frame && this.fragmentedSampleSizeBytes > 0) {
                    outputSampleMetadataForFragmentedPackets();
                }
                this.gotFirstPacketOfH263Frame = true;
                if ((parsableByteArray.peekUnsignedByte() & f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE) < 128) {
                    Log.w(TAG, "Picture start Code (PSC) missing, dropping packet.");
                    return;
                }
                parsableByteArray.getData()[position] = 0;
                parsableByteArray.getData()[position + 1] = 0;
                parsableByteArray.setPosition(position);
            } else if (this.gotFirstPacketOfH263Frame) {
                int nextSequenceNumber = RtpPacket.getNextSequenceNumber(this.previousSequenceNumber);
                if (i10 < nextSequenceNumber) {
                    Log.w(TAG, Util.formatInvariant("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(nextSequenceNumber), Integer.valueOf(i10)));
                    return;
                }
            } else {
                Log.w(TAG, "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                return;
            }
            if (this.fragmentedSampleSizeBytes == 0) {
                parseVopHeader(parsableByteArray, this.isOutputFormatSet);
                if (!this.isOutputFormatSet && this.isKeyFrame) {
                    int i11 = this.width;
                    Format format = this.payloadFormat.format;
                    if (!(i11 == format.width && this.height == format.height)) {
                        this.trackOutput.format(format.buildUpon().setWidth(this.width).setHeight(this.height).build());
                    }
                    this.isOutputFormatSet = true;
                }
            }
            int bytesLeft = parsableByteArray.bytesLeft();
            this.trackOutput.sampleData(parsableByteArray, bytesLeft);
            this.fragmentedSampleSizeBytes += bytesLeft;
            this.fragmentedSampleTimeUs = RtpReaderUtils.toSampleTimeUs(this.startTimeOffsetUs, j10, this.firstReceivedTimestamp, MEDIA_CLOCK_FREQUENCY);
            if (z10) {
                outputSampleMetadataForFragmentedPackets();
            }
            this.previousSequenceNumber = i10;
            return;
        }
        Log.w(TAG, "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
    }

    public void createTracks(ExtractorOutput extractorOutput, int i10) {
        TrackOutput track = extractorOutput.track(i10, 2);
        this.trackOutput = track;
        track.format(this.payloadFormat.format);
    }

    public void onReceivingFirstPacket(long j10, int i10) {
        boolean z10;
        if (this.firstReceivedTimestamp == C.TIME_UNSET) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkState(z10);
        this.firstReceivedTimestamp = j10;
    }

    public void seek(long j10, long j11) {
        this.firstReceivedTimestamp = j10;
        this.fragmentedSampleSizeBytes = 0;
        this.startTimeOffsetUs = j11;
    }
}
