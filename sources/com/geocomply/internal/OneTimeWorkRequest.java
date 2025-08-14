package com.geocomply.internal;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.Data;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class OneTimeWorkRequest {
    public static int CancelReason;
    public static int getCode;
    public static final Object values = new Object();

    public final class Builder extends CreateCarbonGeoPackageWorker {
        public final Data BuildConfig(@NonNull List<Data> list) {
            Data.Builder builder = new Data.Builder();
            HashMap hashMap = new HashMap();
            for (Data next : list) {
                if (next != null) {
                    hashMap.putAll(next.getKeyValueMap());
                }
            }
            builder.putAll((Map<String, Object>) hashMap);
            return builder.build();
        }
    }

    public static char[] CancelReason(long j10, char[] cArr, int i10) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i11 = 0;
        int i12 = 4;
        for (int i13 = 0; i13 < cArr.length; i13++) {
            if ((((j10 >>> i13) & 1) != ((long) i10) || i11 >= 4) && i12 < length) {
                cArr2[i12] = cArr[i13];
                i12++;
            } else {
                cArr2[i11] = cArr[i13];
                i11++;
            }
        }
        return cArr2;
    }
}
