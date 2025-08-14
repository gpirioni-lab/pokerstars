package v3;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\n¨\u0006\u000e"}, d2 = {"Lv3/a;", "", "Landroid/content/Context;", "context", "Lv3/d;", "a", "b", "Lv3/d;", "imageLoader", "Lv3/e;", "Lv3/e;", "imageLoaderFactory", "<init>", "()V", "coil-singleton_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static d f15746a;

    /* renamed from: b  reason: collision with root package name */
    private static e f15747b;

    /* renamed from: c  reason: collision with root package name */
    public static final a f15748c = new a();

    private a() {
    }

    @NotNull
    public static final d a(@NotNull Context context) {
        d dVar = f15746a;
        return dVar != null ? dVar : f15748c.b(context);
    }

    private final synchronized d b(Context context) {
        d dVar;
        d dVar2 = f15746a;
        if (dVar2 != null) {
            return dVar2;
        }
        e eVar = f15747b;
        if (eVar == null || (dVar = eVar.a()) == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof e)) {
                applicationContext = null;
            }
            e eVar2 = (e) applicationContext;
            if (eVar2 != null) {
                dVar = eVar2.a();
            } else {
                dVar = null;
            }
        }
        if (dVar == null) {
            dVar = d.f15762a.a(context);
        }
        f15747b = null;
        f15746a = dVar;
        return dVar;
    }
}
