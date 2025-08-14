package com.sumsub.ml.facedetector.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001\u0003Bq\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u001b\u0012\u0006\u0010!\u001a\u00020\u001b\u0012\u0006\u0010#\u001a\u00020\u001b\u0012\u0006\u0010$\u001a\u00020\u001b\u0012\u0006\u0010%\u001a\u00020\u001b¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010!\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010#\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010$\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u0003\u0010\u001eR\u0017\u0010%\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\b\u0010\u001eR\u001a\u0010&\u001a\u00020\u00028\u0006XD¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006*"}, d2 = {"Lcom/sumsub/ml/facedetector/models/f;", "", "", "a", "I", "d", "()I", "maxNumberOfFaces", "b", "f", "numBoxes", "c", "h", "numCoordinates", "keypointCoordinateOffset", "", "e", "D", "k", "()D", "scoreClippingThreshold", "minScoreThreshold", "g", "i", "numKeyPoints", "j", "numValuesPerKeypoint", "", "F", "m", "()F", "xScale", "n", "yScale", "l", "widthScale", "heightScale", "iouThreshold", "numClasses", "<init>", "(IIIIDDIIFFFFF)V", "o", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f32605o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f32606a;

    /* renamed from: b  reason: collision with root package name */
    private final int f32607b;

    /* renamed from: c  reason: collision with root package name */
    private final int f32608c;

    /* renamed from: d  reason: collision with root package name */
    private final int f32609d;

    /* renamed from: e  reason: collision with root package name */
    private final double f32610e;

    /* renamed from: f  reason: collision with root package name */
    private final double f32611f;

    /* renamed from: g  reason: collision with root package name */
    private final int f32612g;

    /* renamed from: h  reason: collision with root package name */
    private final int f32613h;

    /* renamed from: i  reason: collision with root package name */
    private final float f32614i;

    /* renamed from: j  reason: collision with root package name */
    private final float f32615j;

    /* renamed from: k  reason: collision with root package name */
    private final float f32616k;

    /* renamed from: l  reason: collision with root package name */
    private final float f32617l;

    /* renamed from: m  reason: collision with root package name */
    private final float f32618m;

    /* renamed from: n  reason: collision with root package name */
    private final int f32619n;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/sumsub/ml/facedetector/models/f$a;", "", "", "minScoreThreshold", "", "maxNumberOfFaces", "Lcom/sumsub/ml/facedetector/models/f;", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a(double d10, int i10) {
            return new f(i10, 896, 16, 4, 100.0d, d10, 6, 2, 128.0f, 128.0f, 128.0f, 128.0f, 0.3f, (DefaultConstructorMarker) null);
        }
    }

    private f(int i10, int i11, int i12, int i13, double d10, double d11, int i14, int i15, float f10, float f11, float f12, float f13, float f14) {
        this.f32606a = i10;
        this.f32607b = i11;
        this.f32608c = i12;
        this.f32609d = i13;
        this.f32610e = d10;
        this.f32611f = d11;
        this.f32612g = i14;
        this.f32613h = i15;
        this.f32614i = f10;
        this.f32615j = f11;
        this.f32616k = f12;
        this.f32617l = f13;
        this.f32618m = f14;
        this.f32619n = 1;
    }

    public /* synthetic */ f(int i10, int i11, int i12, int i13, double d10, double d11, int i14, int i15, float f10, float f11, float f12, float f13, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, i13, d10, d11, i14, i15, f10, f11, f12, f13, f14);
    }

    public final float a() {
        return this.f32617l;
    }

    public final float b() {
        return this.f32618m;
    }

    public final int c() {
        return this.f32609d;
    }

    public final int d() {
        return this.f32606a;
    }

    public final double e() {
        return this.f32611f;
    }

    public final int f() {
        return this.f32607b;
    }

    public final int g() {
        return this.f32619n;
    }

    public final int h() {
        return this.f32608c;
    }

    public final int i() {
        return this.f32612g;
    }

    public final int j() {
        return this.f32613h;
    }

    public final double k() {
        return this.f32610e;
    }

    public final float l() {
        return this.f32616k;
    }

    public final float m() {
        return this.f32614i;
    }

    public final float n() {
        return this.f32615j;
    }
}
