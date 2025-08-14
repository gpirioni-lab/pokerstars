package com.appsflyer.internal;

import org.bouncycastle.asn1.cmc.BodyPartID;

public final class AFg1nSDK {
    static long[] AFInAppEventParameterName(int i10, int i11) {
        long[] jArr = new long[4];
        jArr[0] = (((long) i11) & BodyPartID.bodyIdMax) | ((((long) i10) & BodyPartID.bodyIdMax) << 32);
        for (int i12 = 1; i12 < 4; i12++) {
            long j10 = jArr[i12 - 1];
            jArr[i12] = ((j10 ^ (j10 >> 30)) * 1812433253) + ((long) i12);
        }
        return jArr;
    }
}
