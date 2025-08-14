package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class DHParameter extends ASN1Object {

    /* renamed from: g  reason: collision with root package name */
    ASN1Integer f44696g;

    /* renamed from: l  reason: collision with root package name */
    ASN1Integer f44697l;

    /* renamed from: p  reason: collision with root package name */
    ASN1Integer f44698p;

    public DHParameter(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f44698p = new ASN1Integer(bigInteger);
        this.f44696g = new ASN1Integer(bigInteger2);
        this.f44697l = i10 != 0 ? new ASN1Integer((long) i10) : null;
    }

    private DHParameter(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f44698p = ASN1Integer.getInstance(objects.nextElement());
        this.f44696g = ASN1Integer.getInstance(objects.nextElement());
        this.f44697l = objects.hasMoreElements() ? (ASN1Integer) objects.nextElement() : null;
    }

    public static DHParameter getInstance(Object obj) {
        if (obj instanceof DHParameter) {
            return (DHParameter) obj;
        }
        if (obj != null) {
            return new DHParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f44696g.getPositiveValue();
    }

    public BigInteger getL() {
        ASN1Integer aSN1Integer = this.f44697l;
        if (aSN1Integer == null) {
            return null;
        }
        return aSN1Integer.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f44698p.getPositiveValue();
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.f44698p);
        aSN1EncodableVector.add(this.f44696g);
        if (getL() != null) {
            aSN1EncodableVector.add(this.f44697l);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
