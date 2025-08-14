package ug;

import androidx.annotation.NonNull;
import java.util.EnumSet;
import java.util.Iterator;

public enum a {
    Web("web"),
    Mobile("mob"),
    Desktop("pc"),
    ServerSideApp("srv"),
    General(com.sumsub.sentry.a.f32726h),
    ConnectedTV("tv"),
    GameConsole("cnsl"),
    InternetOfThings("iot");
    
    private final String value;

    private a(String str) {
        this.value = str;
    }

    @NonNull
    public static a getByValue(@NonNull String str) {
        Iterator<E> it = EnumSet.allOf(a.class).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.toString().equals(str)) {
                return aVar;
            }
        }
        return Mobile;
    }

    @NonNull
    public String getValue() {
        return this.value;
    }
}
