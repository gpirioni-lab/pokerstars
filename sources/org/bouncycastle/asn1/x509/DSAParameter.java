package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class DSAParameter extends ASN1Object {

    /* renamed from: g  reason: collision with root package name */
    ASN1Integer f44715g;

    /* renamed from: p  reason: collision with root package name */
    ASN1Integer f44716p;

    /* renamed from: q  reason: collision with root package name */
    ASN1Integer f44717q;

    public DSAParameter(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f44716p = new ASN1Integer(bigInteger);
        this.f44717q = new ASN1Integer(bigInteger2);
        this.f44715g = new ASN1Integer(bigInteger3);
    }

    private DSAParameter(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() == 3) {
            Enumeration objects = aSN1Sequence.getObjects();
            this.f44716p = ASN1Integer.getInstance(objects.nextElement());
            this.f44717q = ASN1Integer.getInstance(objects.nextElement());
            this.f44715g = ASN1Integer.getInstance(objects.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence.size());
    }

    public static DSAParameter getInstance(Object obj) {
        if (obj instanceof DSAParameter) {
            return (DSAParameter) obj;
        }
        if (obj != null) {
            return new DSAParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public static DSAParameter getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z10));
    }

    public BigInteger getG() {
        return this.f44715g.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f44716p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f44717q.getPositiveValue();
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.f44716p);
        aSN1EncodableVector.add(this.f44717q);
        aSN1EncodableVector.add(this.f44715g);
        return new DERSequence(aSN1EncodableVector);
    }
}
