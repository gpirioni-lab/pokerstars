package org.bouncycastle.asn1;

import java.io.IOException;

public class BERTaggedObject extends ASN1TaggedObject {
    public BERTaggedObject(int i10) {
        super(false, i10, new BERSequence());
    }

    BERTaggedObject(int i10, int i11, int i12, ASN1Encodable aSN1Encodable) {
        super(i10, i11, i12, aSN1Encodable);
    }

    public BERTaggedObject(int i10, int i11, ASN1Encodable aSN1Encodable) {
        super(true, i10, i11, aSN1Encodable);
    }

    public BERTaggedObject(int i10, ASN1Encodable aSN1Encodable) {
        super(true, i10, aSN1Encodable);
    }

    public BERTaggedObject(boolean z10, int i10, int i11, ASN1Encodable aSN1Encodable) {
        super(z10, i10, i11, aSN1Encodable);
    }

    public BERTaggedObject(boolean z10, int i10, ASN1Encodable aSN1Encodable) {
        super(z10, i10, aSN1Encodable);
    }

    /* access modifiers changed from: package-private */
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        ASN1Primitive aSN1Primitive = this.obj.toASN1Primitive();
        boolean isExplicit = isExplicit();
        if (z10) {
            int i10 = this.tagClass;
            if (isExplicit || aSN1Primitive.encodeConstructed()) {
                i10 |= 32;
            }
            aSN1OutputStream.writeIdentifier(true, i10, this.tagNo);
        }
        if (isExplicit) {
            aSN1OutputStream.write(128);
            aSN1Primitive.encode(aSN1OutputStream, true);
            aSN1OutputStream.write(0);
            aSN1OutputStream.write(0);
            return;
        }
        aSN1Primitive.encode(aSN1OutputStream, false);
    }

    /* access modifiers changed from: package-private */
    public boolean encodeConstructed() {
        return isExplicit() || this.obj.toASN1Primitive().encodeConstructed();
    }

    /* access modifiers changed from: package-private */
    public int encodedLength(boolean z10) throws IOException {
        ASN1Primitive aSN1Primitive = this.obj.toASN1Primitive();
        boolean isExplicit = isExplicit();
        int encodedLength = aSN1Primitive.encodedLength(isExplicit);
        if (isExplicit) {
            encodedLength += 3;
        }
        return encodedLength + (z10 ? ASN1OutputStream.getLengthOfIdentifier(this.tagNo) : 0);
    }

    /* access modifiers changed from: package-private */
    public String getASN1Encoding() {
        return ASN1Encoding.BER;
    }

    /* access modifiers changed from: package-private */
    public ASN1Sequence rebuildConstructed(ASN1Primitive aSN1Primitive) {
        return new BERSequence((ASN1Encodable) aSN1Primitive);
    }

    /* access modifiers changed from: package-private */
    public ASN1TaggedObject replaceTag(int i10, int i11) {
        return new BERTaggedObject(this.explicitness, i10, i11, this.obj);
    }
}
