package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class ECGOST3410ParamSetParameters extends ASN1Object {

    /* renamed from: a  reason: collision with root package name */
    ASN1Integer f44684a;

    /* renamed from: b  reason: collision with root package name */
    ASN1Integer f44685b;

    /* renamed from: p  reason: collision with root package name */
    ASN1Integer f44686p;

    /* renamed from: q  reason: collision with root package name */
    ASN1Integer f44687q;

    /* renamed from: x  reason: collision with root package name */
    ASN1Integer f44688x;

    /* renamed from: y  reason: collision with root package name */
    ASN1Integer f44689y;

    public ECGOST3410ParamSetParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10, BigInteger bigInteger5) {
        this.f44684a = new ASN1Integer(bigInteger);
        this.f44685b = new ASN1Integer(bigInteger2);
        this.f44686p = new ASN1Integer(bigInteger3);
        this.f44687q = new ASN1Integer(bigInteger4);
        this.f44688x = new ASN1Integer((long) i10);
        this.f44689y = new ASN1Integer(bigInteger5);
    }

    public ECGOST3410ParamSetParameters(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f44684a = (ASN1Integer) objects.nextElement();
        this.f44685b = (ASN1Integer) objects.nextElement();
        this.f44686p = (ASN1Integer) objects.nextElement();
        this.f44687q = (ASN1Integer) objects.nextElement();
        this.f44688x = (ASN1Integer) objects.nextElement();
        this.f44689y = (ASN1Integer) objects.nextElement();
    }

    public static ECGOST3410ParamSetParameters getInstance(Object obj) {
        if (obj == null || (obj instanceof ECGOST3410ParamSetParameters)) {
            return (ECGOST3410ParamSetParameters) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new ECGOST3410ParamSetParameters((ASN1Sequence) obj);
        }
        throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public static ECGOST3410ParamSetParameters getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z10));
    }

    public BigInteger getA() {
        return this.f44684a.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f44686p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f44687q.getPositiveValue();
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        aSN1EncodableVector.add(this.f44684a);
        aSN1EncodableVector.add(this.f44685b);
        aSN1EncodableVector.add(this.f44686p);
        aSN1EncodableVector.add(this.f44687q);
        aSN1EncodableVector.add(this.f44688x);
        aSN1EncodableVector.add(this.f44689y);
        return new DERSequence(aSN1EncodableVector);
    }
}
