package ze;

import android.content.Context;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import java.io.File;
import org.jetbrains.annotations.NotNull;

public final class y0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final y0 f40945a = new y0();

    /* renamed from: b  reason: collision with root package name */
    private static SimpleCache f40946b;

    private y0() {
    }

    @NotNull
    public final SimpleCache a(@NotNull Context context) {
        SimpleCache simpleCache = f40946b;
        if (simpleCache != null) {
            return simpleCache;
        }
        SimpleCache simpleCache2 = new SimpleCache(new File(context.getCacheDir(), "media-cache"), new LeastRecentlyUsedCacheEvictor(26214400), new ExoDatabaseProvider(context));
        f40946b = simpleCache2;
        return simpleCache2;
    }
}
