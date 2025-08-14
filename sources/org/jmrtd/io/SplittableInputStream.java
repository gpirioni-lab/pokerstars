package org.jmrtd.io;

import java.io.IOException;
import java.io.InputStream;
import org.jmrtd.io.InputStreamBuffer;

public class SplittableInputStream extends InputStream {
    private InputStreamBuffer.SubInputStream carrier;
    private InputStreamBuffer inputStreamBuffer;

    public SplittableInputStream(InputStream inputStream, int i10) {
        InputStreamBuffer inputStreamBuffer2 = new InputStreamBuffer(inputStream, i10);
        this.inputStreamBuffer = inputStreamBuffer2;
        this.carrier = inputStreamBuffer2.getInputStream();
    }

    public int available() throws IOException {
        return this.carrier.available();
    }

    public void close() throws IOException {
        this.carrier.close();
    }

    public int getBytesBuffered() {
        return this.inputStreamBuffer.getBytesBuffered();
    }

    public InputStream getInputStream(int i10) {
        try {
            InputStreamBuffer.SubInputStream inputStream = this.inputStreamBuffer.getInputStream();
            long j10 = 0;
            while (true) {
                long j11 = (long) i10;
                if (j10 >= j11) {
                    return inputStream;
                }
                j10 += inputStream.skip(j11 - j10);
            }
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public int getLength() {
        return this.inputStreamBuffer.getLength();
    }

    public int getPosition() {
        return this.carrier.getPosition();
    }

    public synchronized void mark(int i10) {
        this.carrier.mark(i10);
    }

    public boolean markSupported() {
        return this.carrier.markSupported();
    }

    public int read() throws IOException {
        return this.carrier.read();
    }

    public synchronized void reset() throws IOException {
        this.carrier.reset();
    }

    public long skip(long j10) throws IOException {
        return this.carrier.skip(j10);
    }

    public void updateFrom(SplittableInputStream splittableInputStream) {
        this.inputStreamBuffer.updateFrom(splittableInputStream.inputStreamBuffer);
    }
}
