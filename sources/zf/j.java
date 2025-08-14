package zf;

import com.pokerstars.mf.b2;
import com.urbanairship.push.PushMessage;
import org.jetbrains.annotations.NotNull;

public final class j implements o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40965a = "spec";

    @NotNull
    public String getKey() {
        return this.f40965a;
    }

    public boolean staticTransformer() {
        return true;
    }

    @NotNull
    public String transform(@NotNull String str) {
        int hashCode = str.hashCode();
        if (hashCode != 107348) {
            if (hashCode != 108104) {
                if (hashCode == 3202466 && str.equals(PushMessage.PRIORITY_HIGH)) {
                    return String.valueOf(b2.r());
                }
                return str;
            } else if (!str.equals("mid")) {
                return str;
            } else {
                return String.valueOf(!b2.v());
            }
        } else if (!str.equals("low")) {
            return str;
        } else {
            return String.valueOf(b2.v());
        }
    }
}
