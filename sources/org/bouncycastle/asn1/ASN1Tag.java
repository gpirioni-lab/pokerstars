package org.bouncycastle.asn1;

final class ASN1Tag {
    private final int tagClass;
    private final int tagNumber;

    private ASN1Tag(int i10, int i11) {
        this.tagClass = i10;
        this.tagNumber = i11;
    }

    static ASN1Tag create(int i10, int i11) {
        return new ASN1Tag(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public int getTagClass() {
        return this.tagClass;
    }

    /* access modifiers changed from: package-private */
    public int getTagNumber() {
        return this.tagNumber;
    }
}
