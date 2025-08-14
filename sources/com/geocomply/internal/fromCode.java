package com.geocomply.internal;

import android.text.AndroidCharacter;
import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

public final class fromCode {
    private static int[] BuildConfig = {1816588268, -1404385013, -1499553478, 1381663482, 2114007463, -1911819573, 655168522, -998437174, 1389834524, 2085282418, 319635974, 1412969648, 574344367, -157754270, -816199526, -2038849117, -1013722773, 624744029};
    private static int getCode = 0;
    private static int put = 1;
    private String CancelReason;
    private String valueOf;
    private String values;

    public fromCode(String str, String str2, String str3) {
        this.CancelReason = str;
        this.values = str2;
        this.valueOf = str3;
    }

    private static void values(int[] iArr, int i10, Object[] objArr) {
        String str;
        synchronized (startWorkContinuation.BuildConfig) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr.length << 1)];
            int[] iArr2 = (int[]) BuildConfig.clone();
            startWorkContinuation.getCode = 0;
            while (true) {
                int i11 = startWorkContinuation.getCode;
                if (i11 < iArr.length) {
                    int i12 = iArr[i11];
                    char c10 = (char) (i12 >> 16);
                    cArr[0] = c10;
                    char c11 = (char) i12;
                    cArr[1] = c11;
                    char c12 = (char) (iArr[i11 + 1] >> 16);
                    cArr[2] = c12;
                    char c13 = (char) iArr[i11 + 1];
                    cArr[3] = c13;
                    startWorkContinuation.CancelReason = (c10 << 16) + c11;
                    startWorkContinuation.valueOf = (c12 << 16) + c13;
                    startWorkContinuation.getCode(iArr2);
                    for (int i13 = 0; i13 < 16; i13++) {
                        int i14 = startWorkContinuation.CancelReason ^ iArr2[i13];
                        startWorkContinuation.CancelReason = i14;
                        startWorkContinuation.valueOf = startWorkContinuation.values(i14) ^ startWorkContinuation.valueOf;
                        int i15 = startWorkContinuation.CancelReason;
                        startWorkContinuation.CancelReason = startWorkContinuation.valueOf;
                        startWorkContinuation.valueOf = i15;
                    }
                    int i16 = startWorkContinuation.CancelReason;
                    startWorkContinuation.CancelReason = startWorkContinuation.valueOf;
                    startWorkContinuation.valueOf = i16;
                    startWorkContinuation.valueOf = i16 ^ iArr2[16];
                    startWorkContinuation.CancelReason ^= iArr2[17];
                    int i17 = startWorkContinuation.getCode;
                    int i18 = startWorkContinuation.CancelReason;
                    cArr[0] = (char) (i18 >>> 16);
                    cArr[1] = (char) i18;
                    int i19 = startWorkContinuation.valueOf;
                    cArr[2] = (char) (i19 >>> 16);
                    cArr[3] = (char) i19;
                    startWorkContinuation.getCode(iArr2);
                    int i20 = startWorkContinuation.getCode;
                    cArr2[i20 << 1] = cArr[0];
                    cArr2[(i20 << 1) + 1] = cArr[1];
                    cArr2[(i20 << 1) + 2] = cArr[2];
                    cArr2[(i20 << 1) + 3] = cArr[3];
                    startWorkContinuation.getCode = i20 + 2;
                } else {
                    str = new String(cArr2, 0, i10);
                }
            }
        }
        objArr[0] = str;
    }

    public final String valueOf() throws JSONException {
        char c10;
        JSONObject jSONObject = new JSONObject();
        Object[] objArr = new Object[1];
        values(new int[]{1685307877, 73001432, 1270231542, -1286796412, -1227747305, -922227549}, 11 - View.getDefaultSize(0, 0), objArr);
        jSONObject.put(((String) objArr[0]).intern(), this.CancelReason);
        jSONObject.put("deviceUuid", this.values);
        Object[] objArr2 = new Object[1];
        values(new int[]{-1581509942, 1495507182, 1935412792, 636082202}, '5' - AndroidCharacter.getMirror('0'), objArr2);
        jSONObject.put(((String) objArr2[0]).intern(), this.valueOf);
        String jSONObject2 = jSONObject.toString();
        int i10 = put + 93;
        getCode = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 24;
        } else {
            c10 = 4;
        }
        if (c10 == 4) {
            return jSONObject2;
        }
        throw null;
    }
}
