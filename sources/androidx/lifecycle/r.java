package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r f5983a = new r();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicBoolean f5984b = new AtomicBoolean(false);

    @VisibleForTesting
    public static final class a extends j {
        public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
            l0.f5947b.c(activity);
        }
    }

    private r() {
    }

    public static final void a(@NotNull Context context) {
        if (!f5984b.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new a());
        }
    }
}
