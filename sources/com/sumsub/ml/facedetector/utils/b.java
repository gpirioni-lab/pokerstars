package com.sumsub.ml.facedetector.utils;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Size;
import com.sumsub.ml.facedetector.models.a;
import com.sumsub.ml.facedetector.models.c;
import com.sumsub.ml.facedetector.models.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b \u0010!JM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u000e\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0012J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bH\u0002J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002JY\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00042\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/sumsub/ml/facedetector/utils/b;", "", "Lcom/sumsub/ml/facedetector/models/f;", "options", "", "", "rawBoxes", "", "", "detectionScores", "Lcom/sumsub/ml/facedetector/models/a;", "anchors", "", "Lcom/sumsub/ml/facedetector/models/c;", "a", "(Lcom/sumsub/ml/facedetector/models/f;[[[FLjava/util/List;Ljava/util/List;)Ljava/util/List;", "", "i", "([[FILjava/util/List;Lcom/sumsub/ml/facedetector/models/f;)[F", "decodedBox", "detectionScore", "faces", "threshold", "Landroid/graphics/RectF;", "boundingBox1", "boundingBox2", "boundingBox", "maxNumberOfFaces", "Landroid/util/Size;", "imageSize", "rawScores", "(Landroid/util/Size;Lcom/sumsub/ml/facedetector/models/f;[[[F[[[FLjava/util/List;)Ljava/util/List;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    /* access modifiers changed from: private */
    public static final int b(c cVar, c cVar2) {
        return Float.compare(cVar2.c(), cVar.c());
    }

    @NotNull
    public final List<c> a(@NotNull Size size, @NotNull f fVar, @NotNull float[][][] fArr, @NotNull float[][][] fArr2, @NotNull List<a> list) {
        float[][][] fArr3 = fArr;
        float[][][] fArr4 = fArr2;
        boolean z10 = true;
        if (fArr4.length == 1 && fArr4[0].length == fVar.f() && fArr4[0][0].length == fVar.h()) {
            if (fArr3.length == 1 && fArr3[0].length == fVar.f() && fArr3[0][0].length == fVar.g()) {
                if (fVar.d() == 0 || fVar.d() < -1) {
                    z10 = false;
                }
                if (z10) {
                    ArrayList arrayList = new ArrayList(fVar.f());
                    int f10 = fVar.f();
                    for (int i10 = 0; i10 < f10; i10++) {
                        float f11 = Float.MIN_VALUE;
                        float f12 = fArr3[0][i10][0];
                        if (fVar.k() > 0.0d) {
                            if (((double) f12) < (-fVar.k())) {
                                f12 = -((float) fVar.k());
                            }
                            if (((double) f12) > fVar.k()) {
                                f12 = (float) fVar.k();
                            }
                            float exp = 1.0f / (((float) Math.exp(-((double) f12))) + 1.0f);
                            if (exp > Float.MIN_VALUE) {
                                f11 = exp;
                            }
                        }
                        arrayList.add(Float.valueOf(f11));
                    }
                    List<c> a10 = a(a(fVar, fArr4, (List<Float>) arrayList, list), fVar.b());
                    if (fVar.d() != -1) {
                        a10 = a(a10, fVar.d());
                    }
                    return a(a10, size);
                }
                throw new IllegalArgumentException("MaxNumberOfFaces must be greater than 0 or -1".toString());
            }
            throw new IllegalArgumentException("RawScores dimensions is not correct".toString());
        }
        throw new IllegalArgumentException("RawBoxes dimensions is not correct".toString());
    }

    private final List<c> a(f fVar, float[][][] fArr, List<Float> list, List<a> list2) {
        ArrayList arrayList = new ArrayList();
        int f10 = fVar.f();
        for (int i10 = 0; i10 < f10; i10++) {
            if (((double) list.get(i10).floatValue()) >= fVar.e()) {
                arrayList.add(a(a(fArr[0], i10, list2, fVar), list.get(i10).floatValue()));
            }
        }
        return arrayList;
    }

    private final float[] a(float[][] fArr, int i10, List<a> list, f fVar) {
        float[] fArr2 = new float[fVar.h()];
        float[] fArr3 = fArr[i10];
        float f10 = fArr3[0];
        float f11 = fArr3[1];
        float f12 = fArr3[2];
        float f13 = fArr3[3];
        float m10 = ((f10 / fVar.m()) * list.get(i10).b()) + list.get(i10).c();
        float n10 = ((f11 / fVar.n()) * list.get(i10).a()) + list.get(i10).d();
        float a10 = (f13 / fVar.a()) * list.get(i10).a();
        float f14 = (float) 2;
        float f15 = a10 / f14;
        float l10 = ((f12 / fVar.l()) * list.get(i10).b()) / f14;
        fArr2[0] = n10 - f15;
        fArr2[1] = m10 - l10;
        fArr2[2] = n10 + f15;
        fArr2[3] = m10 + l10;
        if (fVar.i() > 0) {
            int i11 = fVar.i();
            for (int i12 = 0; i12 < i11; i12++) {
                int c10 = fVar.c() + (fVar.j() * i12);
                float[] fArr4 = fArr[i10];
                float f16 = fArr4[c10];
                float f17 = fArr4[c10 + 1];
                fArr2[(fVar.j() * i12) + 4] = ((f16 / fVar.m()) * list.get(i10).b()) + list.get(i10).c();
                fArr2[(fVar.j() * i12) + 4 + 1] = ((f17 / fVar.n()) * list.get(i10).a()) + list.get(i10).d();
            }
        }
        return fArr2;
    }

    private final c a(float[] fArr, float f10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 4; i10 < fArr.length - 1; i10 += 2) {
            arrayList.add(new PointF(fArr[i10], fArr[i10 + 1]));
        }
        return new c(f10, new RectF(fArr[1], fArr[0], fArr[3], fArr[2]), arrayList);
    }

    private final List<c> a(List<c> list, float f10) {
        List<c> list2 = list;
        if (list.size() == 0) {
            return list2;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<c> arrayList3 = new ArrayList<>();
        v.y(list2, new xg.b());
        while (true) {
            if (!(!list.isEmpty())) {
                break;
            }
            int size = list.size();
            arrayList3.clear();
            arrayList2.clear();
            c cVar = list2.get(0);
            for (c next : list) {
                if (a(next.a(), cVar.a()) > f10) {
                    arrayList3.add(next);
                } else {
                    arrayList2.add(next);
                }
            }
            if (!arrayList3.isEmpty()) {
                float f11 = 0.0f;
                RectF rectF = new RectF();
                ArrayList arrayList4 = new ArrayList(cVar.b().size());
                int size2 = cVar.b().size();
                for (int i10 = 0; i10 < size2; i10++) {
                    arrayList4.add(new PointF());
                }
                for (c cVar2 : arrayList3) {
                    f11 += cVar2.c();
                    rectF.top += cVar2.a().top * cVar2.c();
                    rectF.bottom += cVar2.a().bottom * cVar2.c();
                    rectF.left += cVar2.a().left * cVar2.c();
                    rectF.right += cVar2.a().right * cVar2.c();
                    int size3 = arrayList4.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        ((PointF) arrayList4.get(i11)).x += cVar2.b().get(i11).x * cVar2.c();
                        ((PointF) arrayList4.get(i11)).y += cVar2.b().get(i11).y * cVar2.c();
                    }
                }
                rectF.top /= f11;
                rectF.bottom /= f11;
                rectF.left /= f11;
                rectF.right /= f11;
                int size4 = arrayList4.size();
                for (int i12 = 0; i12 < size4; i12++) {
                    ((PointF) arrayList4.get(i12)).x /= f11;
                    ((PointF) arrayList4.get(i12)).y /= f11;
                }
                cVar = new c(f11 / ((float) arrayList3.size()), rectF, arrayList4);
            }
            arrayList.add(cVar);
            if (size == arrayList2.size()) {
                break;
            }
            list.clear();
            list2.addAll(arrayList2);
        }
        return arrayList;
    }

    private final float a(RectF rectF, RectF rectF2) {
        float max = Math.max(rectF.left, rectF2.left);
        float max2 = Math.max(0.0f, Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top)) * Math.max(0.0f, Math.min(rectF.right, rectF2.right) - max);
        return max2 / ((a(rectF) + a(rectF2)) - max2);
    }

    private final float a(RectF rectF) {
        return (rectF.right - rectF.left) * (rectF.bottom - rectF.top);
    }

    private final List<c> a(List<c> list, int i10) {
        if (list.size() == 0) {
            return list;
        }
        v.y(list, new xg.a());
        return list.subList(0, Math.min(i10, list.size()));
    }

    /* access modifiers changed from: private */
    public static final int a(c cVar, c cVar2) {
        return Float.compare(cVar2.c(), cVar.c());
    }

    private final List<c> a(List<c> list, Size size) {
        float f10;
        float f11;
        if (size.getWidth() == size.getHeight()) {
            return list;
        }
        float f12 = 0.0f;
        float f13 = 1.0f;
        if (size.getWidth() < size.getHeight()) {
            f11 = (1.0f - (((float) size.getWidth()) / ((float) size.getHeight()))) / 2.0f;
            f13 = ((float) size.getHeight()) / ((float) size.getWidth());
            f10 = 1.0f;
        } else {
            f10 = ((float) size.getWidth()) / ((float) size.getHeight());
            f12 = (1.0f - (((float) size.getHeight()) / ((float) size.getWidth()))) / 2.0f;
            f11 = 0.0f;
        }
        for (c next : list) {
            next.a().left -= f11;
            next.a().left *= f13;
            next.a().right -= f11;
            next.a().right *= f13;
            next.a().top -= f12;
            next.a().top *= f10;
            next.a().bottom -= f12;
            next.a().bottom *= f10;
            int size2 = next.b().size();
            for (int i10 = 0; i10 < size2; i10++) {
                next.b().get(i10).x -= f11;
                next.b().get(i10).x *= f13;
                next.b().get(i10).y -= f12;
                next.b().get(i10).y *= f10;
            }
        }
        return list;
    }
}
