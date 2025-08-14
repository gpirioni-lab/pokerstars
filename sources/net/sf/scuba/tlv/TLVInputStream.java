package net.sf.scuba.tlv;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TLVInputStream extends InputStream {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba.tlv");
    private static final int MAX_BUFFER_LENGTH = 65535;
    private int bufferSize = 0;
    private DataInputStream inputStream;
    private TLVInputState markedState;
    private final InputStream originalInputStream;
    private TLVInputState state;

    public TLVInputStream(InputStream inputStream2) {
        DataInputStream dataInputStream;
        try {
            if ((inputStream2 instanceof BufferedInputStream) || (inputStream2 instanceof ByteArrayInputStream)) {
                this.bufferSize = inputStream2.available();
            }
        } catch (IOException e10) {
            LOGGER.log(Level.WARNING, "Exception reading from stream", e10);
        }
        this.originalInputStream = inputStream2;
        if (inputStream2 instanceof DataInputStream) {
            dataInputStream = (DataInputStream) inputStream2;
        } else {
            dataInputStream = new DataInputStream(inputStream2);
        }
        this.inputStream = dataInputStream;
        this.state = new TLVInputState();
        this.markedState = null;
    }

    private long skipValue() throws IOException {
        if (!this.state.isAtStartOfTag() && !this.state.isAtStartOfLength()) {
            return skip((long) this.state.getValueBytesLeft());
        }
        return 0;
    }

    public int available() throws IOException {
        return this.inputStream.available();
    }

    public void close() throws IOException {
        this.inputStream.close();
    }

    public synchronized void mark(int i10) {
        this.inputStream.mark(i10);
        this.markedState = new TLVInputState(this.state);
    }

    public boolean markSupported() {
        return this.inputStream.markSupported();
    }

    public int read() throws IOException {
        int read = this.inputStream.read();
        if (read < 0) {
            return -1;
        }
        this.state.updateValueBytesProcessed(1);
        return read;
    }

    public int readLength() throws IOException {
        try {
            if (this.state.isAtStartOfLength()) {
                int readUnsignedByte = this.inputStream.readUnsignedByte();
                int i10 = 1;
                if ((readUnsignedByte & 128) != 0) {
                    int i11 = readUnsignedByte & 127;
                    int i12 = 0;
                    int i13 = 1;
                    for (int i14 = 0; i14 < i11; i14++) {
                        i13++;
                        i12 = (i12 << 8) | this.inputStream.readUnsignedByte();
                    }
                    readUnsignedByte = i12;
                    i10 = i13;
                }
                this.state.setLengthProcessed(readUnsignedByte, i10);
                return readUnsignedByte;
            }
            throw new IllegalStateException("Not at start of length");
        } catch (IOException e10) {
            throw e10;
        }
    }

    public int readTag() throws IOException {
        if (this.state.isAtStartOfTag() || this.state.isProcessingValue()) {
            try {
                int readUnsignedByte = this.inputStream.readUnsignedByte();
                int i10 = 1;
                while (true) {
                    if (readUnsignedByte != 0) {
                        if (readUnsignedByte != 255) {
                            break;
                        }
                    }
                    readUnsignedByte = this.inputStream.readUnsignedByte();
                    i10++;
                }
                if ((readUnsignedByte & 31) == 31) {
                    int readUnsignedByte2 = this.inputStream.readUnsignedByte();
                    while (true) {
                        i10++;
                        if ((readUnsignedByte2 & 128) != 128) {
                            break;
                        }
                        readUnsignedByte = (readUnsignedByte << 8) | (readUnsignedByte2 & 127);
                        readUnsignedByte2 = this.inputStream.readUnsignedByte();
                    }
                    readUnsignedByte = (readUnsignedByte << 8) | (readUnsignedByte2 & 127);
                }
                this.state.setTagProcessed(readUnsignedByte, i10);
                return readUnsignedByte;
            } catch (IOException e10) {
                throw e10;
            }
        } else {
            throw new IllegalStateException("Not at start of tag");
        }
    }

    public byte[] readValue() throws IOException {
        try {
            if (this.state.isProcessingValue()) {
                int length = this.state.getLength();
                byte[] bArr = new byte[length];
                this.inputStream.readFully(bArr);
                this.state.updateValueBytesProcessed(length);
                return bArr;
            }
            throw new IllegalStateException("Not yet processing value!");
        } catch (IOException e10) {
            throw e10;
        }
    }

    public synchronized void reset() throws IOException {
        if (markSupported()) {
            this.inputStream.reset();
            this.state = this.markedState;
            this.markedState = null;
        } else {
            throw new IOException("mark/reset not supported");
        }
    }

    public long skip(long j10) throws IOException {
        if (j10 <= 0) {
            return 0;
        }
        long skip = this.inputStream.skip(j10);
        this.state.updateValueBytesProcessed((int) skip);
        return skip;
    }

    public void skipToTag(int i10) throws IOException {
        while (true) {
            if (!this.state.isAtStartOfTag()) {
                if (this.state.isAtStartOfLength()) {
                    readLength();
                    if (TLVUtil.isPrimitive(this.state.getTag())) {
                        skipValue();
                    }
                } else if (TLVUtil.isPrimitive(this.state.getTag())) {
                    skipValue();
                }
            }
            int readTag = readTag();
            if (readTag != i10) {
                if (TLVUtil.isPrimitive(readTag) && ((int) skipValue()) < readLength()) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public String toString() {
        return this.state.toString();
    }
}
