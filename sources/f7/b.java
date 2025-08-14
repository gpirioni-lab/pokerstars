package f7;

import android.text.TextUtils;
import r7.a;
import u7.c;

public enum b {
    CONSUMER,
    AGENT,
    SYSTEM,
    TIMEOUT;
    
    private static final String TAG = "CloseReason";

    public static b parse(int i10) {
        b bVar = SYSTEM;
        b[] values = values();
        return i10 < values.length ? values[i10] : bVar;
    }

    public static b parse(String str) {
        b bVar = SYSTEM;
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        try {
            return valueOf(str);
        } catch (Exception e10) {
            c.f17176a.e(TAG, a.ERR_00000057, "Failed to parse CloseReason from string: " + str, e10);
            for (b bVar2 : values()) {
                if (bVar2.name().equalsIgnoreCase(str)) {
                    return bVar2;
                }
            }
            return bVar;
        }
    }
}
