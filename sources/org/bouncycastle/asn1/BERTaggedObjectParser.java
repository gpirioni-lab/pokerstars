package org.bouncycastle.asn1;

import java.io.IOException;

public class BERTaggedObjectParser implements ASN1TaggedObjectParser {
    final ASN1StreamParser _parser;
    final int _tagClass;
    final int _tagNo;

    BERTaggedObjectParser(int i10, int i11, ASN1StreamParser aSN1StreamParser) {
        this._tagClass = i10;
        this._tagNo = i11;
        this._parser = aSN1StreamParser;
    }

    public ASN1Primitive getLoadedObject() throws IOException {
        return this._parser.loadTaggedIL(this._tagClass, this._tagNo);
    }

    public ASN1Encodable getObjectParser(int i10, boolean z10) throws IOException {
        if (128 == getTagClass()) {
            return parseBaseUniversal(z10, i10);
        }
        throw new ASN1Exception("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public int getTagClass() {
        return this._tagClass;
    }

    public int getTagNo() {
        return this._tagNo;
    }

    public boolean hasContextTag(int i10) {
        return this._tagClass == 128 && this._tagNo == i10;
    }

    public boolean hasTag(int i10, int i11) {
        return this._tagClass == i10 && this._tagNo == i11;
    }

    public boolean isConstructed() {
        return true;
    }

    public ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException {
        return z10 ? this._parser.parseObject(i10) : this._parser.parseImplicitConstructedIL(i10);
    }

    public ASN1Encodable parseExplicitBaseObject() throws IOException {
        return this._parser.readObject();
    }

    public ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException {
        return this._parser.parseTaggedObject();
    }

    public ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return 64 == i10 ? new BERApplicationSpecificParser(i11, this._parser) : new BERTaggedObjectParser(i10, i11, this._parser);
    }

    public ASN1Primitive toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }
}
