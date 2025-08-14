package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    private final Method f45970a;

    /* renamed from: b  reason: collision with root package name */
    private final List<?> f45971b;

    l(Method method, List<?> list) {
        this.f45970a = method;
        this.f45971b = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f45970a;
    }

    public String toString() {
        return String.format("%s.%s() %s", new Object[]{this.f45970a.getDeclaringClass().getName(), this.f45970a.getName(), this.f45971b});
    }
}
