package s6;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JavaType;

public class e extends f {
    private static final long serialVersionUID = 1;

    /* renamed from: e  reason: collision with root package name */
    protected final JavaType f14916e;

    /* renamed from: f  reason: collision with root package name */
    protected final String f14917f;

    public e(JsonParser jsonParser, String str, JavaType javaType, String str2) {
        super(jsonParser, str);
        this.f14916e = javaType;
        this.f14917f = str2;
    }

    public static e t(JsonParser jsonParser, String str, JavaType javaType, String str2) {
        return new e(jsonParser, str, javaType, str2);
    }
}
