package a4;

import kotlin.Metadata;
import okhttp3.Call;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\f\u0010\u0006\u001a\u00020\u0002*\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"La4/k;", "La4/i;", "Lokhttp3/HttpUrl;", "data", "", "g", "h", "Lokhttp3/Call$Factory;", "callFactory", "<init>", "(Lokhttp3/Call$Factory;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class k extends i<HttpUrl> {
    public k(@NotNull Call.Factory factory) {
        super(factory);
    }

    @NotNull
    /* renamed from: g */
    public String b(@NotNull HttpUrl httpUrl) {
        return httpUrl.toString();
    }

    @NotNull
    /* renamed from: h */
    public HttpUrl f(@NotNull HttpUrl httpUrl) {
        return httpUrl;
    }
}
