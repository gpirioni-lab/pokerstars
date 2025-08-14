package ka;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import kotlin.Metadata;
import o2.a;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0006\u001a\u00028\u0000\"\n\b\u0000\u0010\u0003*\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lka/b;", "Landroidx/lifecycle/x0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Lka/e;", "a", "Lka/e;", "lpAppointmentInfo", "<init>", "(Lka/e;)V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class b implements x0.b {

    /* renamed from: a  reason: collision with root package name */
    private final e f26419a;

    public b(@NotNull e eVar) {
        this.f26419a = eVar;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        if (cls.isAssignableFrom(a.class)) {
            return new a(this.f26419a);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }

    public /* synthetic */ u0 create(Class cls, a aVar) {
        return y0.b(this, cls, aVar);
    }
}
