package com.sumsub.ml.facedetector.models;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001\u0003B\u0001\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u001b\u0012\u0006\u0010'\u001a\u00020#\u0012\u0006\u0010)\u001a\u00020#¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u0017\u0010\u0017\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0003\u0010\fR\u0017\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u001a\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0019\u0010\fR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u0014\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u0011\u0010\u001dR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b \u0010\u001dR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u000e\u0010\u001dR\u0017\u0010'\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010)\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b(\u0010&¨\u0006-"}, d2 = {"Lcom/sumsub/ml/facedetector/models/b;", "", "", "a", "I", "k", "()I", "numLayers", "", "b", "D", "j", "()D", "minScale", "c", "i", "maxScale", "d", "f", "inputSizeHeight", "e", "g", "inputSizeWidth", "anchorOffsetX", "anchorOffsetY", "h", "interpolatedScaleAspectRatio", "", "Ljava/util/List;", "()Ljava/util/List;", "featureMapWidth", "featureMapHeight", "l", "strides", "aspectRatios", "", "m", "Z", "()Z", "isFixedAnchorSize", "n", "isReduceBoxesInLowestLayer", "<init>", "(IDDIIDDDLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZ)V", "o", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f32580o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f32581a;

    /* renamed from: b  reason: collision with root package name */
    private final double f32582b;

    /* renamed from: c  reason: collision with root package name */
    private final double f32583c;

    /* renamed from: d  reason: collision with root package name */
    private final int f32584d;

    /* renamed from: e  reason: collision with root package name */
    private final int f32585e;

    /* renamed from: f  reason: collision with root package name */
    private final double f32586f;

    /* renamed from: g  reason: collision with root package name */
    private final double f32587g;

    /* renamed from: h  reason: collision with root package name */
    private final double f32588h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final List<Integer> f32589i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final List<Integer> f32590j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final List<Integer> f32591k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final List<Double> f32592l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f32593m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f32594n;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lcom/sumsub/ml/facedetector/models/b$a;", "", "Lcom/sumsub/ml/facedetector/models/b;", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a() {
            ArrayList arrayList = r0;
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(8);
            arrayList2.add(16);
            arrayList2.add(16);
            arrayList2.add(16);
            ArrayList arrayList3 = r0;
            ArrayList arrayList4 = new ArrayList(1);
            arrayList4.add(Double.valueOf(1.0d));
            ArrayList arrayList5 = r1;
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = r1;
            ArrayList arrayList8 = new ArrayList();
            return new b(4, 0.1484375d, 0.75d, 128, 128, 0.5d, 0.5d, 1.0d, arrayList5, arrayList7, arrayList, arrayList3, true, false, (DefaultConstructorMarker) null);
        }
    }

    private b(int i10, double d10, double d11, int i11, int i12, double d12, double d13, double d14, List<Integer> list, List<Integer> list2, List<Integer> list3, List<Double> list4, boolean z10, boolean z11) {
        this.f32581a = i10;
        this.f32582b = d10;
        this.f32583c = d11;
        this.f32584d = i11;
        this.f32585e = i12;
        this.f32586f = d12;
        this.f32587g = d13;
        this.f32588h = d14;
        this.f32589i = list;
        this.f32590j = list2;
        this.f32591k = list3;
        this.f32592l = list4;
        this.f32593m = z10;
        this.f32594n = z11;
    }

    public /* synthetic */ b(int i10, double d10, double d11, int i11, int i12, double d12, double d13, double d14, List list, List list2, List list3, List list4, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, d10, d11, i11, i12, d12, d13, d14, list, list2, list3, list4, z10, z11);
    }

    public final double a() {
        return this.f32586f;
    }

    public final double b() {
        return this.f32587g;
    }

    @NotNull
    public final List<Double> c() {
        return this.f32592l;
    }

    @NotNull
    public final List<Integer> d() {
        return this.f32590j;
    }

    @NotNull
    public final List<Integer> e() {
        return this.f32589i;
    }

    public final int f() {
        return this.f32584d;
    }

    public final int g() {
        return this.f32585e;
    }

    public final double h() {
        return this.f32588h;
    }

    public final double i() {
        return this.f32583c;
    }

    public final double j() {
        return this.f32582b;
    }

    public final int k() {
        return this.f32581a;
    }

    @NotNull
    public final List<Integer> l() {
        return this.f32591k;
    }

    public final boolean m() {
        return this.f32593m;
    }

    public final boolean n() {
        return this.f32594n;
    }
}
