package y6;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.f;
import wn.b;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Ly6/a;", "T", "Lretrofit2/f;", "Lokhttp3/ResponseBody;", "value", "a", "(Lokhttp3/ResponseBody;)Ljava/lang/Object;", "Lwn/b;", "Lwn/b;", "loader", "Ly6/e;", "b", "Ly6/e;", "serializer", "<init>", "(Lwn/b;Ly6/e;)V", "retrofit2-kotlinx-serialization-converter"}, k = 1, mv = {1, 4, 0})
public final class a<T> implements f<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f18928a;

    /* renamed from: b  reason: collision with root package name */
    private final e f18929b;

    public a(@NotNull b<T> bVar, @NotNull e eVar) {
        this.f18928a = bVar;
        this.f18929b = eVar;
    }

    /* renamed from: a */
    public T convert(@NotNull ResponseBody responseBody) {
        return this.f18929b.a(this.f18928a, responseBody);
    }
}
