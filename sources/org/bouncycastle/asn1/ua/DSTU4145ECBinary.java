package org.bouncycastle.asn1.ua;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.field.PolynomialExtensionField;
import org.bouncycastle.util.Arrays;

public class DSTU4145ECBinary extends ASN1Object {

    /* renamed from: a  reason: collision with root package name */
    ASN1Integer f44703a;

    /* renamed from: b  reason: collision with root package name */
    ASN1OctetString f44704b;

    /* renamed from: bp  reason: collision with root package name */
    ASN1OctetString f44705bp;

    /* renamed from: f  reason: collision with root package name */
    DSTU4145BinaryField f44706f;

    /* renamed from: n  reason: collision with root package name */
    ASN1Integer f44707n;
    BigInteger version = BigInteger.valueOf(0);

    private DSTU4145ECBinary(ASN1Sequence aSN1Sequence) {
        int i10 = 0;
        if (aSN1Sequence.getObjectAt(0) instanceof ASN1TaggedObject) {
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(0);
            if (!aSN1TaggedObject.isExplicit() || aSN1TaggedObject.getTagNo() != 0) {
                throw new IllegalArgumentException("object parse error");
            }
            this.version = ASN1Integer.getInstance(aSN1TaggedObject.getLoadedObject()).getValue();
            i10 = 1;
        }
        this.f44706f = DSTU4145BinaryField.getInstance(aSN1Sequence.getObjectAt(i10));
        int i11 = i10 + 1;
        this.f44703a = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i11));
        int i12 = i11 + 1;
        this.f44704b = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i12));
        int i13 = i12 + 1;
        this.f44707n = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i13));
        this.f44705bp = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i13 + 1));
    }

    public DSTU4145ECBinary(ECDomainParameters eCDomainParameters) {
        DSTU4145BinaryField dSTU4145BinaryField;
        ECCurve curve = eCDomainParameters.getCurve();
        if (ECAlgorithms.isF2mCurve(curve)) {
            int[] exponentsPresent = ((PolynomialExtensionField) curve.getField()).getMinimalPolynomial().getExponentsPresent();
            if (exponentsPresent.length == 3) {
                dSTU4145BinaryField = new DSTU4145BinaryField(exponentsPresent[2], exponentsPresent[1]);
            } else if (exponentsPresent.length == 5) {
                dSTU4145BinaryField = new DSTU4145BinaryField(exponentsPresent[4], exponentsPresent[1], exponentsPresent[2], exponentsPresent[3]);
            } else {
                throw new IllegalArgumentException("curve must have a trinomial or pentanomial basis");
            }
            this.f44706f = dSTU4145BinaryField;
            this.f44703a = new ASN1Integer(curve.getA().toBigInteger());
            this.f44704b = new DEROctetString(curve.getB().getEncoded());
            this.f44707n = new ASN1Integer(eCDomainParameters.getN());
            this.f44705bp = new DEROctetString(DSTU4145PointEncoder.encodePoint(eCDomainParameters.getG()));
            return;
        }
        throw new IllegalArgumentException("only binary domain is possible");
    }

    public static DSTU4145ECBinary getInstance(Object obj) {
        if (obj instanceof DSTU4145ECBinary) {
            return (DSTU4145ECBinary) obj;
        }
        if (obj != null) {
            return new DSTU4145ECBinary(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getA() {
        return this.f44703a.getValue();
    }

    public byte[] getB() {
        return Arrays.clone(this.f44704b.getOctets());
    }

    public DSTU4145BinaryField getField() {
        return this.f44706f;
    }

    public byte[] getG() {
        return Arrays.clone(this.f44705bp.getOctets());
    }

    public BigInteger getN() {
        return this.f44707n.getValue();
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        if (this.version.compareTo(BigInteger.valueOf(0)) != 0) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, (ASN1Encodable) new ASN1Integer(this.version)));
        }
        aSN1EncodableVector.add(this.f44706f);
        aSN1EncodableVector.add(this.f44703a);
        aSN1EncodableVector.add(this.f44704b);
        aSN1EncodableVector.add(this.f44707n);
        aSN1EncodableVector.add(this.f44705bp);
        return new DERSequence(aSN1EncodableVector);
    }
}
