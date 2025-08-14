package org.bouncycastle.pqc.crypto.sphincsplus;

import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

public class SPHINCSPlusPrivateKeyParameters extends SPHINCSPlusKeyParameters {

    /* renamed from: pk  reason: collision with root package name */
    final PK f45211pk;

    /* renamed from: sk  reason: collision with root package name */
    final SK f45212sk;

    SPHINCSPlusPrivateKeyParameters(SPHINCSPlusParameters sPHINCSPlusParameters, SK sk2, PK pk2) {
        super(true, sPHINCSPlusParameters);
        this.f45212sk = sk2;
        this.f45211pk = pk2;
    }

    public SPHINCSPlusPrivateKeyParameters(SPHINCSPlusParameters sPHINCSPlusParameters, byte[] bArr) {
        super(true, sPHINCSPlusParameters);
        int i10 = sPHINCSPlusParameters.getEngine().N;
        int i11 = i10 * 4;
        if (bArr.length == i11) {
            int i12 = i10 * 2;
            this.f45212sk = new SK(Arrays.copyOfRange(bArr, 0, i10), Arrays.copyOfRange(bArr, i10, i12));
            int i13 = i10 * 3;
            this.f45211pk = new PK(Arrays.copyOfRange(bArr, i12, i13), Arrays.copyOfRange(bArr, i13, i11));
            return;
        }
        throw new IllegalArgumentException("private key encoding does not match parameters");
    }

    public byte[] getEncoded() {
        byte[] intToBigEndian = Pack.intToBigEndian(SPHINCSPlusParameters.getID(getParameters()).intValue());
        SK sk2 = this.f45212sk;
        byte[] bArr = sk2.seed;
        byte[] bArr2 = sk2.prf;
        PK pk2 = this.f45211pk;
        return Arrays.concatenate(intToBigEndian, Arrays.concatenate(bArr, bArr2, pk2.seed, pk2.root));
    }

    public byte[] getEncodedPublicKey() {
        byte[] intToBigEndian = Pack.intToBigEndian(SPHINCSPlusParameters.getID(getParameters()).intValue());
        PK pk2 = this.f45211pk;
        return Arrays.concatenate(intToBigEndian, pk2.seed, pk2.root);
    }

    public byte[] getPrf() {
        return Arrays.clone(this.f45212sk.prf);
    }

    public byte[] getPublicKey() {
        PK pk2 = this.f45211pk;
        return Arrays.concatenate(pk2.seed, pk2.root);
    }

    public byte[] getPublicSeed() {
        return Arrays.clone(this.f45211pk.seed);
    }

    public byte[] getSeed() {
        return Arrays.clone(this.f45212sk.seed);
    }
}
