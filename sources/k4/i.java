package k4;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import okhttp3.Cache;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lk4/i;", "", "Landroid/content/Context;", "context", "Lokhttp3/Cache;", "a", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f11855a = new i();

    private i() {
    }

    @NotNull
    public static final Cache a(@NotNull Context context) {
        m mVar = m.f11864a;
        File g10 = mVar.g(context);
        return new Cache(g10, mVar.c(g10));
    }
}
