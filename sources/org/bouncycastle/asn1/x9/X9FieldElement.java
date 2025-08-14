package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.math.ec.ECFieldElement;

public class X9FieldElement extends ASN1Object {
    private static X9IntegerConverter converter = new X9IntegerConverter();

    /* renamed from: f  reason: collision with root package name */
    protected ECFieldElement f44734f;

    public X9FieldElement(ECFieldElement eCFieldElement) {
        this.f44734f = eCFieldElement;
    }

    public ECFieldElement getValue() {
        return this.f44734f;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DEROctetString(converter.integerToBytes(this.f44734f.toBigInteger(), converter.getByteLength(this.f44734f)));
    }
}
