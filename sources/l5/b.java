package l5;

import a5.b;
import c5.e;
import java.util.List;
import kotlin.Metadata;
import m5.a;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¨\u0006\b"}, d2 = {"La5/b$a;", "Lokhttp3/OkHttpClient;", "okHttpClient", "a", "", "Lc5/e;", "Lokhttp3/Headers;", "b", "apollo-runtime"}, k = 2, mv = {1, 5, 1})
public final class b {
    @NotNull
    public static final b.a a(@NotNull b.a aVar, @NotNull OkHttpClient okHttpClient) {
        aVar.i(new a(okHttpClient));
        aVar.k(new n5.a(okHttpClient));
        return aVar;
    }

    @NotNull
    public static final Headers b(@NotNull List<e> list) {
        Headers.Builder builder = new Headers.Builder();
        for (e eVar : list) {
            builder.add(eVar.a(), eVar.b());
        }
        return builder.build();
    }
}
