package u8;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lu8/b;", "Lokhttp3/Interceptor;", "Lokhttp3/Request;", "", "header", "b", "Lokhttp3/Interceptor$Chain;", "", "timeout", "a", "chain", "Lokhttp3/Response;", "intercept", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class b implements Interceptor {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f18797a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lu8/b$a;", "", "", "HEADER_TIMEOUT", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final Interceptor.Chain a(Interceptor.Chain chain, int i10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return chain.withConnectTimeout(i10, timeUnit).withReadTimeout(i10, timeUnit).withWriteTimeout(i10, timeUnit);
    }

    private final Request b(Request request, String str) {
        return request.newBuilder().removeHeader(str).build();
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Integer num;
        Request request = chain.request();
        String header = request.header("LP-timeout");
        if (header != null) {
            num = q.q(header);
        } else {
            num = null;
        }
        if (num != null) {
            chain = a(chain, num.intValue());
        }
        return chain.proceed(b(request, "LP-timeout"));
    }
}
