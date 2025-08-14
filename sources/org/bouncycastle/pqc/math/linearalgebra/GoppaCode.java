package org.bouncycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;

public final class GoppaCode {

    public static class MaMaPe {

        /* renamed from: h  reason: collision with root package name */
        private GF2Matrix f45233h;

        /* renamed from: p  reason: collision with root package name */
        private Permutation f45234p;

        /* renamed from: s  reason: collision with root package name */
        private GF2Matrix f45235s;

        public MaMaPe(GF2Matrix gF2Matrix, GF2Matrix gF2Matrix2, Permutation permutation) {
            this.f45235s = gF2Matrix;
            this.f45233h = gF2Matrix2;
            this.f45234p = permutation;
        }

        public GF2Matrix getFirstMatrix() {
            return this.f45235s;
        }

        public Permutation getPermutation() {
            return this.f45234p;
        }

        public GF2Matrix getSecondMatrix() {
            return this.f45233h;
        }
    }

    public static class MatrixSet {

        /* renamed from: g  reason: collision with root package name */
        private GF2Matrix f45236g;
        private int[] setJ;

        public MatrixSet(GF2Matrix gF2Matrix, int[] iArr) {
            this.f45236g = gF2Matrix;
            this.setJ = iArr;
        }

        public GF2Matrix getG() {
            return this.f45236g;
        }

        public int[] getSetJ() {
            return this.setJ;
        }
    }

    private GoppaCode() {
    }

    public static MaMaPe computeSystematicForm(GF2Matrix gF2Matrix, SecureRandom secureRandom) {
        Permutation permutation;
        GF2Matrix gF2Matrix2;
        GF2Matrix leftSubMatrix;
        boolean z10;
        int numColumns = gF2Matrix.getNumColumns();
        GF2Matrix gF2Matrix3 = null;
        do {
            permutation = new Permutation(numColumns, secureRandom);
            gF2Matrix2 = (GF2Matrix) gF2Matrix.rightMultiply(permutation);
            leftSubMatrix = gF2Matrix2.getLeftSubMatrix();
            z10 = true;
            try {
                gF2Matrix3 = (GF2Matrix) leftSubMatrix.computeInverse();
                continue;
            } catch (ArithmeticException unused) {
                z10 = false;
                continue;
            }
        } while (!z10);
        return new MaMaPe(leftSubMatrix, ((GF2Matrix) gF2Matrix3.rightMultiply((Matrix) gF2Matrix2)).getRightSubMatrix(), permutation);
    }

    public static GF2Matrix createCanonicalCheckMatrix(GF2mField gF2mField, PolynomialGF2mSmallM polynomialGF2mSmallM) {
        GF2mField gF2mField2 = gF2mField;
        PolynomialGF2mSmallM polynomialGF2mSmallM2 = polynomialGF2mSmallM;
        int degree = gF2mField.getDegree();
        int i10 = 1 << degree;
        int degree2 = polynomialGF2mSmallM.getDegree();
        int[] iArr = new int[2];
        iArr[1] = i10;
        iArr[0] = degree2;
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance(cls, iArr);
        int[] iArr3 = new int[2];
        iArr3[1] = i10;
        iArr3[0] = degree2;
        int[][] iArr4 = (int[][]) Array.newInstance(cls, iArr3);
        for (int i11 = 0; i11 < i10; i11++) {
            iArr4[0][i11] = gF2mField2.inverse(polynomialGF2mSmallM2.evaluateAt(i11));
        }
        for (int i12 = 1; i12 < degree2; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                iArr4[i12][i13] = gF2mField2.mult(iArr4[i12 - 1][i13], i13);
            }
        }
        for (int i14 = 0; i14 < degree2; i14++) {
            for (int i15 = 0; i15 < i10; i15++) {
                for (int i16 = 0; i16 <= i14; i16++) {
                    int[] iArr5 = iArr2[i14];
                    iArr5[i15] = gF2mField2.add(iArr5[i15], gF2mField2.mult(iArr4[i16][i15], polynomialGF2mSmallM2.getCoefficient((degree2 + i16) - i14)));
                }
            }
        }
        int[] iArr6 = new int[2];
        iArr6[1] = (i10 + 31) >>> 5;
        iArr6[0] = degree2 * degree;
        int[][] iArr7 = (int[][]) Array.newInstance(Integer.TYPE, iArr6);
        for (int i17 = 0; i17 < i10; i17++) {
            int i18 = i17 >>> 5;
            int i19 = 1 << (i17 & 31);
            for (int i20 = 0; i20 < degree2; i20++) {
                int i21 = iArr2[i20][i17];
                for (int i22 = 0; i22 < degree; i22++) {
                    if (((i21 >>> i22) & 1) != 0) {
                        int[] iArr8 = iArr7[(((i20 + 1) * degree) - i22) - 1];
                        iArr8[i18] = iArr8[i18] ^ i19;
                    }
                }
            }
        }
        return new GF2Matrix(i10, iArr7);
    }

    public static GF2Vector syndromeDecode(GF2Vector gF2Vector, GF2mField gF2mField, PolynomialGF2mSmallM polynomialGF2mSmallM, PolynomialGF2mSmallM[] polynomialGF2mSmallMArr) {
        int degree = 1 << gF2mField.getDegree();
        GF2Vector gF2Vector2 = new GF2Vector(degree);
        if (!gF2Vector.isZero()) {
            PolynomialGF2mSmallM[] modPolynomialToFracton = new PolynomialGF2mSmallM(gF2Vector.toExtensionFieldVector(gF2mField)).modInverse(polynomialGF2mSmallM).addMonomial(1).modSquareRootMatrix(polynomialGF2mSmallMArr).modPolynomialToFracton(polynomialGF2mSmallM);
            PolynomialGF2mSmallM polynomialGF2mSmallM2 = modPolynomialToFracton[0];
            PolynomialGF2mSmallM multiply = polynomialGF2mSmallM2.multiply(polynomialGF2mSmallM2);
            PolynomialGF2mSmallM polynomialGF2mSmallM3 = modPolynomialToFracton[1];
            PolynomialGF2mSmallM add = multiply.add(polynomialGF2mSmallM3.multiply(polynomialGF2mSmallM3).multWithMonomial(1));
            PolynomialGF2mSmallM multWithElement = add.multWithElement(gF2mField.inverse(add.getHeadCoefficient()));
            for (int i10 = 0; i10 < degree; i10++) {
                if (multWithElement.evaluateAt(i10) == 0) {
                    gF2Vector2.setBit(i10);
                }
            }
        }
        return gF2Vector2;
    }
}
