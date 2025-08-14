package org.bouncycastle.asn1;

import java.io.IOException;

public class BERApplicationSpecificParser extends BERTaggedObjectParser implements ASN1ApplicationSpecificParser {
    BERApplicationSpecificParser(int i10, ASN1StreamParser aSN1StreamParser) {
        super(64, i10, aSN1StreamParser);
    }

    public ASN1Encodable readObject() throws IOException {
        return parseExplicitBaseObject();
    }
}
