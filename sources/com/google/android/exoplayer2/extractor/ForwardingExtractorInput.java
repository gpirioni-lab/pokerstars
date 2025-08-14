package com.google.android.exoplayer2.extractor;

import java.io.IOException;

@Deprecated
public class ForwardingExtractorInput implements ExtractorInput {
    private final ExtractorInput input;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.input = extractorInput;
    }

    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        return this.input.advancePeekPosition(i10, z10);
    }

    public long getLength() {
        return this.input.getLength();
    }

    public long getPeekPosition() {
        return this.input.getPeekPosition();
    }

    public long getPosition() {
        return this.input.getPosition();
    }

    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        return this.input.peek(bArr, i10, i11);
    }

    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.input.peekFully(bArr, i10, i11, z10);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.input.read(bArr, i10, i11);
    }

    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.input.readFully(bArr, i10, i11, z10);
    }

    public void resetPeekPosition() {
        this.input.resetPeekPosition();
    }

    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        this.input.setRetryPosition(j10, e10);
    }

    public int skip(int i10) throws IOException {
        return this.input.skip(i10);
    }

    public boolean skipFully(int i10, boolean z10) throws IOException {
        return this.input.skipFully(i10, z10);
    }

    public void advancePeekPosition(int i10) throws IOException {
        this.input.advancePeekPosition(i10);
    }

    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        this.input.peekFully(bArr, i10, i11);
    }

    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.input.readFully(bArr, i10, i11);
    }

    public void skipFully(int i10) throws IOException {
        this.input.skipFully(i10);
    }
}
