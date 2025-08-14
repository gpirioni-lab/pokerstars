package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.util.Arrays;

public abstract class ASN1TaggedObject extends ASN1Primitive implements ASN1TaggedObjectParser {
    private static final int DECLARED_EXPLICIT = 1;
    private static final int DECLARED_IMPLICIT = 2;
    private static final int PARSED_EXPLICIT = 3;
    private static final int PARSED_IMPLICIT = 4;
    final int explicitness;
    final ASN1Encodable obj;
    final int tagClass;
    final int tagNo;

    ASN1TaggedObject(int i10, int i11, int i12, ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable == null) {
            throw new NullPointerException("'obj' cannot be null");
        } else if (i11 == 0 || (i11 & 192) != i11) {
            throw new IllegalArgumentException("invalid tag class: " + i11);
        } else {
            this.explicitness = aSN1Encodable instanceof ASN1Choice ? 1 : i10;
            this.tagClass = i11;
            this.tagNo = i12;
            this.obj = aSN1Encodable;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    protected ASN1TaggedObject(boolean z10, int i10, int i11, ASN1Encodable aSN1Encodable) {
        this(z10 ? 1 : 2, i10, i11, aSN1Encodable);
    }

    protected ASN1TaggedObject(boolean z10, int i10, ASN1Encodable aSN1Encodable) {
        this(z10, 128, i10, aSN1Encodable);
    }

    private static ASN1TaggedObject checkedCast(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof ASN1TaggedObject) {
            return (ASN1TaggedObject) aSN1Primitive;
        }
        throw new IllegalStateException("unexpected object: " + aSN1Primitive.getClass().getName());
    }

    static ASN1Primitive createConstructedDL(int i10, int i11, ASN1EncodableVector aSN1EncodableVector) {
        DLTaggedObject dLTaggedObject;
        boolean z10 = true;
        if (aSN1EncodableVector.size() != 1) {
            z10 = false;
        }
        if (z10) {
            ASN1Encodable aSN1Encodable = aSN1EncodableVector.get(0);
        } else {
            dLTaggedObject = new DLTaggedObject(4, i10, i11, (ASN1Encodable) DLFactory.createSequence(aSN1EncodableVector));
        }
        return i10 != 64 ? dLTaggedObject : new DLApplicationSpecific(dLTaggedObject);
    }

    static ASN1Primitive createConstructedIL(int i10, int i11, ASN1EncodableVector aSN1EncodableVector) {
        BERTaggedObject bERTaggedObject;
        boolean z10 = true;
        if (aSN1EncodableVector.size() != 1) {
            z10 = false;
        }
        if (z10) {
            ASN1Encodable aSN1Encodable = aSN1EncodableVector.get(0);
        } else {
            bERTaggedObject = new BERTaggedObject(4, i10, i11, (ASN1Encodable) BERFactory.createSequence(aSN1EncodableVector));
        }
        return i10 != 64 ? bERTaggedObject : new BERApplicationSpecific(bERTaggedObject);
    }

    static ASN1Primitive createPrimitive(int i10, int i11, byte[] bArr) {
        DLTaggedObject dLTaggedObject = new DLTaggedObject(4, i10, i11, (ASN1Encodable) new DEROctetString(bArr));
        return i10 != 64 ? dLTaggedObject : new DLApplicationSpecific(dLTaggedObject);
    }

    public static ASN1TaggedObject getInstance(Object obj2) {
        if (obj2 == null || (obj2 instanceof ASN1TaggedObject)) {
            return (ASN1TaggedObject) obj2;
        }
        if (obj2 instanceof ASN1Encodable) {
            ASN1Primitive aSN1Primitive = ((ASN1Encodable) obj2).toASN1Primitive();
            if (aSN1Primitive instanceof ASN1TaggedObject) {
                return (ASN1TaggedObject) aSN1Primitive;
            }
        } else if (obj2 instanceof byte[]) {
            try {
                return checkedCast(ASN1Primitive.fromByteArray((byte[]) obj2));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj2.getClass().getName());
    }

    public static ASN1TaggedObject getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        if (128 != aSN1TaggedObject.getTagClass()) {
            throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
        } else if (z10) {
            return aSN1TaggedObject.getExplicitBaseTagged();
        } else {
            throw new IllegalArgumentException("this method not valid for implicitly tagged tagged objects");
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1TaggedObject)) {
            return false;
        }
        ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
        if (this.tagNo != aSN1TaggedObject.tagNo || this.tagClass != aSN1TaggedObject.tagClass) {
            return false;
        }
        if (this.explicitness != aSN1TaggedObject.explicitness && isExplicit() != aSN1TaggedObject.isExplicit()) {
            return false;
        }
        ASN1Primitive aSN1Primitive2 = this.obj.toASN1Primitive();
        ASN1Primitive aSN1Primitive3 = aSN1TaggedObject.obj.toASN1Primitive();
        if (aSN1Primitive2 == aSN1Primitive3) {
            return true;
        }
        if (isExplicit()) {
            return aSN1Primitive2.asn1Equals(aSN1Primitive3);
        }
        try {
            return Arrays.areEqual(getEncoded(), aSN1TaggedObject.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public abstract String getASN1Encoding();

    public ASN1Object getBaseObject() {
        ASN1Encodable aSN1Encodable = this.obj;
        return aSN1Encodable instanceof ASN1Object ? (ASN1Object) aSN1Encodable : aSN1Encodable.toASN1Primitive();
    }

    public ASN1Primitive getBaseUniversal(boolean z10, int i10) {
        ASN1UniversalType aSN1UniversalType = ASN1UniversalTypes.get(i10);
        if (aSN1UniversalType != null) {
            return getBaseUniversal(z10, aSN1UniversalType);
        }
        throw new IllegalArgumentException("unsupported UNIVERSAL tag number: " + i10);
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive getBaseUniversal(boolean z10, ASN1UniversalType aSN1UniversalType) {
        if (z10) {
            if (isExplicit()) {
                return aSN1UniversalType.checkedCast(this.obj.toASN1Primitive());
            }
            throw new IllegalStateException("object explicit - implicit expected.");
        } else if (1 != this.explicitness) {
            ASN1Primitive aSN1Primitive = this.obj.toASN1Primitive();
            int i10 = this.explicitness;
            return i10 != 3 ? i10 != 4 ? aSN1UniversalType.checkedCast(aSN1Primitive) : aSN1Primitive instanceof ASN1Sequence ? aSN1UniversalType.fromImplicitConstructed((ASN1Sequence) aSN1Primitive) : aSN1UniversalType.fromImplicitPrimitive((DEROctetString) aSN1Primitive) : aSN1UniversalType.fromImplicitConstructed(rebuildConstructed(aSN1Primitive));
        } else {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] getContents() {
        try {
            byte[] encoded = this.obj.toASN1Primitive().getEncoded(getASN1Encoding());
            if (isExplicit()) {
                return encoded;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(encoded);
            ASN1InputStream.readTagNumber(byteArrayInputStream, byteArrayInputStream.read());
            int readLength = ASN1InputStream.readLength(byteArrayInputStream, byteArrayInputStream.available(), false);
            int available = byteArrayInputStream.available();
            int i10 = readLength < 0 ? available - 2 : available;
            if (i10 >= 0) {
                byte[] bArr = new byte[i10];
                System.arraycopy(encoded, encoded.length - available, bArr, 0, i10);
                return bArr;
            }
            throw new ASN1ParsingException("failed to get contents");
        } catch (IOException e10) {
            throw new ASN1ParsingException("failed to get contents", e10);
        }
    }

    public ASN1Object getExplicitBaseObject() {
        if (isExplicit()) {
            ASN1Encodable aSN1Encodable = this.obj;
            return aSN1Encodable instanceof ASN1Object ? (ASN1Object) aSN1Encodable : aSN1Encodable.toASN1Primitive();
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    public ASN1TaggedObject getExplicitBaseTagged() {
        if (isExplicit()) {
            return checkedCast(this.obj.toASN1Primitive());
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    public ASN1TaggedObject getImplicitBaseTagged(int i10, int i11) {
        if (i10 == 0 || (i10 & 192) != i10) {
            throw new IllegalArgumentException("invalid base tag class: " + i10);
        }
        int i12 = this.explicitness;
        if (i12 != 1) {
            return i12 != 2 ? replaceTag(i10, i11) : ASN1Util.checkTag(checkedCast(this.obj.toASN1Primitive()), i10, i11);
        }
        throw new IllegalStateException("object explicit - implicit expected.");
    }

    public final ASN1Primitive getLoadedObject() {
        return this;
    }

    public ASN1Primitive getObject() {
        if (128 == getTagClass()) {
            return this.obj.toASN1Primitive();
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public ASN1Encodable getObjectParser(int i10, boolean z10) throws IOException {
        if (128 == getTagClass()) {
            return parseBaseUniversal(z10, i10);
        }
        throw new ASN1Exception("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public int getTagClass() {
        return this.tagClass;
    }

    public int getTagNo() {
        return this.tagNo;
    }

    public boolean hasContextTag(int i10) {
        return this.tagClass == 128 && this.tagNo == i10;
    }

    public boolean hasTag(int i10, int i11) {
        return this.tagClass == i10 && this.tagNo == i11;
    }

    public int hashCode() {
        return (((this.tagClass * 7919) ^ this.tagNo) ^ (isExplicit() ? 15 : 240)) ^ this.obj.toASN1Primitive().hashCode();
    }

    /* access modifiers changed from: package-private */
    public boolean isConstructed() {
        return encodeConstructed();
    }

    public boolean isExplicit() {
        int i10 = this.explicitness;
        return i10 == 1 || i10 == 3;
    }

    /* access modifiers changed from: package-private */
    public boolean isParsed() {
        int i10 = this.explicitness;
        return i10 == 3 || i10 == 4;
    }

    public ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException {
        ASN1Primitive baseUniversal = getBaseUniversal(z10, i10);
        return i10 != 3 ? i10 != 4 ? i10 != 16 ? i10 != 17 ? baseUniversal : ((ASN1Set) baseUniversal).parser() : ((ASN1Sequence) baseUniversal).parser() : ((ASN1OctetString) baseUniversal).parser() : ((ASN1BitString) baseUniversal).parser();
    }

    public ASN1Encodable parseExplicitBaseObject() throws IOException {
        return getExplicitBaseObject();
    }

    public ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException {
        return getExplicitBaseTagged();
    }

    public ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return getImplicitBaseTagged(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public abstract ASN1Sequence rebuildConstructed(ASN1Primitive aSN1Primitive);

    /* access modifiers changed from: package-private */
    public abstract ASN1TaggedObject replaceTag(int i10, int i11);

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDERObject() {
        return new DERTaggedObject(this.explicitness, this.tagClass, this.tagNo, this.obj);
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive toDLObject() {
        return new DLTaggedObject(this.explicitness, this.tagClass, this.tagNo, this.obj);
    }

    public String toString() {
        return ASN1Util.getTagText(this.tagClass, this.tagNo) + this.obj;
    }
}
