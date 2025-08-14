package uo;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.f;
import retrofit2.v;

public final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f46674a;

    private a(Gson gson) {
        this.f46674a = gson;
    }

    public static a f() {
        return g(new Gson());
    }

    public static a g(Gson gson) {
        if (gson != null) {
            return new a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, v vVar) {
        return new b(this.f46674a, this.f46674a.getAdapter(TypeToken.get(type)));
    }

    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, v vVar) {
        return new c(this.f46674a, this.f46674a.getAdapter(TypeToken.get(type)));
    }
}
