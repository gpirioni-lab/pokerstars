package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.k0;
import e3.a;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class ProcessLifecycleInitializer implements a<v> {
    @NotNull
    /* renamed from: a */
    public v create(@NotNull Context context) {
        if (androidx.startup.a.e(context).g(ProcessLifecycleInitializer.class)) {
            r.a(context);
            k0.b bVar = k0.f5935i;
            bVar.b(context);
            return bVar.a();
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
    }

    @NotNull
    public List<Class<? extends a<?>>> dependencies() {
        return r.j();
    }
}
