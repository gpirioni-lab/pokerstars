package org.bouncycastle.asn1;

import java.io.IOException;

public class BERSequence extends ASN1Sequence {
    public BERSequence() {
    }

    public BERSequence(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
    }

    public BERSequence(ASN1EncodableVector aSN1EncodableVector) {
        super(aSN1EncodableVector);
    }

    public BERSequence(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr);
    }

    /* access modifiers changed from: package-private */
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        aSN1OutputStream.writeEncodingIL(z10, 48, this.elements);
    }

    /* access modifiers changed from: package-private */
    public int encodedLength(boolean z10) throws IOException {
        int i10 = z10 ? 4 : 3;
        for (ASN1Encodable aSN1Primitive : this.elements) {
            i10 += aSN1Primitive.toASN1Primitive().encodedLength(true);
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public ASN1BitString toASN1BitString() {
        return new BERBitString(getConstructedBitStrings());
    }

    /* access modifiers changed from: package-private */
    public ASN1External toASN1External() {
        return ((ASN1Sequence) toDLObject()).toASN1External();
    }

    /* access modifiers changed from: package-private */
    public ASN1OctetString toASN1OctetString() {
        return new BEROctetString(getConstructedOctetStrings());
    }

    /* access modifiers changed from: package-private */
    public ASN1Set toASN1Set() {
        return new BERSet(false, toArrayInternal());
    }
}
