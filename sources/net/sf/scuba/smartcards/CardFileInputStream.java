package net.sf.scuba.smartcards;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.logging.Logger;

public class CardFileInputStream extends InputStream {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba");
    private final byte[] buffer;
    private int bufferLength;
    private int fileLength;
    private FileSystemStructured fs;
    private int markedOffset;
    private int offsetBufferInFile;
    private int offsetInBuffer;
    private FileInfo[] path;

    public CardFileInputStream(int i10, FileSystemStructured fileSystemStructured) throws CardServiceException {
        this.fs = fileSystemStructured;
        synchronized (fileSystemStructured) {
            FileInfo[] selectedPath = fileSystemStructured.getSelectedPath();
            if (selectedPath == null || selectedPath.length < 1) {
                throw new CardServiceException("No valid file selected, path = " + Arrays.toString(selectedPath));
            }
            FileInfo[] fileInfoArr = new FileInfo[selectedPath.length];
            this.path = fileInfoArr;
            System.arraycopy(selectedPath, 0, fileInfoArr, 0, selectedPath.length);
            this.fileLength = selectedPath[selectedPath.length - 1].getFileLength();
            this.buffer = new byte[i10];
            this.bufferLength = 0;
            this.offsetBufferInFile = 0;
            this.offsetInBuffer = 0;
            this.markedOffset = -1;
        }
    }

    private int fillBufferFromFile(FileInfo[] fileInfoArr, int i10, int i11) throws CardServiceException {
        synchronized (this.fs) {
            if (i11 <= this.buffer.length) {
                if (!Arrays.equals(this.fs.getSelectedPath(), fileInfoArr)) {
                    for (FileInfo fid : fileInfoArr) {
                        this.fs.selectFile(fid.getFID());
                    }
                }
                byte[] readBinary = this.fs.readBinary(i10, i11);
                if (readBinary == null) {
                    return 0;
                }
                System.arraycopy(readBinary, 0, this.buffer, 0, readBinary.length);
                int length = readBinary.length;
                return length;
            }
            throw new IllegalArgumentException("length too big");
        }
    }

    public synchronized int available() {
        return this.bufferLength - this.offsetInBuffer;
    }

    public int getLength() {
        return this.fileLength;
    }

    public int getPostion() {
        return this.offsetBufferInFile + this.offsetInBuffer;
    }

    public void mark(int i10) {
        synchronized (this.fs) {
            this.markedOffset = this.offsetBufferInFile + this.offsetInBuffer;
        }
    }

    public boolean markSupported() {
        synchronized (this.fs) {
        }
        return true;
    }

    public int read() throws IOException {
        synchronized (this.fs) {
            try {
                if (!Arrays.equals(this.path, this.fs.getSelectedPath())) {
                    for (FileInfo fid : this.path) {
                        this.fs.selectFile(fid.getFID());
                    }
                }
                int i10 = this.offsetBufferInFile;
                int i11 = this.offsetInBuffer;
                int i12 = i10 + i11;
                int i13 = this.fileLength;
                if (i12 >= i13) {
                    return -1;
                }
                if (i11 >= this.bufferLength) {
                    int min = Math.min(this.buffer.length, i13 - i12);
                    int i14 = this.offsetBufferInFile + this.bufferLength;
                    int i15 = 0;
                    while (i15 == 0) {
                        i15 = fillBufferFromFile(this.path, i14, min);
                    }
                    this.offsetBufferInFile = i14;
                    this.offsetInBuffer = 0;
                    this.bufferLength = i15;
                }
                byte[] bArr = this.buffer;
                int i16 = this.offsetInBuffer;
                byte b10 = bArr[i16] & UnsignedBytes.MAX_VALUE;
                this.offsetInBuffer = i16 + 1;
                return b10;
            } catch (CardServiceException e10) {
                throw new IOException("Unexpected exception", e10);
            } catch (CardServiceException e11) {
                throw new IOException("Unexpected exception", e11);
            } catch (Exception e12) {
                throw new IOException("Unexpected exception", e12);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void reset() throws IOException {
        synchronized (this.fs) {
            int i10 = this.markedOffset;
            if (i10 >= 0) {
                this.offsetBufferInFile = i10;
                this.offsetInBuffer = 0;
                this.bufferLength = 0;
            } else {
                throw new IOException("Mark not set");
            }
        }
    }

    public long skip(long j10) {
        synchronized (this.fs) {
            int i10 = this.bufferLength;
            int i11 = this.offsetInBuffer;
            if (j10 < ((long) (i10 - i11))) {
                this.offsetInBuffer = (int) (((long) i11) + j10);
            } else {
                this.offsetBufferInFile = (int) (((long) (this.offsetBufferInFile + i11)) + j10);
                this.offsetInBuffer = 0;
                this.bufferLength = 0;
            }
        }
        return j10;
    }
}
