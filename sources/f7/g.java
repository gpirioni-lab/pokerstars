package f7;

import android.text.TextUtils;
import r7.a;
import u7.c;

public enum g {
    MAIN,
    POST_SURVEY,
    AGENT,
    OTHER;
    
    private static final String TAG = "DialogType";

    public static g parse(int i10) {
        g gVar = MAIN;
        g[] values = values();
        return i10 < values.length ? values[i10] : gVar;
    }

    public static g parse(String str) {
        g gVar = MAIN;
        if (TextUtils.isEmpty(str)) {
            return gVar;
        }
        try {
            return valueOf(str);
        } catch (Exception e10) {
            c.f17176a.e(TAG, a.ERR_00000060, "Failed to parse DialogType from string: " + str, e10);
            for (g gVar2 : values()) {
                if (gVar2.name().equalsIgnoreCase(str)) {
                    return gVar2;
                }
            }
            return gVar;
        }
    }
}
