package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1ApplicationSpecific extends ASN1TaggedObject implements ASN1ApplicationSpecificParser {
    final ASN1TaggedObject taggedObject;

    ASN1ApplicationSpecific(ASN1TaggedObject aSN1TaggedObject) {
        super(aSN1TaggedObject.explicitness, checkTagClass(aSN1TaggedObject.tagClass), aSN1TaggedObject.tagNo, aSN1TaggedObject.obj);
        this.taggedObject = aSN1TaggedObject;
    }

    private static int checkTagClass(int i10) {
        if (64 == i10) {
            return i10;
        }
        throw new IllegalArgumentException();
    }

    public static ASN1ApplicationSpecific getInstance(Object obj) {
        if (obj == null || (obj instanceof ASN1ApplicationSpecific)) {
            return (ASN1ApplicationSpecific) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to construct object from byte[]: " + e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
    }

    /* access modifiers changed from: package-private */
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        this.taggedObject.encode(aSN1OutputStream, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean encodeConstructed() {
        return this.taggedObject.encodeConstructed();
    }

    /* access modifiers changed from: package-private */
    public int encodedLength(boolean z10) throws IOException {
        return this.taggedObject.encodedLength(z10);
    }

    /* access modifiers changed from: package-private */
    public String getASN1Encoding() {
        return this.taggedObject.getASN1Encoding();
    }

    public int getApplicationTag() {
        return this.taggedObject.getTagNo();
    }

    public byte[] getContents() {
        return this.taggedObject.getContents();
    }

    public ASN1Primitive getEnclosedObject() throws IOException {
        return this.taggedObject.getBaseObject().toASN1Primitive();
    }

    public ASN1Primitive getObject(int i10) throws IOException {
        return this.taggedObject.getBaseUniversal(false, i10);
    }

    public ASN1Encodable getObjectParser(int i10, boolean z10) throws IOException {
        throw new ASN1Exception("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public ASN1TaggedObject getTaggedObject() {
        return this.taggedObject;
    }

    public boolean hasApplicationTag(int i10) {
        return this.tagNo == i10;
    }

    public boolean hasContextTag(int i10) {
        return false;
    }

    public boolean isConstructed() {
        return this.taggedObject.isConstructed();
    }

    public ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException {
        return this.taggedObject.parseBaseUniversal(z10, i10);
    }

    public ASN1Encodable parseExplicitBaseObject() throws IOException {
        return this.taggedObject.parseExplicitBaseObject();
    }

    public ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException {
        return this.taggedObject.parseExplicitBaseTagged();
    }

    public ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return this.taggedObject.parseImplicitBaseTagged(i10, i11);
    }

    public ASN1Encodable readObject() throws IOException {
        return parseExplicitBaseObject();
    }

    /* access modifiers changed from: package-private */
    public ASN1Sequence rebuildConstructed(ASN1Primitive aSN1Primitive) {
        return this.taggedObject.rebuildConstructed(aSN1Primitive);
    }

    /* access modifiers changed from: package-private */
    public ASN1TaggedObject replaceTag(int i10, int i11) {
        return this.taggedObject.replaceTag(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDERObject() {
        return new DERApplicationSpecific((ASN1TaggedObject) this.taggedObject.toDERObject());
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDLObject() {
        return new DLApplicationSpecific((ASN1TaggedObject) this.taggedObject.toDLObject());
    }
}
