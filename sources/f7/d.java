package f7;

import android.text.TextUtils;

public enum d {
    FILLED,
    PARTIALLY_FILLED,
    SKIPPED,
    EMPTY;

    public static d get(String str) {
        if (TextUtils.isEmpty(str)) {
            return EMPTY;
        }
        return valueOf(str);
    }

    public String getValue() {
        return name();
    }
}
