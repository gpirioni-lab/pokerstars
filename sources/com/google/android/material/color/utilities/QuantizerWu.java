package com.google.android.material.color.utilities;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class QuantizerWu implements Quantizer {
    private static final int INDEX_BITS = 5;
    private static final int INDEX_COUNT = 33;
    private static final int TOTAL_SIZE = 35937;
    Box[] cubes;
    double[] moments;
    int[] momentsB;
    int[] momentsG;
    int[] momentsR;
    int[] weights;

    /* renamed from: com.google.android.material.color.utilities.QuantizerWu$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.google.android.material.color.utilities.QuantizerWu$Direction[] r0 = com.google.android.material.color.utilities.QuantizerWu.Direction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction = r0
                com.google.android.material.color.utilities.QuantizerWu$Direction r1 = com.google.android.material.color.utilities.QuantizerWu.Direction.RED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.material.color.utilities.QuantizerWu$Direction r1 = com.google.android.material.color.utilities.QuantizerWu.Direction.GREEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.material.color.utilities.QuantizerWu$Direction r1 = com.google.android.material.color.utilities.QuantizerWu.Direction.BLUE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.utilities.QuantizerWu.AnonymousClass1.<clinit>():void");
        }
    }

    private static final class CreateBoxesResult {
        int resultCount;

        CreateBoxesResult(int i10, int i11) {
            this.resultCount = i11;
        }
    }

    private enum Direction {
        RED,
        GREEN,
        BLUE
    }

    private static final class MaximizeResult {
        int cutLocation;
        double maximum;

        MaximizeResult(int i10, double d10) {
            this.cutLocation = i10;
            this.maximum = d10;
        }
    }

    static int bottom(Box box, Direction direction, int[] iArr) {
        int i10;
        int i11;
        int i12 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[direction.ordinal()];
        if (i12 == 1) {
            i10 = (-iArr[getIndex(box.f17442r0, box.f17441g1, box.f17439b1)]) + iArr[getIndex(box.f17442r0, box.f17441g1, box.f17438b0)] + iArr[getIndex(box.f17442r0, box.f17440g0, box.f17439b1)];
            i11 = iArr[getIndex(box.f17442r0, box.f17440g0, box.f17438b0)];
        } else if (i12 == 2) {
            i10 = (-iArr[getIndex(box.f17443r1, box.f17440g0, box.f17439b1)]) + iArr[getIndex(box.f17443r1, box.f17440g0, box.f17438b0)] + iArr[getIndex(box.f17442r0, box.f17440g0, box.f17439b1)];
            i11 = iArr[getIndex(box.f17442r0, box.f17440g0, box.f17438b0)];
        } else if (i12 == 3) {
            i10 = (-iArr[getIndex(box.f17443r1, box.f17441g1, box.f17438b0)]) + iArr[getIndex(box.f17443r1, box.f17440g0, box.f17438b0)] + iArr[getIndex(box.f17442r0, box.f17441g1, box.f17438b0)];
            i11 = iArr[getIndex(box.f17442r0, box.f17440g0, box.f17438b0)];
        } else {
            throw new IllegalArgumentException("unexpected direction " + direction);
        }
        return i10 - i11;
    }

    static int getIndex(int i10, int i11, int i12) {
        return (i10 << 10) + (i10 << 6) + i10 + (i11 << 5) + i11 + i12;
    }

    static int top(Box box, Direction direction, int i10, int[] iArr) {
        int i11;
        int i12;
        int i13 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[direction.ordinal()];
        if (i13 == 1) {
            i11 = (iArr[getIndex(i10, box.f17441g1, box.f17439b1)] - iArr[getIndex(i10, box.f17441g1, box.f17438b0)]) - iArr[getIndex(i10, box.f17440g0, box.f17439b1)];
            i12 = iArr[getIndex(i10, box.f17440g0, box.f17438b0)];
        } else if (i13 == 2) {
            i11 = (iArr[getIndex(box.f17443r1, i10, box.f17439b1)] - iArr[getIndex(box.f17443r1, i10, box.f17438b0)]) - iArr[getIndex(box.f17442r0, i10, box.f17439b1)];
            i12 = iArr[getIndex(box.f17442r0, i10, box.f17438b0)];
        } else if (i13 == 3) {
            i11 = (iArr[getIndex(box.f17443r1, box.f17441g1, i10)] - iArr[getIndex(box.f17443r1, box.f17440g0, i10)]) - iArr[getIndex(box.f17442r0, box.f17441g1, i10)];
            i12 = iArr[getIndex(box.f17442r0, box.f17440g0, i10)];
        } else {
            throw new IllegalArgumentException("unexpected direction " + direction);
        }
        return i11 + i12;
    }

    static int volume(Box box, int[] iArr) {
        return ((((((iArr[getIndex(box.f17443r1, box.f17441g1, box.f17439b1)] - iArr[getIndex(box.f17443r1, box.f17441g1, box.f17438b0)]) - iArr[getIndex(box.f17443r1, box.f17440g0, box.f17439b1)]) + iArr[getIndex(box.f17443r1, box.f17440g0, box.f17438b0)]) - iArr[getIndex(box.f17442r0, box.f17441g1, box.f17439b1)]) + iArr[getIndex(box.f17442r0, box.f17441g1, box.f17438b0)]) + iArr[getIndex(box.f17442r0, box.f17440g0, box.f17439b1)]) - iArr[getIndex(box.f17442r0, box.f17440g0, box.f17438b0)];
    }

    /* access modifiers changed from: package-private */
    public void constructHistogram(Map<Integer, Integer> map) {
        this.weights = new int[TOTAL_SIZE];
        this.momentsR = new int[TOTAL_SIZE];
        this.momentsG = new int[TOTAL_SIZE];
        this.momentsB = new int[TOTAL_SIZE];
        this.moments = new double[TOTAL_SIZE];
        for (Map.Entry next : map.entrySet()) {
            int intValue = ((Integer) next.getKey()).intValue();
            int intValue2 = ((Integer) next.getValue()).intValue();
            int redFromArgb = ColorUtils.redFromArgb(intValue);
            int greenFromArgb = ColorUtils.greenFromArgb(intValue);
            int blueFromArgb = ColorUtils.blueFromArgb(intValue);
            int index = getIndex((redFromArgb >> 3) + 1, (greenFromArgb >> 3) + 1, (blueFromArgb >> 3) + 1);
            int[] iArr = this.weights;
            iArr[index] = iArr[index] + intValue2;
            int[] iArr2 = this.momentsR;
            iArr2[index] = iArr2[index] + (redFromArgb * intValue2);
            int[] iArr3 = this.momentsG;
            iArr3[index] = iArr3[index] + (greenFromArgb * intValue2);
            int[] iArr4 = this.momentsB;
            iArr4[index] = iArr4[index] + (blueFromArgb * intValue2);
            double[] dArr = this.moments;
            dArr[index] = dArr[index] + ((double) (intValue2 * ((redFromArgb * redFromArgb) + (greenFromArgb * greenFromArgb) + (blueFromArgb * blueFromArgb))));
        }
    }

    /* access modifiers changed from: package-private */
    public CreateBoxesResult createBoxes(int i10) {
        int i11;
        double d10;
        double d11;
        this.cubes = new Box[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            this.cubes[i12] = new Box((AnonymousClass1) null);
        }
        double[] dArr = new double[i10];
        Box box = this.cubes[0];
        box.f17443r1 = 32;
        box.f17441g1 = 32;
        box.f17439b1 = 32;
        int i13 = 1;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                i11 = i10;
                break;
            }
            Box[] boxArr = this.cubes;
            if (cut(boxArr[i14], boxArr[i13]).booleanValue()) {
                Box box2 = this.cubes[i14];
                if (box2.vol > 1) {
                    d10 = variance(box2);
                } else {
                    d10 = 0.0d;
                }
                dArr[i14] = d10;
                Box box3 = this.cubes[i13];
                if (box3.vol > 1) {
                    d11 = variance(box3);
                } else {
                    d11 = 0.0d;
                }
                dArr[i13] = d11;
            } else {
                dArr[i14] = 0.0d;
                i13--;
            }
            double d12 = dArr[0];
            int i15 = 0;
            for (int i16 = 1; i16 <= i13; i16++) {
                double d13 = dArr[i16];
                if (d13 > d12) {
                    i15 = i16;
                    d12 = d13;
                }
            }
            if (d12 <= 0.0d) {
                i11 = i13 + 1;
                break;
            }
            i13++;
            i14 = i15;
        }
        return new CreateBoxesResult(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void createMoments() {
        int i10 = 1;
        while (true) {
            int i11 = 33;
            if (i10 < 33) {
                int[] iArr = new int[33];
                int[] iArr2 = new int[33];
                int[] iArr3 = new int[33];
                int[] iArr4 = new int[33];
                double[] dArr = new double[33];
                int i12 = 1;
                while (i12 < i11) {
                    double d10 = 0.0d;
                    int i13 = 0;
                    int i14 = 1;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    while (i14 < i11) {
                        int index = getIndex(i10, i12, i14);
                        i13 += this.weights[index];
                        i15 += this.momentsR[index];
                        i16 += this.momentsG[index];
                        i17 += this.momentsB[index];
                        double d11 = d10 + this.moments[index];
                        iArr[i14] = iArr[i14] + i13;
                        iArr2[i14] = iArr2[i14] + i15;
                        iArr3[i14] = iArr3[i14] + i16;
                        iArr4[i14] = iArr4[i14] + i17;
                        dArr[i14] = dArr[i14] + d11;
                        int index2 = getIndex(i10 - 1, i12, i14);
                        double d12 = d11;
                        int[] iArr5 = this.weights;
                        iArr5[index] = iArr5[index2] + iArr[i14];
                        int[] iArr6 = this.momentsR;
                        iArr6[index] = iArr6[index2] + iArr2[i14];
                        int[] iArr7 = this.momentsG;
                        iArr7[index] = iArr7[index2] + iArr3[i14];
                        int[] iArr8 = this.momentsB;
                        iArr8[index] = iArr8[index2] + iArr4[i14];
                        double[] dArr2 = this.moments;
                        dArr2[index] = dArr2[index2] + dArr[i14];
                        i14++;
                        d10 = d12;
                        i11 = 33;
                    }
                    i12++;
                    i11 = 33;
                }
                i10++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public List<Integer> createResult(int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            Box box = this.cubes[i11];
            int volume = volume(box, this.weights);
            if (volume > 0) {
                int volume2 = volume(box, this.momentsG) / volume;
                arrayList.add(Integer.valueOf(((volume(box, this.momentsB) / volume) & 255) | -16777216 | (((volume(box, this.momentsR) / volume) & 255) << 16) | ((volume2 & 255) << 8)));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public Boolean cut(Box box, Box box2) {
        Box box3 = box;
        Box box4 = box2;
        int volume = volume(box3, this.momentsR);
        int volume2 = volume(box3, this.momentsG);
        int volume3 = volume(box3, this.momentsB);
        int volume4 = volume(box3, this.weights);
        Direction direction = Direction.RED;
        Box box5 = box;
        int i10 = volume;
        int i11 = volume2;
        int i12 = volume3;
        MaximizeResult maximize = maximize(box5, direction, box3.f17442r0 + 1, box3.f17443r1, i10, i11, i12, volume4);
        Direction direction2 = Direction.GREEN;
        MaximizeResult maximizeResult = maximize;
        MaximizeResult maximize2 = maximize(box5, direction2, box3.f17440g0 + 1, box3.f17441g1, i10, i11, i12, volume4);
        Direction direction3 = Direction.BLUE;
        MaximizeResult maximizeResult2 = maximize2;
        MaximizeResult maximize3 = maximize(box5, direction3, box3.f17438b0 + 1, box3.f17439b1, i10, i11, i12, volume4);
        MaximizeResult maximizeResult3 = maximizeResult;
        double d10 = maximizeResult3.maximum;
        double d11 = maximizeResult2.maximum;
        double d12 = maximize3.maximum;
        if (d10 < d11 || d10 < d12) {
            if (d11 < d10 || d11 < d12) {
                direction = direction3;
            } else {
                direction = direction2;
            }
        } else if (maximizeResult3.cutLocation < 0) {
            return Boolean.FALSE;
        }
        box4.f17443r1 = box3.f17443r1;
        box4.f17441g1 = box3.f17441g1;
        box4.f17439b1 = box3.f17439b1;
        int i13 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction[direction.ordinal()];
        if (i13 == 1) {
            int i14 = maximizeResult3.cutLocation;
            box3.f17443r1 = i14;
            box4.f17442r0 = i14;
            box4.f17440g0 = box3.f17440g0;
            box4.f17438b0 = box3.f17438b0;
        } else if (i13 == 2) {
            int i15 = maximizeResult2.cutLocation;
            box3.f17441g1 = i15;
            box4.f17442r0 = box3.f17442r0;
            box4.f17440g0 = i15;
            box4.f17438b0 = box3.f17438b0;
        } else if (i13 == 3) {
            int i16 = maximize3.cutLocation;
            box3.f17439b1 = i16;
            box4.f17442r0 = box3.f17442r0;
            box4.f17440g0 = box3.f17440g0;
            box4.f17438b0 = i16;
        }
        box3.vol = (box3.f17443r1 - box3.f17442r0) * (box3.f17441g1 - box3.f17440g0) * (box3.f17439b1 - box3.f17438b0);
        box4.vol = (box4.f17443r1 - box4.f17442r0) * (box4.f17441g1 - box4.f17440g0) * (box4.f17439b1 - box4.f17438b0);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: package-private */
    public MaximizeResult maximize(Box box, Direction direction, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        QuantizerWu quantizerWu = this;
        Box box2 = box;
        Direction direction2 = direction;
        int bottom = bottom(box2, direction2, quantizerWu.momentsR);
        int bottom2 = bottom(box2, direction2, quantizerWu.momentsG);
        int bottom3 = bottom(box2, direction2, quantizerWu.momentsB);
        int bottom4 = bottom(box2, direction2, quantizerWu.weights);
        int i17 = i11;
        double d10 = 0.0d;
        int i18 = -1;
        int i19 = i10;
        while (i19 < i17) {
            int pVar = top(box2, direction2, i19, quantizerWu.momentsR) + bottom;
            int pVar2 = top(box2, direction2, i19, quantizerWu.momentsG) + bottom2;
            int pVar3 = top(box2, direction2, i19, quantizerWu.momentsB) + bottom3;
            int pVar4 = top(box2, direction2, i19, quantizerWu.weights) + bottom4;
            if (pVar4 == 0) {
                i16 = bottom;
            } else {
                i16 = bottom;
                double d11 = ((double) (((pVar * pVar) + (pVar2 * pVar2)) + (pVar3 * pVar3))) / ((double) pVar4);
                int i20 = i12 - pVar;
                int i21 = i13 - pVar2;
                int i22 = i14 - pVar3;
                int i23 = i15 - pVar4;
                if (i23 != 0) {
                    double d12 = d11 + (((double) (((i20 * i20) + (i21 * i21)) + (i22 * i22))) / ((double) i23));
                    if (d12 > d10) {
                        d10 = d12;
                        i18 = i19;
                    }
                }
            }
            i19++;
            quantizerWu = this;
            box2 = box;
            direction2 = direction;
            bottom = i16;
        }
        return new MaximizeResult(i18, d10);
    }

    public QuantizerResult quantize(int[] iArr, int i10) {
        constructHistogram(new QuantizerMap().quantize(iArr, i10).colorToCount);
        createMoments();
        List<Integer> createResult = createResult(createBoxes(i10).resultCount);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Integer intValue : createResult) {
            linkedHashMap.put(Integer.valueOf(intValue.intValue()), 0);
        }
        return new QuantizerResult(linkedHashMap);
    }

    /* access modifiers changed from: package-private */
    public double variance(Box box) {
        int volume = volume(box, this.momentsR);
        int volume2 = volume(box, this.momentsG);
        int volume3 = volume(box, this.momentsB);
        return (((((((this.moments[getIndex(box.f17443r1, box.f17441g1, box.f17439b1)] - this.moments[getIndex(box.f17443r1, box.f17441g1, box.f17438b0)]) - this.moments[getIndex(box.f17443r1, box.f17440g0, box.f17439b1)]) + this.moments[getIndex(box.f17443r1, box.f17440g0, box.f17438b0)]) - this.moments[getIndex(box.f17442r0, box.f17441g1, box.f17439b1)]) + this.moments[getIndex(box.f17442r0, box.f17441g1, box.f17438b0)]) + this.moments[getIndex(box.f17442r0, box.f17440g0, box.f17439b1)]) - this.moments[getIndex(box.f17442r0, box.f17440g0, box.f17438b0)]) - (((double) (((volume * volume) + (volume2 * volume2)) + (volume3 * volume3))) / ((double) volume(box, this.weights)));
    }

    private static final class Box {

        /* renamed from: b0  reason: collision with root package name */
        int f17438b0;

        /* renamed from: b1  reason: collision with root package name */
        int f17439b1;

        /* renamed from: g0  reason: collision with root package name */
        int f17440g0;

        /* renamed from: g1  reason: collision with root package name */
        int f17441g1;

        /* renamed from: r0  reason: collision with root package name */
        int f17442r0;

        /* renamed from: r1  reason: collision with root package name */
        int f17443r1;
        int vol;

        private Box() {
            this.f17442r0 = 0;
            this.f17443r1 = 0;
            this.f17440g0 = 0;
            this.f17441g1 = 0;
            this.f17438b0 = 0;
            this.f17439b1 = 0;
            this.vol = 0;
        }

        /* synthetic */ Box(AnonymousClass1 r12) {
            this();
        }
    }
}
