package y6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.f;
import retrofit2.v;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u0010\u001a\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Ly6/b;", "Lretrofit2/f$a;", "Ljava/lang/reflect/Type;", "type", "", "", "annotations", "Lretrofit2/v;", "retrofit", "Lretrofit2/f;", "Lokhttp3/ResponseBody;", "d", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/v;)Lretrofit2/f;", "parameterAnnotations", "methodAnnotations", "Lokhttp3/RequestBody;", "c", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/v;)Lretrofit2/f;", "Lokhttp3/MediaType;", "a", "Lokhttp3/MediaType;", "contentType", "Ly6/e;", "b", "Ly6/e;", "serializer", "<init>", "(Lokhttp3/MediaType;Ly6/e;)V", "retrofit2-kotlinx-serialization-converter"}, k = 1, mv = {1, 4, 0})
public final class b extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private final MediaType f18930a;

    /* renamed from: b  reason: collision with root package name */
    private final e f18931b;

    public b(@NotNull MediaType mediaType, @NotNull e eVar) {
        this.f18930a = mediaType;
        this.f18931b = eVar;
    }

    public f<?, RequestBody> c(@NotNull Type type, @NotNull Annotation[] annotationArr, @NotNull Annotation[] annotationArr2, @NotNull v vVar) {
        return new d(this.f18930a, this.f18931b.c(type), this.f18931b);
    }

    public f<ResponseBody, ?> d(@NotNull Type type, @NotNull Annotation[] annotationArr, @NotNull v vVar) {
        return new a(this.f18931b.c(type), this.f18931b);
    }
}
