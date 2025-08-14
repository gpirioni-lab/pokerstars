package so;

import java.util.Collections;
import java.util.Set;
import org.joda.time.f;

public final class g implements f {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f46503a = Collections.singleton("UTC");

    public f a(String str) {
        if ("UTC".equalsIgnoreCase(str)) {
            return f.f45274b;
        }
        return null;
    }

    public Set<String> b() {
        return f46503a;
    }
}
