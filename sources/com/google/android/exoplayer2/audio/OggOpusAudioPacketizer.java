package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

@Deprecated
public final class OggOpusAudioPacketizer {
    private static final int CHECKSUM_INDEX = 22;
    private static final int FIRST_AUDIO_SAMPLE_PAGE_SEQUENCE_NUMBER = 2;
    private static final byte[] OGG_DEFAULT_COMMENT_HEADER_PAGE = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, ISO7816.INS_MANAGE_CHANNEL, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    private static final byte[] OGG_DEFAULT_ID_HEADER_PAGE = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, ISO7816.INS_MANAGE_CHANNEL, 117, 115, 72, 101, 97, ISOFileInfo.FMD_BYTE, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};
    private static final int OGG_PACKET_HEADER_LENGTH = 28;
    private static final int SERIAL_NUMBER = 0;
    private int granulePosition = 0;
    private ByteBuffer outputBuffer = AudioProcessor.EMPTY_BUFFER;
    private int pageSequenceNumber = 2;

    private ByteBuffer packetizeInternal(ByteBuffer byteBuffer, @Nullable byte[] bArr) {
        int i10;
        int i11;
        ByteBuffer byteBuffer2 = byteBuffer;
        byte[] bArr2 = bArr;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i12 = limit - position;
        int i13 = (i12 + 255) / 255;
        int i14 = i13 + 27 + i12;
        if (this.pageSequenceNumber == 2) {
            if (bArr2 != null) {
                i11 = bArr2.length + 28;
            } else {
                i11 = OGG_DEFAULT_ID_HEADER_PAGE.length;
            }
            i14 += OGG_DEFAULT_COMMENT_HEADER_PAGE.length + i11;
            i10 = i11;
        } else {
            i10 = 0;
        }
        ByteBuffer replaceOutputBuffer = replaceOutputBuffer(i14);
        if (this.pageSequenceNumber == 2) {
            if (bArr2 != null) {
                writeOggIdHeaderPage(replaceOutputBuffer, bArr2);
            } else {
                replaceOutputBuffer.put(OGG_DEFAULT_ID_HEADER_PAGE);
            }
            replaceOutputBuffer.put(OGG_DEFAULT_COMMENT_HEADER_PAGE);
        }
        int parsePacketAudioSampleCount = this.granulePosition + OpusUtil.parsePacketAudioSampleCount(byteBuffer);
        this.granulePosition = parsePacketAudioSampleCount;
        ByteBuffer byteBuffer3 = replaceOutputBuffer;
        writeOggPacketHeader(replaceOutputBuffer, (long) parsePacketAudioSampleCount, this.pageSequenceNumber, i13, false);
        for (int i15 = 0; i15 < i13; i15++) {
            if (i12 >= 255) {
                byteBuffer3.put((byte) -1);
                i12 -= 255;
            } else {
                byteBuffer3.put((byte) i12);
                i12 = 0;
            }
        }
        while (position < limit) {
            byteBuffer3.put(byteBuffer2.get(position));
            position++;
        }
        byteBuffer2.position(byteBuffer.limit());
        byteBuffer3.flip();
        if (this.pageSequenceNumber == 2) {
            byte[] array = byteBuffer3.array();
            byte[] bArr3 = OGG_DEFAULT_COMMENT_HEADER_PAGE;
            byteBuffer3.putInt(i10 + bArr3.length + 22, Util.crc32(array, byteBuffer3.arrayOffset() + i10 + bArr3.length, byteBuffer3.limit() - byteBuffer3.position(), 0));
        } else {
            byteBuffer3.putInt(22, Util.crc32(byteBuffer3.array(), byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0));
        }
        this.pageSequenceNumber++;
        return byteBuffer3;
    }

    private ByteBuffer replaceOutputBuffer(int i10) {
        if (this.outputBuffer.capacity() < i10) {
            this.outputBuffer = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.outputBuffer.clear();
        }
        return this.outputBuffer;
    }

    private void writeOggIdHeaderPage(ByteBuffer byteBuffer, byte[] bArr) {
        writeOggPacketHeader(byteBuffer, 0, 0, 1, true);
        byteBuffer.put(UnsignedBytes.checkedCast((long) bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, Util.crc32(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void writeOggPacketHeader(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byte b10;
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        if (z10) {
            b10 = 2;
        } else {
            b10 = 0;
        }
        byteBuffer.put(b10);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(UnsignedBytes.checkedCast((long) i11));
    }

    public void packetize(DecoderInputBuffer decoderInputBuffer, List<byte[]> list) {
        byte[] bArr;
        Assertions.checkNotNull(decoderInputBuffer.data);
        if (decoderInputBuffer.data.limit() - decoderInputBuffer.data.position() != 0) {
            if (this.pageSequenceNumber == 2 && (list.size() == 1 || list.size() == 3)) {
                bArr = list.get(0);
            } else {
                bArr = null;
            }
            this.outputBuffer = packetizeInternal(decoderInputBuffer.data, bArr);
            decoderInputBuffer.clear();
            decoderInputBuffer.ensureSpaceForWrite(this.outputBuffer.remaining());
            decoderInputBuffer.data.put(this.outputBuffer);
            decoderInputBuffer.flip();
        }
    }

    public void reset() {
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.granulePosition = 0;
        this.pageSequenceNumber = 2;
    }
}
