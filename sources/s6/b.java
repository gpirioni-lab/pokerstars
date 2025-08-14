package s6;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.introspect.j;

public class b extends JsonMappingException {

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f14911d;

    /* renamed from: e  reason: collision with root package name */
    protected transient com.fasterxml.jackson.databind.b f14912e;

    /* renamed from: f  reason: collision with root package name */
    protected transient j f14913f;

    protected b(JsonParser jsonParser, String str, JavaType javaType) {
        super(jsonParser, str);
        this.f14911d = javaType;
        this.f14912e = null;
        this.f14913f = null;
    }

    public static b q(JsonGenerator jsonGenerator, String str, com.fasterxml.jackson.databind.b bVar, j jVar) {
        return new b(jsonGenerator, str, bVar, jVar);
    }

    public static b r(JsonGenerator jsonGenerator, String str, JavaType javaType) {
        return new b(jsonGenerator, str, javaType);
    }

    public static b s(JsonParser jsonParser, String str, com.fasterxml.jackson.databind.b bVar, j jVar) {
        return new b(jsonParser, str, bVar, jVar);
    }

    public static b t(JsonParser jsonParser, String str, JavaType javaType) {
        return new b(jsonParser, str, javaType);
    }

    protected b(JsonGenerator jsonGenerator, String str, JavaType javaType) {
        super(jsonGenerator, str);
        this.f14911d = javaType;
        this.f14912e = null;
        this.f14913f = null;
    }

    protected b(JsonParser jsonParser, String str, com.fasterxml.jackson.databind.b bVar, j jVar) {
        super(jsonParser, str);
        JavaType javaType;
        if (bVar == null) {
            javaType = null;
        } else {
            javaType = bVar.z();
        }
        this.f14911d = javaType;
        this.f14912e = bVar;
        this.f14913f = jVar;
    }

    protected b(JsonGenerator jsonGenerator, String str, com.fasterxml.jackson.databind.b bVar, j jVar) {
        super(jsonGenerator, str);
        JavaType javaType;
        if (bVar == null) {
            javaType = null;
        } else {
            javaType = bVar.z();
        }
        this.f14911d = javaType;
        this.f14912e = bVar;
        this.f14913f = jVar;
    }
}
