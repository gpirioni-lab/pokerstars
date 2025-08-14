package org.bouncycastle.asn1;

import java.io.IOException;

public interface ASN1TaggedObjectParser extends ASN1Encodable, InMemoryRepresentable {
    ASN1Encodable getObjectParser(int i10, boolean z10) throws IOException;

    int getTagClass();

    int getTagNo();

    boolean hasContextTag(int i10);

    boolean hasTag(int i10, int i11);

    ASN1Encodable parseBaseUniversal(boolean z10, int i10) throws IOException;

    ASN1Encodable parseExplicitBaseObject() throws IOException;

    ASN1TaggedObjectParser parseExplicitBaseTagged() throws IOException;

    ASN1TaggedObjectParser parseImplicitBaseTagged(int i10, int i11) throws IOException;
}
