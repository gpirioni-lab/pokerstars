package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

@Deprecated
final class EventSampleStream implements SampleStream {
    private int currentIndex;
    private final EventMessageEncoder eventMessageEncoder = new EventMessageEncoder();
    private EventStream eventStream;
    private boolean eventStreamAppendable;
    private long[] eventTimesUs;
    private boolean isFormatSentDownstream;
    private long pendingSeekPositionUs = C.TIME_UNSET;
    private final Format upstreamFormat;

    public EventSampleStream(EventStream eventStream2, Format format, boolean z10) {
        this.upstreamFormat = format;
        this.eventStream = eventStream2;
        this.eventTimesUs = eventStream2.presentationTimesUs;
        updateEventStream(eventStream2, z10);
    }

    public String eventStreamId() {
        return this.eventStream.id();
    }

    public boolean isReady() {
        return true;
    }

    public void maybeThrowError() throws IOException {
    }

    public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i10) {
        boolean z10;
        int i11 = this.currentIndex;
        if (i11 == this.eventTimesUs.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !this.eventStreamAppendable) {
            decoderInputBuffer.setFlags(4);
            return -4;
        } else if ((i10 & 2) != 0 || !this.isFormatSentDownstream) {
            formatHolder.format = this.upstreamFormat;
            this.isFormatSentDownstream = true;
            return -5;
        } else if (z10) {
            return -3;
        } else {
            if ((i10 & 1) == 0) {
                this.currentIndex = i11 + 1;
            }
            if ((i10 & 4) == 0) {
                byte[] encode = this.eventMessageEncoder.encode(this.eventStream.events[i11]);
                decoderInputBuffer.ensureSpaceForWrite(encode.length);
                decoderInputBuffer.data.put(encode);
            }
            decoderInputBuffer.timeUs = this.eventTimesUs[i11];
            decoderInputBuffer.setFlags(1);
            return -4;
        }
    }

    public void seekToUs(long j10) {
        boolean z10 = true;
        int binarySearchCeil = Util.binarySearchCeil(this.eventTimesUs, j10, true, false);
        this.currentIndex = binarySearchCeil;
        if (!this.eventStreamAppendable || binarySearchCeil != this.eventTimesUs.length) {
            z10 = false;
        }
        if (!z10) {
            j10 = C.TIME_UNSET;
        }
        this.pendingSeekPositionUs = j10;
    }

    public int skipData(long j10) {
        int max = Math.max(this.currentIndex, Util.binarySearchCeil(this.eventTimesUs, j10, true, false));
        int i10 = max - this.currentIndex;
        this.currentIndex = max;
        return i10;
    }

    public void updateEventStream(EventStream eventStream2, boolean z10) {
        long j10;
        int i10 = this.currentIndex;
        if (i10 == 0) {
            j10 = -9223372036854775807L;
        } else {
            j10 = this.eventTimesUs[i10 - 1];
        }
        this.eventStreamAppendable = z10;
        this.eventStream = eventStream2;
        long[] jArr = eventStream2.presentationTimesUs;
        this.eventTimesUs = jArr;
        long j11 = this.pendingSeekPositionUs;
        if (j11 != C.TIME_UNSET) {
            seekToUs(j11);
        } else if (j10 != C.TIME_UNSET) {
            this.currentIndex = Util.binarySearchCeil(jArr, j10, false, false);
        }
    }
}
