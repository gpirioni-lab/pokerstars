package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.f;

@IgnoreJRERequirement
final class o extends f.a {

    /* renamed from: a  reason: collision with root package name */
    static final f.a f45999a = new o();

    @IgnoreJRERequirement
    static final class a<T> implements f<ResponseBody, Optional<T>> {

        /* renamed from: a  reason: collision with root package name */
        final f<ResponseBody, T> f46000a;

        a(f<ResponseBody, T> fVar) {
            this.f46000a = fVar;
        }

        /* renamed from: a */
        public Optional<T> convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f46000a.convert(responseBody));
        }
    }

    o() {
    }

    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, v vVar) {
        if (f.a.b(type) != Optional.class) {
            return null;
        }
        return new a(vVar.h(f.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
