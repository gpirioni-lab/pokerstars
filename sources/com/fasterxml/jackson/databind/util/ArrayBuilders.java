package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;

public final class ArrayBuilders {

    /* renamed from: a  reason: collision with root package name */
    private BooleanBuilder f10535a = null;

    /* renamed from: b  reason: collision with root package name */
    private ByteBuilder f10536b = null;

    /* renamed from: c  reason: collision with root package name */
    private ShortBuilder f10537c = null;

    /* renamed from: d  reason: collision with root package name */
    private IntBuilder f10538d = null;

    /* renamed from: e  reason: collision with root package name */
    private LongBuilder f10539e = null;

    /* renamed from: f  reason: collision with root package name */
    private FloatBuilder f10540f = null;

    /* renamed from: g  reason: collision with root package name */
    private DoubleBuilder f10541g = null;

    public static final class BooleanBuilder extends PrimitiveArrayBuilder<boolean[]> {
        public final boolean[] _constructArray(int i10) {
            return new boolean[i10];
        }
    }

    public static final class ByteBuilder extends PrimitiveArrayBuilder<byte[]> {
        public final byte[] _constructArray(int i10) {
            return new byte[i10];
        }
    }

    public static final class DoubleBuilder extends PrimitiveArrayBuilder<double[]> {
        public final double[] _constructArray(int i10) {
            return new double[i10];
        }
    }

    public static final class FloatBuilder extends PrimitiveArrayBuilder<float[]> {
        public final float[] _constructArray(int i10) {
            return new float[i10];
        }
    }

    public static final class IntBuilder extends PrimitiveArrayBuilder<int[]> {
        public final int[] _constructArray(int i10) {
            return new int[i10];
        }
    }

    public static final class LongBuilder extends PrimitiveArrayBuilder<long[]> {
        public final long[] _constructArray(int i10) {
            return new long[i10];
        }
    }

    public static final class ShortBuilder extends PrimitiveArrayBuilder<short[]> {
        public final short[] _constructArray(int i10) {
            return new short[i10];
        }
    }

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f10542a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f10543b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f10544c;

        a(Class cls, int i10, Object obj) {
            this.f10542a = cls;
            this.f10543b = i10;
            this.f10544c = obj;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!ClassUtil.F(obj, this.f10542a) || Array.getLength(obj) != this.f10543b) {
                return false;
            }
            for (int i10 = 0; i10 < this.f10543b; i10++) {
                Object obj2 = Array.get(this.f10544c, i10);
                Object obj3 = Array.get(obj, i10);
                if (obj2 != obj3 && obj2 != null && !obj2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        }
    }

    public static Object a(Object obj) {
        return new a(obj.getClass(), Array.getLength(obj), obj);
    }

    public BooleanBuilder b() {
        if (this.f10535a == null) {
            this.f10535a = new BooleanBuilder();
        }
        return this.f10535a;
    }

    public ByteBuilder c() {
        if (this.f10536b == null) {
            this.f10536b = new ByteBuilder();
        }
        return this.f10536b;
    }

    public DoubleBuilder d() {
        if (this.f10541g == null) {
            this.f10541g = new DoubleBuilder();
        }
        return this.f10541g;
    }

    public FloatBuilder e() {
        if (this.f10540f == null) {
            this.f10540f = new FloatBuilder();
        }
        return this.f10540f;
    }

    public IntBuilder f() {
        if (this.f10538d == null) {
            this.f10538d = new IntBuilder();
        }
        return this.f10538d;
    }

    public LongBuilder g() {
        if (this.f10539e == null) {
            this.f10539e = new LongBuilder();
        }
        return this.f10539e;
    }

    public ShortBuilder h() {
        if (this.f10537c == null) {
            this.f10537c = new ShortBuilder();
        }
        return this.f10537c;
    }
}
