package org.bouncycastle.asn1;

import java.io.IOException;

public class BERBitString extends ASN1BitString {
    private static final int DEFAULT_SEGMENT_LIMIT = 1000;
    private final ASN1BitString[] elements;
    private final int segmentLimit;

    public BERBitString(byte b10, int i10) {
        super(b10, i10);
        this.elements = null;
        this.segmentLimit = 1000;
    }

    public BERBitString(ASN1Encodable aSN1Encodable) throws IOException {
        this(aSN1Encodable.toASN1Primitive().getEncoded(ASN1Encoding.DER), 0);
    }

    public BERBitString(byte[] bArr) {
        this(bArr, 0);
    }

    public BERBitString(byte[] bArr, int i10) {
        this(bArr, i10, 1000);
    }

    public BERBitString(byte[] bArr, int i10, int i11) {
        super(bArr, i10);
        this.elements = null;
        this.segmentLimit = i11;
    }

    BERBitString(byte[] bArr, boolean z10) {
        super(bArr, z10);
        this.elements = null;
        this.segmentLimit = 1000;
    }

    public BERBitString(ASN1BitString[] aSN1BitStringArr) {
        this(aSN1BitStringArr, 1000);
    }

    public BERBitString(ASN1BitString[] aSN1BitStringArr, int i10) {
        super(flattenBitStrings(aSN1BitStringArr), false);
        this.elements = aSN1BitStringArr;
        this.segmentLimit = i10;
    }

    static byte[] flattenBitStrings(ASN1BitString[] aSN1BitStringArr) {
        if (r0 == 0) {
            return new byte[]{0};
        } else if (r0 == 1) {
            return aSN1BitStringArr[0].contents;
        } else {
            int i10 = r0 - 1;
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                byte[] bArr = aSN1BitStringArr[i11].contents;
                if (bArr[0] == 0) {
                    i12 += bArr.length - 1;
                    i11++;
                } else {
                    throw new IllegalArgumentException("only the last nested bitstring can have padding");
                }
            }
            byte[] bArr2 = aSN1BitStringArr[i10].contents;
            byte b10 = bArr2[0];
            byte[] bArr3 = new byte[(i12 + bArr2.length)];
            bArr3[0] = b10;
            int i13 = 1;
            for (ASN1BitString aSN1BitString : aSN1BitStringArr) {
                byte[] bArr4 = aSN1BitString.contents;
                int length = bArr4.length - 1;
                System.arraycopy(bArr4, 1, bArr3, i13, length);
                i13 += length;
            }
            return bArr3;
        }
    }

    /* access modifiers changed from: package-private */
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        if (!encodeConstructed()) {
            byte[] bArr = this.contents;
            DLBitString.encode(aSN1OutputStream, z10, bArr, 0, bArr.length);
            return;
        }
        aSN1OutputStream.writeIdentifier(z10, 35);
        aSN1OutputStream.write(128);
        ASN1BitString[] aSN1BitStringArr = this.elements;
        if (aSN1BitStringArr != null) {
            aSN1OutputStream.writePrimitives(aSN1BitStringArr);
        } else {
            byte[] bArr2 = this.contents;
            if (bArr2.length >= 2) {
                byte b10 = bArr2[0];
                int length = bArr2.length;
                int i10 = length - 1;
                int i11 = this.segmentLimit - 1;
                while (i10 > i11) {
                    DLBitString.encode(aSN1OutputStream, true, (byte) 0, this.contents, length - i10, i11);
                    i10 -= i11;
                }
                DLBitString.encode(aSN1OutputStream, true, b10, this.contents, length - i10, i10);
            }
        }
        aSN1OutputStream.write(0);
        aSN1OutputStream.write(0);
    }

    /* access modifiers changed from: package-private */
    public boolean encodeConstructed() {
        return this.elements != null || this.contents.length > this.segmentLimit;
    }

    /* access modifiers changed from: package-private */
    public int encodedLength(boolean z10) throws IOException {
        if (!encodeConstructed()) {
            return DLBitString.encodedLength(z10, this.contents.length);
        }
        int i10 = z10 ? 4 : 3;
        if (this.elements != null) {
            int i11 = 0;
            while (true) {
                ASN1BitString[] aSN1BitStringArr = this.elements;
                if (i11 >= aSN1BitStringArr.length) {
                    return i10;
                }
                i10 += aSN1BitStringArr[i11].encodedLength(true);
                i11++;
            }
        } else {
            byte[] bArr = this.contents;
            if (bArr.length < 2) {
                return i10;
            }
            int i12 = this.segmentLimit;
            int length = (bArr.length - 2) / (i12 - 1);
            return i10 + (DLBitString.encodedLength(true, i12) * length) + DLBitString.encodedLength(true, this.contents.length - (length * (this.segmentLimit - 1)));
        }
    }
}
