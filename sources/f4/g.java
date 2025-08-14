package f4;

import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u0010"}, d2 = {"Lf4/g;", "Landroidx/lifecycle/m;", "Landroidx/lifecycle/u;", "observer", "", "a", "d", "Landroidx/lifecycle/m$b;", "b", "", "toString", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/v;", "owner", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class g extends m {

    /* renamed from: b  reason: collision with root package name */
    private static final v f11188b = a.f11190a;

    /* renamed from: c  reason: collision with root package name */
    public static final g f11189c = new g();

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/m;", "getLifecycle", "()Landroidx/lifecycle/m;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class a implements v {

        /* renamed from: a  reason: collision with root package name */
        public static final a f11190a = new a();

        a() {
        }

        @NotNull
        public final m getLifecycle() {
            return g.f11189c;
        }
    }

    private g() {
    }

    public void a(@NotNull u uVar) {
        if (uVar instanceof androidx.lifecycle.g) {
            androidx.lifecycle.g gVar = (androidx.lifecycle.g) uVar;
            v vVar = f11188b;
            gVar.onCreate(vVar);
            gVar.onStart(vVar);
            gVar.onResume(vVar);
            return;
        }
        throw new IllegalArgumentException((uVar + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
    }

    @NotNull
    public m.b b() {
        return m.b.RESUMED;
    }

    public void d(@NotNull u uVar) {
    }

    @NotNull
    public String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
