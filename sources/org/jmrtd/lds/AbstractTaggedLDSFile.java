package org.jmrtd.lds;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.tlv.TLVInputStream;
import net.sf.scuba.tlv.TLVOutputStream;

public abstract class AbstractTaggedLDSFile extends AbstractLDSFile {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long serialVersionUID = -4761360877353069639L;
    private int length;
    private int tag;

    protected AbstractTaggedLDSFile(int i10) {
        this.tag = i10;
    }

    private byte[] getContent() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            writeContent(byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (IOException e10) {
                LOGGER.log(Level.FINE, "Error closing stream", e10);
            }
            return byteArray;
        } catch (IOException e11) {
            throw new IllegalStateException("Could not get DG content", e11);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e12) {
                LOGGER.log(Level.FINE, "Error closing stream", e12);
            }
            throw th2;
        }
    }

    public /* bridge */ /* synthetic */ byte[] getEncoded() {
        return super.getEncoded();
    }

    public int getLength() {
        if (this.length <= 0) {
            this.length = getContent().length;
        }
        return this.length;
    }

    public int getTag() {
        return this.tag;
    }

    /* access modifiers changed from: protected */
    public abstract void readContent(InputStream inputStream) throws IOException;

    /* access modifiers changed from: protected */
    public void readObject(InputStream inputStream) throws IOException {
        TLVInputStream tLVInputStream;
        if (inputStream instanceof TLVInputStream) {
            tLVInputStream = (TLVInputStream) inputStream;
        } else {
            tLVInputStream = new TLVInputStream(inputStream);
        }
        int readTag = tLVInputStream.readTag();
        if (readTag == this.tag) {
            this.length = tLVInputStream.readLength();
            readContent(tLVInputStream);
            return;
        }
        throw new IllegalArgumentException("Was expecting tag " + Integer.toHexString(this.tag) + ", found " + Integer.toHexString(readTag));
    }

    public String toString() {
        return "TaggedLDSFile [" + Integer.toHexString(getTag()) + " (" + getLength() + ")]";
    }

    /* access modifiers changed from: protected */
    public abstract void writeContent(OutputStream outputStream) throws IOException;

    /* access modifiers changed from: protected */
    public void writeObject(OutputStream outputStream) throws IOException {
        TLVOutputStream tLVOutputStream;
        int i10;
        if (outputStream instanceof TLVOutputStream) {
            tLVOutputStream = (TLVOutputStream) outputStream;
        } else {
            tLVOutputStream = new TLVOutputStream(outputStream);
        }
        int tag2 = getTag();
        if (this.tag != tag2) {
            this.tag = tag2;
        }
        tLVOutputStream.writeTag(tag2);
        byte[] content = getContent();
        if (content == null) {
            i10 = 0;
        } else {
            i10 = content.length;
        }
        if (this.length != i10) {
            this.length = i10;
        }
        tLVOutputStream.writeValue(content);
    }

    protected AbstractTaggedLDSFile(int i10, InputStream inputStream) throws IOException {
        this.tag = i10;
        readObject(inputStream);
    }
}
