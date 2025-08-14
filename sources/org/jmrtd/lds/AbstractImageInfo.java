package org.jmrtd.lds;

import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jmrtd.io.SplittableInputStream;

public abstract class AbstractImageInfo implements ImageInfo {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long serialVersionUID = 2870092217269116309L;
    private int height;
    private byte[] imageBytes;
    private int imageLength;
    private int imagePositionInInputStream;
    private String mimeType;
    private transient SplittableInputStream splittableInputStream;
    private int type;
    private int width;

    AbstractImageInfo() {
        this(-1, 0, 0, (String) null);
    }

    private byte[] getImageBytes() throws IOException {
        byte[] bArr = new byte[getImageLength()];
        new DataInputStream(getImageInputStream()).readFully(bArr);
        return bArr;
    }

    private static String typeToString(int i10) {
        if (i10 == -1) {
            return mpsrvConstants.PYRStatusUnknown;
        }
        if (i10 == 0) {
            return "Portrait";
        }
        if (i10 == 1) {
            return "Signature or usual mark";
        }
        if (i10 == 2) {
            return "Finger";
        }
        if (i10 == 3) {
            return "Iris";
        }
        throw new NumberFormatException("Unknown type: " + Integer.toHexString(i10));
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        try {
            if (!obj.getClass().equals(getClass())) {
                return false;
            }
            AbstractImageInfo abstractImageInfo = (AbstractImageInfo) obj;
            if (!Arrays.equals(getImageBytes(), abstractImageInfo.getImageBytes())) {
                return false;
            }
            String str = this.mimeType;
            if (((str != null || abstractImageInfo.mimeType != null) && (str == null || !str.equals(abstractImageInfo.mimeType))) || this.type != abstractImageInfo.type) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            Logger logger = LOGGER;
            Level level = Level.WARNING;
            logger.log(level, "Exception" + e10);
            return false;
        }
    }

    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            writeObject(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            LOGGER.log(Level.WARNING, "Exception", e10);
            return null;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public InputStream getImageInputStream() {
        SplittableInputStream splittableInputStream2 = this.splittableInputStream;
        if (splittableInputStream2 != null) {
            return splittableInputStream2.getInputStream(this.imagePositionInInputStream);
        }
        if (this.imageBytes != null) {
            return new ByteArrayInputStream(this.imageBytes);
        }
        throw new IllegalStateException("Both the byte buffer and the stream are null");
    }

    public int getImageLength() {
        if (this.splittableInputStream != null) {
            return this.imageLength;
        }
        byte[] bArr = this.imageBytes;
        if (bArr != null) {
            return bArr.length;
        }
        throw new IllegalStateException("Cannot get length of null");
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i10;
        int i11 = -591263623 + (this.type * 5);
        String str = this.mimeType;
        if (str == null) {
            i10 = 1337;
        } else {
            i10 = str.hashCode();
        }
        return i11 + (i10 * 5) + 7 + (getImageLength() * 7) + 11;
    }

    /* access modifiers changed from: protected */
    public void readImage(InputStream inputStream, long j10) throws IOException {
        this.splittableInputStream = null;
        this.imageBytes = new byte[((int) j10)];
        new DataInputStream(inputStream).readFully(this.imageBytes);
    }

    /* access modifiers changed from: protected */
    public abstract void readObject(InputStream inputStream) throws IOException;

    /* access modifiers changed from: protected */
    public final void setHeight(int i10) {
        this.height = i10;
    }

    /* access modifiers changed from: protected */
    public final void setImageBytes(byte[] bArr) {
        if (bArr != null) {
            try {
                readImage(new ByteArrayInputStream(bArr), (long) bArr.length);
            } catch (IOException e10) {
                LOGGER.log(Level.WARNING, "Exception", e10);
            }
        } else {
            throw new IllegalArgumentException("Cannot set null image bytes");
        }
    }

    /* access modifiers changed from: protected */
    public final void setMimeType(String str) {
        this.mimeType = str;
    }

    /* access modifiers changed from: protected */
    public final void setType(int i10) {
        this.type = i10;
    }

    /* access modifiers changed from: protected */
    public final void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append(" [");
        sb2.append("type: ");
        sb2.append(typeToString(this.type) + ", ");
        sb2.append("size: ");
        sb2.append(getImageLength());
        sb2.append("]");
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public void writeImage(OutputStream outputStream) throws IOException {
        outputStream.write(getImageBytes());
    }

    /* access modifiers changed from: protected */
    public abstract void writeObject(OutputStream outputStream) throws IOException;

    protected AbstractImageInfo(int i10) {
        this(i10, 0, 0, (String) null);
    }

    protected AbstractImageInfo(int i10, String str) {
        this(i10, 0, 0, str);
    }

    private AbstractImageInfo(int i10, int i11, int i12, String str) {
        this.type = i10;
        this.mimeType = str;
        this.width = i11;
        this.height = i12;
    }

    public AbstractImageInfo(int i10, int i11, int i12, InputStream inputStream, long j10, String str) throws IOException {
        this(i10, i11, i12, str);
        readImage(inputStream, j10);
    }
}
