package s9;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¨\u0006\n"}, d2 = {"Ls9/h0;", "", "", "px", "Landroid/content/Context;", "context", "a", "b", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f27888a = new h0();

    private h0() {
    }

    public static float a(float f10, @NotNull Context context) {
        return f10 / context.getResources().getDisplayMetrics().density;
    }

    public static float b(float f10, @NotNull Context context) {
        return f10 / context.getResources().getDisplayMetrics().scaledDensity;
    }
}
