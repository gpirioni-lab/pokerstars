package vo;

import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.f;
import retrofit2.v;

public final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private final ExtensionRegistryLite f46686a;

    private a(ExtensionRegistryLite extensionRegistryLite) {
        this.f46686a = extensionRegistryLite;
    }

    public static a f() {
        return new a((ExtensionRegistryLite) null);
    }

    public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, v vVar) {
        if ((type instanceof Class) && MessageLite.class.isAssignableFrom((Class) type)) {
            return new b();
        }
        return null;
    }

    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, v vVar) {
        Parser parser;
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!MessageLite.class.isAssignableFrom(cls)) {
            return null;
        }
        try {
            parser = (Parser) cls.getDeclaredMethod("parser", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException(e10.getCause());
        } catch (IllegalAccessException | NoSuchMethodException unused) {
            try {
                parser = (Parser) cls.getDeclaredField("PARSER").get((Object) null);
            } catch (IllegalAccessException | NoSuchFieldException e11) {
                throw new IllegalArgumentException("Found a protobuf message but " + cls.getName() + " had no parser() method or PARSER field.", e11);
            }
        }
        return new c(parser, this.f46686a);
    }
}
