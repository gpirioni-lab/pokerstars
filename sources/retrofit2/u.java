package retrofit2;

import java.util.Objects;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class u<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Response f46101a;

    /* renamed from: b  reason: collision with root package name */
    private final T f46102b;

    /* renamed from: c  reason: collision with root package name */
    private final ResponseBody f46103c;

    private u(Response response, T t10, ResponseBody responseBody) {
        this.f46101a = response;
        this.f46102b = t10;
        this.f46103c = responseBody;
    }

    public static <T> u<T> c(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            return new u<>(response, (Object) null, responseBody);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> u<T> i(T t10) {
        return k(t10, new Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    public static <T> u<T> j(T t10, Headers headers) {
        Objects.requireNonNull(headers, "headers == null");
        return k(t10, new Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(headers).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    public static <T> u<T> k(T t10, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new u<>(response, t10, (ResponseBody) null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.f46102b;
    }

    public int b() {
        return this.f46101a.code();
    }

    public ResponseBody d() {
        return this.f46103c;
    }

    public Headers e() {
        return this.f46101a.headers();
    }

    public boolean f() {
        return this.f46101a.isSuccessful();
    }

    public String g() {
        return this.f46101a.message();
    }

    public Response h() {
        return this.f46101a;
    }

    public String toString() {
        return this.f46101a.toString();
    }
}
