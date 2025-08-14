package org.bouncycastle.asn1;

import java.io.IOException;

class DLTaggedObjectParser extends BERTaggedObjectParser {
    private final boolean _constructed;

    DLTaggedObjectParser(int i10, int i11, boolean z10, ASN1StreamParser aSN1StreamParser) {
        super(i10, i11, aSN1StreamParser);
        this._constructed = z10;
    }

    public ASN1Primitive getLoadedObject() throws IOException {
        return this._parser.loadTaggedDL(this._tagClass, this._tagNo, this._constructed);
    }

    public boolean isConstructed() {
        return this._constructed;
    }

    public ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException {
        if (!z10) {
            return this._constructed ? this._parser.parseImplicitConstructedDL(i10) : this._parser.parseImplicitPrimitive(i10);
        }
        if (this._constructed) {
            return this._parser.parseObject(i10);
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    public ASN1Encodable parseExplicitBaseObject() throws IOException {
        if (this._constructed) {
            return this._parser.readObject();
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    public ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException {
        if (this._constructed) {
            return this._parser.parseTaggedObject();
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    public ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return 64 == i10 ? (DLApplicationSpecific) this._parser.loadTaggedDL(i10, i11, this._constructed) : new DLTaggedObjectParser(i10, i11, this._constructed, this._parser);
    }
}
