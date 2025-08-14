package e4;

import kotlin.Metadata;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Le4/b;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lokhttp3/Response;", "a", "Lokhttp3/Response;", "getResponse", "()Lokhttp3/Response;", "response", "<init>", "(Lokhttp3/Response;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class b extends RuntimeException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Response f11108a;

    public b(@NotNull Response response) {
        super("HTTP " + response.code() + ": " + response.message());
        this.f11108a = response;
    }
}
