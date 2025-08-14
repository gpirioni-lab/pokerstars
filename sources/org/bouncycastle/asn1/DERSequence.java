package org.bouncycastle.asn1;

import java.io.IOException;

public class DERSequence extends ASN1Sequence {
    private int contentsLength = -1;

    public DERSequence() {
    }

    public DERSequence(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
    }

    public DERSequence(ASN1EncodableVector aSN1EncodableVector) {
        super(aSN1EncodableVector);
    }

    public DERSequence(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr);
    }

    DERSequence(ASN1Encodable[] aSN1EncodableArr, boolean z10) {
        super(aSN1EncodableArr, z10);
    }

    public static DERSequence convert(ASN1Sequence aSN1Sequence) {
        return (DERSequence) aSN1Sequence.toDERObject();
    }

    private int getContentsLength() throws IOException {
        if (this.contentsLength < 0) {
            int i10 = 0;
            for (ASN1Encodable aSN1Primitive : this.elements) {
                i10 += aSN1Primitive.toASN1Primitive().toDERObject().encodedLength(true);
            }
            this.contentsLength = i10;
        }
        return this.contentsLength;
    }

    /* access modifiers changed from: package-private */
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        aSN1OutputStream.writeIdentifier(z10, 48);
        DEROutputStream dERSubStream = aSN1OutputStream.getDERSubStream();
        int length = this.elements.length;
        int i10 = 0;
        if (this.contentsLength >= 0 || length > 16) {
            aSN1OutputStream.writeDL(getContentsLength());
            while (i10 < length) {
                this.elements[i10].toASN1Primitive().toDERObject().encode(dERSubStream, true);
                i10++;
            }
            return;
        }
        ASN1Primitive[] aSN1PrimitiveArr = new ASN1Primitive[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ASN1Primitive dERObject = this.elements[i12].toASN1Primitive().toDERObject();
            aSN1PrimitiveArr[i12] = dERObject;
            i11 += dERObject.encodedLength(true);
        }
        this.contentsLength = i11;
        aSN1OutputStream.writeDL(i11);
        while (i10 < length) {
            aSN1PrimitiveArr[i10].encode(dERSubStream, true);
            i10++;
        }
    }

    /* access modifiers changed from: package-private */
    public int encodedLength(boolean z10) throws IOException {
        return ASN1OutputStream.getLengthOfEncodingDL(z10, getContentsLength());
    }

    /* access modifiers changed from: package-private */
    public ASN1BitString toASN1BitString() {
        return new DERBitString(BERBitString.flattenBitStrings(getConstructedBitStrings()), false);
    }

    /* access modifiers changed from: package-private */
    public ASN1External toASN1External() {
        return new DERExternal(this);
    }

    /* access modifiers changed from: package-private */
    public ASN1OctetString toASN1OctetString() {
        return new DEROctetString(BEROctetString.flattenOctetStrings(getConstructedOctetStrings()));
    }

    /* access modifiers changed from: package-private */
    public ASN1Set toASN1Set() {
        return new DLSet(false, toArrayInternal());
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDERObject() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDLObject() {
        return this;
    }
}
