package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.b;
import e3.a;
import java.util.Collections;
import java.util.List;

public final class WorkManagerInitializer implements a<z> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7320a = p.i("WrkMgrInitializer");

    @NonNull
    /* renamed from: a */
    public z create(@NonNull Context context) {
        p.e().a(f7320a, "Initializing WorkManager with default configuration.");
        z.g(context, new b.C0108b().a());
        return z.f(context);
    }

    @NonNull
    public List<Class<? extends a<?>>> dependencies() {
        return Collections.emptyList();
    }
}
