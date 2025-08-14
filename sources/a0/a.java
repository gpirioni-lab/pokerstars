package a0;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f5a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    private volatile Context f6b;

    public final void a(@NotNull b bVar) {
        Context context = this.f6b;
        if (context != null) {
            bVar.a(context);
        }
        this.f5a.add(bVar);
    }

    public final void b() {
        this.f6b = null;
    }

    public final void c(@NotNull Context context) {
        this.f6b = context;
        for (b a10 : this.f5a) {
            a10.a(context);
        }
    }

    public final Context d() {
        return this.f6b;
    }

    public final void e(@NotNull b bVar) {
        this.f5a.remove(bVar);
    }
}
