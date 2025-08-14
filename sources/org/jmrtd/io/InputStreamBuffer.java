package org.jmrtd.io;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import org.jmrtd.io.FragmentBuffer;

public class InputStreamBuffer {
    /* access modifiers changed from: private */
    public FragmentBuffer buffer;
    /* access modifiers changed from: private */
    public PositionInputStream carrier;

    public InputStreamBuffer(InputStream inputStream, int i10) {
        PositionInputStream positionInputStream = new PositionInputStream(inputStream);
        this.carrier = positionInputStream;
        positionInputStream.mark(i10);
        this.buffer = new FragmentBuffer(i10);
    }

    public synchronized int getBytesBuffered() {
        return this.buffer.getBytesBuffered();
    }

    public SubInputStream getInputStream() {
        SubInputStream subInputStream;
        synchronized (this.carrier) {
            subInputStream = new SubInputStream(this.carrier);
        }
        return subInputStream;
    }

    public int getLength() {
        return this.buffer.getLength();
    }

    public synchronized int getPosition() {
        return this.buffer.getPosition();
    }

    public String toString() {
        return "InputStreamBuffer [" + this.buffer + "]";
    }

    public void updateFrom(InputStreamBuffer inputStreamBuffer) {
        this.buffer.updateFrom(inputStreamBuffer.buffer);
    }

    public class SubInputStream extends InputStream {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int markedPosition = -1;
        private int position = 0;
        private Object syncObject;

        public SubInputStream(Object obj) {
            this.syncObject = obj;
        }

        private void syncCarrierPosition(int i10) throws IOException {
            long j10 = (long) i10;
            if (j10 != InputStreamBuffer.this.carrier.getPosition()) {
                InputStreamBuffer.this.carrier.reset();
                int i11 = 0;
                while (i11 < i10) {
                    long j11 = (long) i11;
                    i11 = (int) (j11 + InputStreamBuffer.this.carrier.skip(j10 - j11));
                }
            }
        }

        public int available() throws IOException {
            return InputStreamBuffer.this.buffer.getBufferedLength(this.position);
        }

        public void close() throws IOException {
        }

        public FragmentBuffer getBuffer() {
            return InputStreamBuffer.this.buffer;
        }

        public int getPosition() {
            return this.position;
        }

        public synchronized void mark(int i10) {
            this.markedPosition = this.position;
        }

        public boolean markSupported() {
            return true;
        }

        public int read() throws IOException {
            synchronized (this.syncObject) {
                if (this.position >= InputStreamBuffer.this.buffer.getLength()) {
                    return -1;
                }
                if (InputStreamBuffer.this.buffer.isCoveredByFragment(this.position)) {
                    byte[] buffer = InputStreamBuffer.this.buffer.getBuffer();
                    int i10 = this.position;
                    this.position = i10 + 1;
                    byte b10 = buffer[i10] & UnsignedBytes.MAX_VALUE;
                    return b10;
                }
                if (InputStreamBuffer.this.carrier.markSupported()) {
                    syncCarrierPosition(this.position);
                }
                try {
                    int read = InputStreamBuffer.this.carrier.read();
                    if (read < 0) {
                        return -1;
                    }
                    FragmentBuffer access$000 = InputStreamBuffer.this.buffer;
                    int i11 = this.position;
                    this.position = i11 + 1;
                    access$000.addFragment(i11, (byte) read);
                    return read;
                } catch (IOException e10) {
                    throw e10;
                }
            }
        }

        public synchronized void reset() throws IOException {
            int i10 = this.markedPosition;
            if (i10 >= 0) {
                this.position = i10;
            } else {
                throw new IOException("Invalid reset, was mark() called?");
            }
        }

        public long skip(long j10) throws IOException {
            long j11;
            synchronized (this.syncObject) {
                int bufferedLength = InputStreamBuffer.this.buffer.getBufferedLength(this.position);
                long j12 = (long) bufferedLength;
                if (j10 <= j12) {
                    this.position = (int) (((long) this.position) + j10);
                    return j10;
                }
                this.position += bufferedLength;
                if (InputStreamBuffer.this.carrier.markSupported()) {
                    syncCarrierPosition(this.position);
                    j11 = InputStreamBuffer.this.carrier.skip(j10 - j12);
                    this.position += (int) j11;
                } else {
                    j11 = super.skip(j10 - j12);
                }
                long j13 = j12 + j11;
                return j13;
            }
        }

        public int read(byte[] bArr) throws IOException {
            int read;
            synchronized (this.syncObject) {
                read = read(bArr, 0, bArr.length);
            }
            return read;
        }

        public int read(byte[] bArr, int i10, int i11) throws IOException {
            synchronized (this.syncObject) {
                if (bArr != null) {
                    if (i10 >= 0 && i11 >= 0) {
                        if (i11 <= bArr.length - i10) {
                            if (i11 == 0) {
                                return 0;
                            }
                            if (i11 > InputStreamBuffer.this.buffer.getLength() - this.position) {
                                i11 = InputStreamBuffer.this.buffer.getLength() - this.position;
                            }
                            if (this.position >= InputStreamBuffer.this.buffer.getLength()) {
                                return -1;
                            }
                            if (InputStreamBuffer.this.carrier.markSupported()) {
                                syncCarrierPosition(this.position);
                            }
                            FragmentBuffer.Fragment smallestUnbufferedFragment = InputStreamBuffer.this.buffer.getSmallestUnbufferedFragment(this.position, i11);
                            if (smallestUnbufferedFragment.getLength() > 0) {
                                int offset = smallestUnbufferedFragment.getOffset() - this.position;
                                int length = smallestUnbufferedFragment.getLength();
                                System.arraycopy(InputStreamBuffer.this.buffer.getBuffer(), this.position, bArr, i10, offset);
                                this.position += offset;
                                if (InputStreamBuffer.this.carrier.markSupported()) {
                                    syncCarrierPosition(this.position);
                                }
                                int i12 = i10 + offset;
                                int read = InputStreamBuffer.this.carrier.read(bArr, i12, length);
                                InputStreamBuffer.this.buffer.addFragment(smallestUnbufferedFragment.getOffset(), bArr, i12, read);
                                this.position += read;
                                int i13 = offset + read;
                                return i13;
                            }
                            int min = Math.min(i11, InputStreamBuffer.this.buffer.getLength() - this.position);
                            System.arraycopy(InputStreamBuffer.this.buffer.getBuffer(), this.position, bArr, i10, min);
                            this.position += min;
                            return min;
                        }
                    }
                    throw new IndexOutOfBoundsException();
                }
                throw new NullPointerException();
            }
        }
    }
}
