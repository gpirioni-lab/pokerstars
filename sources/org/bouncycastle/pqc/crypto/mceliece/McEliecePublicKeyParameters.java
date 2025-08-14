package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

public class McEliecePublicKeyParameters extends McElieceKeyParameters {

    /* renamed from: g  reason: collision with root package name */
    private GF2Matrix f45190g;

    /* renamed from: n  reason: collision with root package name */
    private int f45191n;

    /* renamed from: t  reason: collision with root package name */
    private int f45192t;

    public McEliecePublicKeyParameters(int i10, int i11, GF2Matrix gF2Matrix) {
        super(false, (McElieceParameters) null);
        this.f45191n = i10;
        this.f45192t = i11;
        this.f45190g = new GF2Matrix(gF2Matrix);
    }

    public GF2Matrix getG() {
        return this.f45190g;
    }

    public int getK() {
        return this.f45190g.getNumRows();
    }

    public int getN() {
        return this.f45191n;
    }

    public int getT() {
        return this.f45192t;
    }
}
