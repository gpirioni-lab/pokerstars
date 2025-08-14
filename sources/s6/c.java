package s6;

import com.fasterxml.jackson.core.JsonParser;

public class c extends f {
    private static final long serialVersionUID = 1;

    /* renamed from: e  reason: collision with root package name */
    protected final Object f14914e;

    public c(JsonParser jsonParser, String str, Object obj, Class<?> cls) {
        super(jsonParser, str, cls);
        this.f14914e = obj;
    }

    public static c t(JsonParser jsonParser, String str, Object obj, Class<?> cls) {
        return new c(jsonParser, str, obj, cls);
    }
}
