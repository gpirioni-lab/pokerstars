package org.jmrtd.lds;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import net.sf.scuba.tlv.TLVInputStream;
import net.sf.scuba.tlv.TLVOutputStream;
import net.sf.scuba.tlv.TLVUtil;

public class DisplayedImageInfo extends AbstractImageInfo {
    public static final int DISPLAYED_PORTRAIT_TAG = 24384;
    public static final int DISPLAYED_SIGNATURE_OR_MARK_TAG = 24387;
    private static final long serialVersionUID = 3801320585294302721L;
    private int displayedImageTag;

    public DisplayedImageInfo(int i10, byte[] bArr) {
        super(i10, getMimeTypeFromType(i10));
        this.displayedImageTag = getDisplayedImageTagFromType(i10);
        setImageBytes(bArr);
    }

    private static int getDisplayedImageTagFromType(int i10) {
        if (i10 == 0) {
            return DISPLAYED_PORTRAIT_TAG;
        }
        if (i10 == 1) {
            return DISPLAYED_SIGNATURE_OR_MARK_TAG;
        }
        throw new NumberFormatException("Unknown type: " + Integer.toHexString(i10));
    }

    private static String getMimeTypeFromType(int i10) {
        if (i10 == 0 || i10 == 1) {
            return "image/jpeg";
        }
        if (i10 == 2) {
            return ImageInfo.WSQ_MIME_TYPE;
        }
        throw new NumberFormatException("Unknown type: " + Integer.toHexString(i10));
    }

    private static int getTypeFromDisplayedImageTag(int i10) {
        if (i10 == 24384) {
            return 0;
        }
        if (i10 == 24387) {
            return 1;
        }
        throw new NumberFormatException("Unknown tag: " + Integer.toHexString(i10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj) && getClass() == obj.getClass() && this.displayedImageTag == ((DisplayedImageInfo) obj).displayedImageTag) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int getDisplayedImageTag() {
        return this.displayedImageTag;
    }

    public long getRecordLength() {
        int imageLength = getImageLength();
        return ((long) TLVUtil.getTagLength(getDisplayedImageTagFromType(getType()))) + 0 + ((long) TLVUtil.getLengthLength(imageLength)) + ((long) imageLength);
    }

    public int hashCode() {
        return (super.hashCode() * 31) + this.displayedImageTag;
    }

    /* access modifiers changed from: protected */
    public void readObject(InputStream inputStream) throws IOException {
        TLVInputStream tLVInputStream;
        if (inputStream instanceof TLVInputStream) {
            tLVInputStream = (TLVInputStream) inputStream;
        } else {
            tLVInputStream = new TLVInputStream(inputStream);
        }
        int readTag = tLVInputStream.readTag();
        this.displayedImageTag = readTag;
        if (readTag == 24384 || readTag == 24387) {
            int typeFromDisplayedImageTag = getTypeFromDisplayedImageTag(readTag);
            setType(typeFromDisplayedImageTag);
            setMimeType(getMimeTypeFromType(typeFromDisplayedImageTag));
            readImage(tLVInputStream, (long) tLVInputStream.readLength());
            return;
        }
        throw new IllegalArgumentException("Expected tag 0x5F40 or 0x5F43, found " + Integer.toHexString(this.displayedImageTag));
    }

    /* access modifiers changed from: protected */
    public void writeObject(OutputStream outputStream) throws IOException {
        TLVOutputStream tLVOutputStream;
        if (outputStream instanceof TLVOutputStream) {
            tLVOutputStream = (TLVOutputStream) outputStream;
        } else {
            tLVOutputStream = new TLVOutputStream(outputStream);
        }
        tLVOutputStream.writeTag(getDisplayedImageTagFromType(getType()));
        writeImage(tLVOutputStream);
        tLVOutputStream.writeValueEnd();
    }

    public DisplayedImageInfo(InputStream inputStream) throws IOException {
        readObject(inputStream);
    }
}
