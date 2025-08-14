package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

@Deprecated
final class Sniffer {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    private long readUint(ExtractorInput extractorInput) throws IOException {
        int i10 = 0;
        extractorInput.peekFully(this.scratch.getData(), 0, 1);
        byte b10 = this.scratch.getData()[0] & UnsignedBytes.MAX_VALUE;
        if (b10 == 0) {
            return Long.MIN_VALUE;
        }
        int i11 = 128;
        int i12 = 0;
        while ((b10 & i11) == 0) {
            i11 >>= 1;
            i12++;
        }
        int i13 = b10 & (~i11);
        extractorInput.peekFully(this.scratch.getData(), 1, i12);
        while (i10 < i12) {
            i10++;
            i13 = (this.scratch.getData()[i10] & UnsignedBytes.MAX_VALUE) + (i13 << 8);
        }
        this.peekLength += i12 + 1;
        return (long) i13;
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException {
        long readUint;
        int i10;
        ExtractorInput extractorInput2 = extractorInput;
        long length = extractorInput.getLength();
        long j10 = 1024;
        int i11 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        if (i11 != 0 && length <= 1024) {
            j10 = length;
        }
        int i12 = (int) j10;
        extractorInput2.peekFully(this.scratch.getData(), 0, 4);
        this.peekLength = 4;
        for (long readUnsignedInt = this.scratch.readUnsignedInt(); readUnsignedInt != 440786851; readUnsignedInt = ((readUnsignedInt << 8) & -256) | ((long) (this.scratch.getData()[0] & UnsignedBytes.MAX_VALUE))) {
            int i13 = this.peekLength + 1;
            this.peekLength = i13;
            if (i13 == i12) {
                return false;
            }
            extractorInput2.peekFully(this.scratch.getData(), 0, 1);
        }
        long readUint2 = readUint(extractorInput);
        long j11 = (long) this.peekLength;
        if (readUint2 == Long.MIN_VALUE) {
            return false;
        }
        if (i11 != 0 && j11 + readUint2 >= length) {
            return false;
        }
        while (true) {
            int i14 = this.peekLength;
            long j12 = j11 + readUint2;
            if (((long) i14) < j12) {
                if (readUint(extractorInput) != Long.MIN_VALUE && readUint >= 0 && readUint <= 2147483647L) {
                    if (i10 != 0) {
                        int readUint3 = (int) (readUint = readUint(extractorInput));
                        extractorInput2.advancePeekPosition(readUint3);
                        this.peekLength += readUint3;
                    }
                }
            } else if (((long) i14) == j12) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }
}
