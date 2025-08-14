package uo;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class c<T> implements f<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f46679a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f46680b;

    c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f46679a = gson;
        this.f46680b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader newJsonReader = this.f46679a.newJsonReader(responseBody.charStream());
        try {
            T read = this.f46680b.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
