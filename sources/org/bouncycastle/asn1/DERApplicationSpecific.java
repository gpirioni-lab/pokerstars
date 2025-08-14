package org.bouncycastle.asn1;

import java.io.IOException;

public class DERApplicationSpecific extends ASN1ApplicationSpecific {
    public DERApplicationSpecific(int i10, ASN1Encodable aSN1Encodable) throws IOException {
        this(true, i10, aSN1Encodable);
    }

    public DERApplicationSpecific(int i10, ASN1EncodableVector aSN1EncodableVector) {
        super(new DERTaggedObject(false, 64, i10, (ASN1Encodable) DERFactory.createSequence(aSN1EncodableVector)));
    }

    public DERApplicationSpecific(int i10, byte[] bArr) {
        super(new DERTaggedObject(false, 64, i10, (ASN1Encodable) new DEROctetString(bArr)));
    }

    DERApplicationSpecific(ASN1TaggedObject aSN1TaggedObject) {
        super(aSN1TaggedObject);
    }

    public DERApplicationSpecific(boolean z10, int i10, ASN1Encodable aSN1Encodable) throws IOException {
        super(new DERTaggedObject(z10, 64, i10, aSN1Encodable));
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
