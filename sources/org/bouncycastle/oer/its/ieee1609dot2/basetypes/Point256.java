package org.bouncycastle.oer.its.ieee1609dot2.basetypes;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.BigIntegers;

public class Point256 extends ASN1Object {

    /* renamed from: x  reason: collision with root package name */
    private final ASN1OctetString f45091x;

    /* renamed from: y  reason: collision with root package name */
    private final ASN1OctetString f45092y;

    public static class Builder {

        /* renamed from: x  reason: collision with root package name */
        private ASN1OctetString f45093x;

        /* renamed from: y  reason: collision with root package name */
        private ASN1OctetString f45094y;

        public Point256 createPoint256() {
            return new Point256(this.f45093x, this.f45094y);
        }

        public Builder setX(BigInteger bigInteger) {
            return setX(BigIntegers.asUnsignedByteArray(32, bigInteger));
        }

        public Builder setX(ASN1OctetString aSN1OctetString) {
            this.f45093x = aSN1OctetString;
            return this;
        }

        public Builder setX(byte[] bArr) {
            this.f45093x = new DEROctetString(bArr);
            return this;
        }

        public Builder setY(BigInteger bigInteger) {
            return setY(BigIntegers.asUnsignedByteArray(32, bigInteger));
        }

        public Builder setY(ASN1OctetString aSN1OctetString) {
            this.f45094y = aSN1OctetString;
            return this;
        }

        public Builder setY(byte[] bArr) {
            this.f45094y = new DEROctetString(bArr);
            return this;
        }
    }

    public Point256(ASN1OctetString aSN1OctetString, ASN1OctetString aSN1OctetString2) {
        if (aSN1OctetString == null || aSN1OctetString.getOctets().length != 32) {
            throw new IllegalArgumentException("x must be 32 bytes long");
        } else if (aSN1OctetString2 == null || aSN1OctetString2.getOctets().length != 32) {
            throw new IllegalArgumentException("y must be 32 bytes long");
        } else {
            this.f45091x = aSN1OctetString;
            this.f45092y = aSN1OctetString2;
        }
    }

    private Point256(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() == 2) {
            ASN1OctetString instance = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(0));
            this.f45091x = instance;
            ASN1OctetString instance2 = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(1));
            this.f45092y = instance2;
            if (instance.getOctets().length != 32) {
                throw new IllegalArgumentException("x must be 32 bytes long");
            } else if (instance2.getOctets().length != 32) {
                throw new IllegalArgumentException("y must be 32 bytes long");
            }
        } else {
            throw new IllegalArgumentException("expected sequence size of 2");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Point256 getInstance(Object obj) {
        if (obj instanceof Point256) {
            return (Point256) obj;
        }
        if (obj != null) {
            return new Point256(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public ASN1OctetString getX() {
        return this.f45091x;
    }

    public ASN1OctetString getY() {
        return this.f45092y;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1Encodable[]{this.f45091x, this.f45092y});
    }
}
