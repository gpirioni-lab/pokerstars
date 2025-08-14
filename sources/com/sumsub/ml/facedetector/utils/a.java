package com.sumsub.ml.facedetector.utils;

import com.sumsub.ml.facedetector.models.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000f"}, d2 = {"Lcom/sumsub/ml/facedetector/utils/a;", "", "", "minScale", "maxScale", "", "strideIndex", "numStrides", "a", "Lcom/sumsub/ml/facedetector/models/b;", "options", "", "Lcom/sumsub/ml/facedetector/models/a;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f32621a = new a();

    private a() {
    }

    private final double a(double d10, double d11, int i10, int i11) {
        return i11 == 1 ? (d10 + d11) * 0.5d : d10 + ((((d11 - d10) * 1.0d) * ((double) i10)) / ((double) (((float) i11) - 1.0f)));
    }

    @NotNull
    public final List<com.sumsub.ml.facedetector.models.a> a(@NotNull b bVar) {
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        ArrayList arrayList;
        int i12;
        ArrayList arrayList2;
        double d10;
        double d11;
        boolean z12 = true;
        if (bVar.k() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int k10 = bVar.k();
            List<Integer> l10 = bVar.l();
            Objects.requireNonNull(l10);
            if (k10 == l10.size()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                ArrayList arrayList3 = new ArrayList();
                int i13 = 0;
                while (i13 < bVar.k()) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i14 = i13;
                    while (true) {
                        double d12 = 1.0d;
                        if (i14 >= bVar.l().size() || bVar.l().get(i14).intValue() != bVar.l().get(i13).intValue()) {
                            int size = arrayList6.size();
                        } else {
                            double a10 = a(bVar.j(), bVar.i(), i14, bVar.l().size());
                            if (i14 != 0 || !bVar.n()) {
                                int size2 = bVar.c().size();
                                for (int i15 = 0; i15 < size2; i15++) {
                                    arrayList6.add(bVar.c().get(i15));
                                    arrayList7.add(Double.valueOf(a10));
                                }
                                if (bVar.h() > 0.0d) {
                                    if (i14 != bVar.l().size() - (z12 ? 1 : 0)) {
                                        d12 = a(bVar.j(), bVar.i(), i14, bVar.l().size());
                                    }
                                    arrayList7.add(Double.valueOf(Math.sqrt(a10 * d12)));
                                    arrayList6.add(Double.valueOf(bVar.h()));
                                }
                            } else {
                                arrayList6.add(Double.valueOf(1.0d));
                                arrayList6.add(Double.valueOf(2.0d));
                                arrayList6.add(Double.valueOf(0.5d));
                                arrayList7.add(Double.valueOf(0.1d));
                                arrayList7.add(Double.valueOf(a10));
                                arrayList7.add(Double.valueOf(a10));
                            }
                            i14++;
                        }
                    }
                    int size3 = arrayList6.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        double sqrt = Math.sqrt(((Number) arrayList6.get(i16)).doubleValue());
                        arrayList4.add(Double.valueOf(((Number) arrayList7.get(i16)).doubleValue() / sqrt));
                        arrayList5.add(Double.valueOf(((Number) arrayList7.get(i16)).doubleValue() * sqrt));
                    }
                    if (bVar.d().isEmpty() ^ z12) {
                        i10 = bVar.d().get(i13).intValue();
                        i11 = bVar.e().get(i13).intValue();
                    } else {
                        double intValue = (double) bVar.l().get(i13).intValue();
                        i10 = (int) Math.ceil((((double) bVar.f()) * 1.0d) / intValue);
                        i11 = (int) Math.ceil((((double) bVar.g()) * 1.0d) / intValue);
                    }
                    int i17 = 0;
                    while (i17 < i10) {
                        for (int i18 = 0; i18 < i11; i18++) {
                            int size4 = arrayList4.size();
                            int i19 = 0;
                            while (i19 < size4) {
                                double a11 = ((((double) i18) + bVar.a()) * 1.0d) / ((double) i11);
                                double b10 = ((((double) i17) + bVar.b()) * 1.0d) / ((double) i10);
                                if (bVar.m()) {
                                    i12 = i11;
                                    arrayList2 = arrayList4;
                                    arrayList = arrayList5;
                                    d11 = 1.0d;
                                    d10 = 1.0d;
                                } else {
                                    d11 = ((Number) arrayList5.get(i19)).doubleValue();
                                    arrayList = arrayList5;
                                    i12 = i11;
                                    arrayList2 = arrayList4;
                                    d10 = ((Number) arrayList4.get(i19)).doubleValue();
                                }
                                arrayList3.add(new com.sumsub.ml.facedetector.models.a((float) a11, (float) b10, (float) d11, (float) d10));
                                i19++;
                                arrayList4 = arrayList2;
                                i11 = i12;
                                arrayList5 = arrayList;
                            }
                            int i20 = i11;
                            ArrayList arrayList8 = arrayList4;
                            ArrayList arrayList9 = arrayList5;
                        }
                        int i21 = i11;
                        ArrayList arrayList10 = arrayList4;
                        ArrayList arrayList11 = arrayList5;
                        i17++;
                        z12 = true;
                    }
                    i13 = i14;
                }
                return arrayList3;
            }
            throw new IllegalArgumentException("Strides size must equal to NumLayers".toString());
        }
        throw new IllegalArgumentException(("NumLayers must be greater than 0, numLayers: " + bVar.k()).toString());
    }
}
