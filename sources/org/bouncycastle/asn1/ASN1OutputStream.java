package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class ASN1OutputStream {
    private OutputStream os;

    ASN1OutputStream(OutputStream outputStream) {
        this.os = outputStream;
    }

    public static ASN1OutputStream create(OutputStream outputStream) {
        return new ASN1OutputStream(outputStream);
    }

    public static ASN1OutputStream create(OutputStream outputStream, String str) {
        return str.equals(ASN1Encoding.DER) ? new DEROutputStream(outputStream) : str.equals(ASN1Encoding.DL) ? new DLOutputStream(outputStream) : new ASN1OutputStream(outputStream);
    }

    static int getLengthOfDL(int i10) {
        if (i10 < 128) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 8;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    static int getLengthOfEncodingDL(boolean z10, int i10) {
        return (z10 ? 1 : 0) + getLengthOfDL(i10) + i10;
    }

    static int getLengthOfIdentifier(int i10) {
        if (i10 < 31) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 7;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public void close() throws IOException {
        this.os.close();
    }

    public void flush() throws IOException {
        this.os.flush();
    }

    /* access modifiers changed from: package-private */
    public void flushInternal() throws IOException {
    }

    /* access modifiers changed from: package-private */
    public DEROutputStream getDERSubStream() {
        return new DEROutputStream(this.os);
    }

    /* access modifiers changed from: package-private */
    public DLOutputStream getDLSubStream() {
        return new DLOutputStream(this.os);
    }

    /* access modifiers changed from: package-private */
    public final void write(int i10) throws IOException {
        this.os.write(i10);
    }

    /* access modifiers changed from: package-private */
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        this.os.write(bArr, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final void writeDL(int i10) throws IOException {
        if (i10 < 128) {
            write(i10);
            return;
        }
        int i11 = 5;
        byte[] bArr = new byte[5];
        do {
            i11--;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
        } while (i10 != 0);
        int i12 = 5 - i11;
        int i13 = i11 - 1;
        bArr[i13] = (byte) (i12 | 128);
        write(bArr, i13, i12 + 1);
    }

    /* access modifiers changed from: package-private */
    public void writeElements(ASN1Encodable[] aSN1EncodableArr) throws IOException {
        for (ASN1Encodable aSN1Primitive : aSN1EncodableArr) {
            aSN1Primitive.toASN1Primitive().encode(this, true);
        }
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingDL(boolean z10, int i10, byte b10) throws IOException {
        writeIdentifier(z10, i10);
        writeDL(1);
        write(b10);
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingDL(boolean z10, int i10, byte b10, byte[] bArr, int i11, int i12) throws IOException {
        writeIdentifier(z10, i10);
        writeDL(i12 + 1);
        write(b10);
        write(bArr, i11, i12);
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingDL(boolean z10, int i10, int i11, byte[] bArr) throws IOException {
        writeIdentifier(z10, i10, i11);
        writeDL(bArr.length);
        write(bArr, 0, bArr.length);
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingDL(boolean z10, int i10, byte[] bArr) throws IOException {
        writeIdentifier(z10, i10);
        writeDL(bArr.length);
        write(bArr, 0, bArr.length);
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingDL(boolean z10, int i10, byte[] bArr, int i11, int i12) throws IOException {
        writeIdentifier(z10, i10);
        writeDL(i12);
        write(bArr, i11, i12);
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingDL(boolean z10, int i10, byte[] bArr, int i11, int i12, byte b10) throws IOException {
        writeIdentifier(z10, i10);
        writeDL(i12 + 1);
        write(bArr, i11, i12);
        write(b10);
    }

    /* access modifiers changed from: package-private */
    public final void writeEncodingIL(boolean z10, int i10, ASN1Encodable[] aSN1EncodableArr) throws IOException {
        writeIdentifier(z10, i10);
        write(128);
        writeElements(aSN1EncodableArr);
        write(0);
        write(0);
    }

    /* access modifiers changed from: package-private */
    public final void writeIdentifier(boolean z10, int i10) throws IOException {
        if (z10) {
            write(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public final void writeIdentifier(boolean z10, int i10, int i11) throws IOException {
        if (z10) {
            if (i11 < 31) {
                write(i10 | i11);
                return;
            }
            byte[] bArr = new byte[6];
            int i12 = 5;
            bArr[5] = (byte) (i11 & 127);
            while (i11 > 127) {
                i11 >>>= 7;
                i12--;
                bArr[i12] = (byte) ((i11 & 127) | 128);
            }
            int i13 = i12 - 1;
            bArr[i13] = (byte) (31 | i10);
            write(bArr, i13, 6 - i13);
        }
    }

    public final void writeObject(ASN1Encodable aSN1Encodable) throws IOException {
        if (aSN1Encodable != null) {
            writePrimitive(aSN1Encodable.toASN1Primitive(), true);
            flushInternal();
            return;
        }
        throw new IOException("null object detected");
    }

    public final void writeObject(ASN1Primitive aSN1Primitive) throws IOException {
        if (aSN1Primitive != null) {
            writePrimitive(aSN1Primitive, true);
            flushInternal();
            return;
        }
        throw new IOException("null object detected");
    }

    /* access modifiers changed from: package-private */
    public void writePrimitive(ASN1Primitive aSN1Primitive, boolean z10) throws IOException {
        aSN1Primitive.encode(this, z10);
    }

    /* access modifiers changed from: package-private */
    public void writePrimitives(ASN1Primitive[] aSN1PrimitiveArr) throws IOException {
        for (ASN1Primitive encode : aSN1PrimitiveArr) {
            encode.encode(this, true);
        }
    }
}
