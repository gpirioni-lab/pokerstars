package org.bouncycastle.oer.its.ieee1609dot2.basetypes;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.Arrays;

public class EciesP256EncryptedKey extends ASN1Object {

    /* renamed from: c  reason: collision with root package name */
    private final ASN1OctetString f45084c;

    /* renamed from: t  reason: collision with root package name */
    private final ASN1OctetString f45085t;

    /* renamed from: v  reason: collision with root package name */
    private final EccP256CurvePoint f45086v;

    public static class Builder {

        /* renamed from: c  reason: collision with root package name */
        private ASN1OctetString f45087c;

        /* renamed from: t  reason: collision with root package name */
        private ASN1OctetString f45088t;

        /* renamed from: v  reason: collision with root package name */
        private EccP256CurvePoint f45089v;

        public EciesP256EncryptedKey createEciesP256EncryptedKey() {
            return new EciesP256EncryptedKey(this.f45089v, this.f45087c, this.f45088t);
        }

        public Builder setC(ASN1OctetString aSN1OctetString) {
            this.f45087c = aSN1OctetString;
            return this;
        }

        public Builder setC(byte[] bArr) {
            this.f45087c = new DEROctetString(Arrays.clone(bArr));
            return this;
        }

        public Builder setT(ASN1OctetString aSN1OctetString) {
            this.f45088t = aSN1OctetString;
            return this;
        }

        public Builder setT(byte[] bArr) {
            this.f45088t = new DEROctetString(Arrays.clone(bArr));
            return this;
        }

        public Builder setV(EccP256CurvePoint eccP256CurvePoint) {
            this.f45089v = eccP256CurvePoint;
            return this;
        }
    }

    private EciesP256EncryptedKey(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() == 3) {
            this.f45086v = EccP256CurvePoint.getInstance(aSN1Sequence.getObjectAt(0));
            this.f45084c = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(1));
            this.f45085t = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(2));
            return;
        }
        throw new IllegalArgumentException("expected sequence size of 3");
    }

    public EciesP256EncryptedKey(EccP256CurvePoint eccP256CurvePoint, ASN1OctetString aSN1OctetString, ASN1OctetString aSN1OctetString2) {
        this.f45086v = eccP256CurvePoint;
        this.f45084c = aSN1OctetString;
        this.f45085t = aSN1OctetString2;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EciesP256EncryptedKey getInstance(Object obj) {
        if (obj instanceof EciesP256EncryptedKey) {
            return (EciesP256EncryptedKey) obj;
        }
        if (obj != null) {
            return new EciesP256EncryptedKey(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public ASN1OctetString getC() {
        return this.f45084c;
    }

    public ASN1OctetString getT() {
        return this.f45085t;
    }

    public EccP256CurvePoint getV() {
        return this.f45086v;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1Encodable[]{this.f45086v, this.f45084c, this.f45085t});
    }
}
