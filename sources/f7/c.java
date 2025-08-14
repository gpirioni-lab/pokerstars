package f7;

import android.text.TextUtils;

public enum c {
    CLOSE,
    LOCKED,
    OPEN,
    PENDING,
    QUEUED,
    OFFLINE;

    public static c parse(int i10) {
        c[] values = values();
        return values.length > i10 ? values[i10] : CLOSE;
    }

    public static c parse(String str) {
        if (TextUtils.isEmpty(str)) {
            return CLOSE;
        }
        c[] values = values();
        c cVar = CLOSE;
        for (c cVar2 : values) {
            if (cVar2.name().equals(str)) {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    public static c parse(f fVar) {
        if (fVar == null) {
            return CLOSE;
        }
        return parse(fVar.name());
    }
}
