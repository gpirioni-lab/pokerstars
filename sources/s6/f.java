package s6;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Closeable;

public class f extends JsonMappingException {

    /* renamed from: d  reason: collision with root package name */
    protected Class<?> f14918d;

    protected f(JsonParser jsonParser, String str) {
        this(jsonParser, str, (JavaType) null);
    }

    public static f q(JsonParser jsonParser, JavaType javaType, String str) {
        return new f(jsonParser, str, javaType);
    }

    public static f r(JsonParser jsonParser, Class<?> cls, String str) {
        return new f(jsonParser, str, cls);
    }

    public f s(JavaType javaType) {
        this.f14918d = javaType.p();
        return this;
    }

    protected f(JsonParser jsonParser, String str, JsonLocation jsonLocation) {
        super((Closeable) jsonParser, str, jsonLocation);
    }

    protected f(JsonParser jsonParser, String str, Class<?> cls) {
        super(jsonParser, str);
        this.f14918d = cls;
    }

    protected f(JsonParser jsonParser, String str, JavaType javaType) {
        super(jsonParser, str);
        this.f14918d = ClassUtil.W(javaType);
    }
}
