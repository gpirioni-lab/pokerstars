package uo;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.e;
import retrofit2.f;

final class b<T> implements f<T, RequestBody> {

    /* renamed from: c  reason: collision with root package name */
    private static final MediaType f46675c = MediaType.get("application/json; charset=UTF-8");

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f46676d = Charset.forName(WebComponentsConstants.UTF_8);

    /* renamed from: a  reason: collision with root package name */
    private final Gson f46677a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f46678b;

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f46677a = gson;
        this.f46678b = typeAdapter;
    }

    /* renamed from: a */
    public RequestBody convert(T t10) throws IOException {
        e eVar = new e();
        JsonWriter newJsonWriter = this.f46677a.newJsonWriter(new OutputStreamWriter(eVar.X(), f46676d));
        this.f46678b.write(newJsonWriter, t10);
        newJsonWriter.close();
        return RequestBody.create(f46675c, eVar.F0());
    }
}
