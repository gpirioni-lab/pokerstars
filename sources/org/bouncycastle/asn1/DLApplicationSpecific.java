package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

public class DLApplicationSpecific extends ASN1ApplicationSpecific {
    public DLApplicationSpecific(int i10, ASN1Encodable aSN1Encodable) throws IOException {
        this(true, i10, aSN1Encodable);
    }

    public DLApplicationSpecific(int i10, ASN1EncodableVector aSN1EncodableVector) {
        super(new DLTaggedObject(false, 64, i10, (ASN1Encodable) DLFactory.createSequence(aSN1EncodableVector)));
    }

    public DLApplicationSpecific(int i10, byte[] bArr) {
        super(new DLTaggedObject(false, 64, i10, (ASN1Encodable) new DEROctetString(Arrays.clone(bArr))));
    }

    DLApplicationSpecific(ASN1TaggedObject aSN1TaggedObject) {
        super(aSN1TaggedObject);
    }

    public DLApplicationSpecific(boolean z10, int i10, ASN1Encodable aSN1Encodable) throws IOException {
        super(new DLTaggedObject(z10, 64, i10, aSN1Encodable));
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDLObject() {
        return this;
    }
}
