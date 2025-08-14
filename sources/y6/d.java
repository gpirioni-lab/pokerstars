package y6;

import kotlin.Metadata;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.f;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B%\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Ly6/d;", "T", "Lretrofit2/f;", "Lokhttp3/RequestBody;", "value", "a", "(Ljava/lang/Object;)Lokhttp3/RequestBody;", "Lokhttp3/MediaType;", "Lokhttp3/MediaType;", "contentType", "Lwn/l;", "b", "Lwn/l;", "saver", "Ly6/e;", "c", "Ly6/e;", "serializer", "<init>", "(Lokhttp3/MediaType;Lwn/l;Ly6/e;)V", "retrofit2-kotlinx-serialization-converter"}, k = 1, mv = {1, 4, 0})
public final class d<T> implements f<T, RequestBody> {

    /* renamed from: a  reason: collision with root package name */
    private final MediaType f18932a;

    /* renamed from: b  reason: collision with root package name */
    private final l<T> f18933b;

    /* renamed from: c  reason: collision with root package name */
    private final e f18934c;

    public d(@NotNull MediaType mediaType, @NotNull l<? super T> lVar, @NotNull e eVar) {
        this.f18932a = mediaType;
        this.f18933b = lVar;
        this.f18934c = eVar;
    }

    @NotNull
    /* renamed from: a */
    public RequestBody convert(T t10) {
        return this.f18934c.d(this.f18932a, this.f18933b, t10);
    }
}
