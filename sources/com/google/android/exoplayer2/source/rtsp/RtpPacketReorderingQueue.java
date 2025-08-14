package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.TreeSet;

@Deprecated
final class RtpPacketReorderingQueue {
    @VisibleForTesting
    static final int MAX_SEQUENCE_LEAP_ALLOWED = 1000;
    private static final int QUEUE_SIZE_THRESHOLD_FOR_RESET = 5000;
    private int lastDequeuedSequenceNumber;
    private int lastReceivedSequenceNumber;
    private final TreeSet<RtpPacketContainer> packetQueue = new TreeSet<>(new c());
    private boolean started;

    private static final class RtpPacketContainer {
        public final RtpPacket packet;
        public final long receivedTimestampMs;

        public RtpPacketContainer(RtpPacket rtpPacket, long j10) {
            this.packet = rtpPacket;
            this.receivedTimestampMs = j10;
        }
    }

    public RtpPacketReorderingQueue() {
        reset();
    }

    private synchronized void addToQueue(RtpPacketContainer rtpPacketContainer) {
        this.lastReceivedSequenceNumber = rtpPacketContainer.packet.sequenceNumber;
        this.packetQueue.add(rtpPacketContainer);
    }

    /* access modifiers changed from: private */
    public static int calculateSequenceNumberShift(int i10, int i11) {
        int min;
        int i12 = i10 - i11;
        if (Math.abs(i12) <= 1000 || (min = (Math.min(i10, i11) - Math.max(i10, i11)) + 65535) >= 1000) {
            return i12;
        }
        if (i10 < i11) {
            return min;
        }
        return -min;
    }

    public synchronized boolean offer(RtpPacket rtpPacket, long j10) {
        if (this.packetQueue.size() < 5000) {
            int i10 = rtpPacket.sequenceNumber;
            if (!this.started) {
                reset();
                this.lastDequeuedSequenceNumber = RtpPacket.getPreviousSequenceNumber(i10);
                this.started = true;
                addToQueue(new RtpPacketContainer(rtpPacket, j10));
                return true;
            } else if (Math.abs(calculateSequenceNumberShift(i10, RtpPacket.getNextSequenceNumber(this.lastReceivedSequenceNumber))) >= 1000) {
                this.lastDequeuedSequenceNumber = RtpPacket.getPreviousSequenceNumber(i10);
                this.packetQueue.clear();
                addToQueue(new RtpPacketContainer(rtpPacket, j10));
                return true;
            } else if (calculateSequenceNumberShift(i10, this.lastDequeuedSequenceNumber) <= 0) {
                return false;
            } else {
                addToQueue(new RtpPacketContainer(rtpPacket, j10));
                return true;
            }
        } else {
            throw new IllegalStateException("Queue size limit of 5000 reached.");
        }
    }

    @Nullable
    public synchronized RtpPacket poll(long j10) {
        if (this.packetQueue.isEmpty()) {
            return null;
        }
        RtpPacketContainer first = this.packetQueue.first();
        int i10 = first.packet.sequenceNumber;
        if (i10 != RtpPacket.getNextSequenceNumber(this.lastDequeuedSequenceNumber) && j10 < first.receivedTimestampMs) {
            return null;
        }
        this.packetQueue.pollFirst();
        this.lastDequeuedSequenceNumber = i10;
        return first.packet;
    }

    public synchronized void reset() {
        this.packetQueue.clear();
        this.started = false;
        this.lastDequeuedSequenceNumber = -1;
        this.lastReceivedSequenceNumber = -1;
    }
}
