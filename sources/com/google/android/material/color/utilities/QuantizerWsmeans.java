package com.google.android.material.color.utilities;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public final class QuantizerWsmeans {
    private static final int MAX_ITERATIONS = 10;
    private static final double MIN_MOVEMENT_DISTANCE = 3.0d;

    private static final class Distance implements Comparable<Distance> {
        double distance = -1.0d;
        int index = -1;

        Distance() {
        }

        public int compareTo(Distance distance2) {
            return Double.valueOf(this.distance).compareTo(Double.valueOf(distance2.distance));
        }
    }

    private QuantizerWsmeans() {
    }

    public static Map<Integer, Integer> quantize(int[] iArr, int[] iArr2, int i10) {
        int[] iArr3;
        int i11;
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        Random random = new Random(272008);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr = new double[iArr4.length][];
        int[] iArr6 = new int[iArr4.length];
        PointProviderLab pointProviderLab = new PointProviderLab();
        int i12 = 0;
        for (int i13 : iArr4) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i13));
            if (num == null) {
                dArr[i12] = pointProviderLab.fromInt(i13);
                iArr6[i12] = i13;
                i12++;
                linkedHashMap.put(Integer.valueOf(i13), 1);
            } else {
                linkedHashMap.put(Integer.valueOf(i13), Integer.valueOf(num.intValue() + 1));
            }
        }
        int[] iArr7 = new int[i12];
        for (int i14 = 0; i14 < i12; i14++) {
            iArr7[i14] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr6[i14]))).intValue();
        }
        int min = Math.min(i10, i12);
        if (iArr5.length != 0) {
            min = Math.min(min, iArr5.length);
        }
        double[][] dArr2 = new double[min][];
        int i15 = 0;
        for (int i16 = 0; i16 < iArr5.length; i16++) {
            dArr2[i16] = pointProviderLab.fromInt(iArr5[i16]);
            i15++;
        }
        int i17 = min - i15;
        if (i17 > 0) {
            for (int i18 = 0; i18 < i17; i18++) {
            }
        }
        int[] iArr8 = new int[i12];
        for (int i19 = 0; i19 < i12; i19++) {
            iArr8[i19] = random.nextInt(min);
        }
        int[][] iArr9 = new int[min][];
        for (int i20 = 0; i20 < min; i20++) {
            iArr9[i20] = new int[min];
        }
        Distance[][] distanceArr = new Distance[min][];
        for (int i21 = 0; i21 < min; i21++) {
            distanceArr[i21] = new Distance[min];
            for (int i22 = 0; i22 < min; i22++) {
                distanceArr[i21][i22] = new Distance();
            }
        }
        int[] iArr10 = new int[min];
        int i23 = 0;
        while (true) {
            if (i23 >= 10) {
                iArr3 = iArr10;
                break;
            }
            int i24 = 0;
            while (i24 < min) {
                int i25 = i24 + 1;
                int i26 = i25;
                while (i26 < min) {
                    int[] iArr11 = iArr10;
                    double distance = pointProviderLab.distance(dArr2[i24], dArr2[i26]);
                    Distance distance2 = distanceArr[i26][i24];
                    distance2.distance = distance;
                    distance2.index = i24;
                    Distance distance3 = distanceArr[i24][i26];
                    distance3.distance = distance;
                    distance3.index = i26;
                    i26++;
                    iArr10 = iArr11;
                }
                int[] iArr12 = iArr10;
                Arrays.sort(distanceArr[i24]);
                for (int i27 = 0; i27 < min; i27++) {
                    iArr9[i24][i27] = distanceArr[i24][i27].index;
                }
                iArr10 = iArr12;
                i24 = i25;
            }
            int[] iArr13 = iArr10;
            int i28 = 0;
            int i29 = 0;
            while (i28 < i12) {
                double[] dArr3 = dArr[i28];
                int i30 = iArr8[i28];
                double distance4 = pointProviderLab.distance(dArr3, dArr2[i30]);
                int[][] iArr14 = iArr9;
                int[] iArr15 = iArr7;
                double d10 = distance4;
                int i31 = -1;
                int i32 = 0;
                while (i32 < min) {
                    Distance[][] distanceArr2 = distanceArr;
                    int i33 = i12;
                    if (distanceArr[i30][i32].distance < 4.0d * distance4) {
                        double distance5 = pointProviderLab.distance(dArr3, dArr2[i32]);
                        if (distance5 < d10) {
                            i31 = i32;
                            d10 = distance5;
                        }
                    }
                    i32++;
                    i12 = i33;
                    distanceArr = distanceArr2;
                }
                Distance[][] distanceArr3 = distanceArr;
                int i34 = i12;
                if (i31 != -1 && Math.abs(Math.sqrt(d10) - Math.sqrt(distance4)) > 3.0d) {
                    i29++;
                    iArr8[i28] = i31;
                }
                i28++;
                iArr9 = iArr14;
                iArr7 = iArr15;
                i12 = i34;
                distanceArr = distanceArr3;
            }
            int[] iArr16 = iArr7;
            int[][] iArr17 = iArr9;
            Distance[][] distanceArr4 = distanceArr;
            int i35 = i12;
            if (i29 == 0 && i23 != 0) {
                iArr3 = iArr13;
                break;
            }
            double[] dArr4 = new double[min];
            double[] dArr5 = new double[min];
            double[] dArr6 = new double[min];
            int[] iArr18 = iArr13;
            char c10 = 0;
            Arrays.fill(iArr18, 0);
            int i36 = 0;
            while (true) {
                i11 = i35;
                if (i36 >= i11) {
                    break;
                }
                int i37 = iArr8[i36];
                double[] dArr7 = dArr[i36];
                int i38 = iArr16[i36];
                iArr18[i37] = iArr18[i37] + i38;
                double d11 = (double) i38;
                dArr4[i37] = dArr4[i37] + (dArr7[c10] * d11);
                dArr5[i37] = dArr5[i37] + (dArr7[1] * d11);
                dArr6[i37] = dArr6[i37] + (dArr7[2] * d11);
                i36++;
                i23 = i23;
                i35 = i11;
                c10 = 0;
            }
            int i39 = i23;
            for (int i40 = 0; i40 < min; i40++) {
                int i41 = iArr18[i40];
                if (i41 == 0) {
                    dArr2[i40] = new double[]{0.0d, 0.0d, 0.0d};
                } else {
                    double d12 = (double) i41;
                    double d13 = dArr4[i40] / d12;
                    double d14 = dArr5[i40] / d12;
                    double d15 = dArr6[i40] / d12;
                    double[] dArr8 = dArr2[i40];
                    dArr8[0] = d13;
                    dArr8[1] = d14;
                    dArr8[2] = d15;
                }
            }
            iArr9 = iArr17;
            i23 = i39 + 1;
            iArr10 = iArr18;
            i12 = i11;
            iArr7 = iArr16;
            distanceArr = distanceArr4;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i42 = 0; i42 < min; i42++) {
            int i43 = iArr3[i42];
            if (i43 != 0) {
                int i44 = pointProviderLab.toInt(dArr2[i42]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(i44))) {
                    linkedHashMap2.put(Integer.valueOf(i44), Integer.valueOf(i43));
                }
            }
        }
        return linkedHashMap2;
    }
}
