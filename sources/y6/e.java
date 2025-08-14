package y6;

import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import wn.b;
import wn.c;
import wn.i;
import wn.l;
import wn.n;
import wn.q;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u0019J+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\r\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0007R\u001a\u0010\u001a\u001a\u00020\u00158$X¤\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017\u0001\u0001\u001c¨\u0006\u001d"}, d2 = {"Ly6/e;", "", "T", "Lwn/b;", "loader", "Lokhttp3/ResponseBody;", "body", "a", "(Lwn/b;Lokhttp3/ResponseBody;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "contentType", "Lwn/l;", "saver", "value", "Lokhttp3/RequestBody;", "d", "(Lokhttp3/MediaType;Lwn/l;Ljava/lang/Object;)Lokhttp3/RequestBody;", "Ljava/lang/reflect/Type;", "type", "Lwn/c;", "c", "Lwn/i;", "b", "()Lwn/i;", "getFormat$annotations", "()V", "format", "<init>", "Ly6/e$a;", "retrofit2-kotlinx-serialization-converter"}, k = 1, mv = {1, 4, 0})
public abstract class e {

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0014X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Ly6/e$a;", "Ly6/e;", "T", "Lwn/b;", "loader", "Lokhttp3/ResponseBody;", "body", "a", "(Lwn/b;Lokhttp3/ResponseBody;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "contentType", "Lwn/l;", "saver", "value", "Lokhttp3/RequestBody;", "d", "(Lokhttp3/MediaType;Lwn/l;Ljava/lang/Object;)Lokhttp3/RequestBody;", "Lwn/q;", "Lwn/q;", "e", "()Lwn/q;", "format", "<init>", "(Lwn/q;)V", "retrofit2-kotlinx-serialization-converter"}, k = 1, mv = {1, 4, 0})
    public static final class a extends e {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final q f18935a;

        public a(@NotNull q qVar) {
            super((DefaultConstructorMarker) null);
            this.f18935a = qVar;
        }

        public <T> T a(@NotNull b<T> bVar, @NotNull ResponseBody responseBody) {
            return b().b(bVar, responseBody.string());
        }

        @NotNull
        public <T> RequestBody d(@NotNull MediaType mediaType, @NotNull l<? super T> lVar, T t10) {
            return RequestBody.create(mediaType, b().c(lVar, t10));
        }

        /* access modifiers changed from: protected */
        @NotNull
        /* renamed from: e */
        public q b() {
            return this.f18935a;
        }
    }

    private e() {
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract <T> T a(@NotNull b<T> bVar, @NotNull ResponseBody responseBody);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract i b();

    @NotNull
    public final c<Object> c(@NotNull Type type) {
        return n.b(b().a(), type);
    }

    @NotNull
    public abstract <T> RequestBody d(@NotNull MediaType mediaType, @NotNull l<? super T> lVar, T t10);
}
