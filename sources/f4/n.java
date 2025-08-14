package f4;

import h4.c;
import java.util.UUID;
import k4.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\r¨\u0006\u0011"}, d2 = {"Lf4/n;", "Lf4/e;", "", "dispose", "Ljava/util/UUID;", "a", "Ljava/util/UUID;", "requestId", "Lh4/c;", "b", "Lh4/c;", "target", "", "()Z", "isDisposed", "<init>", "(Ljava/util/UUID;Lh4/c;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class n implements e {

    /* renamed from: a  reason: collision with root package name */
    private final UUID f11257a;

    /* renamed from: b  reason: collision with root package name */
    private final c<?> f11258b;

    public n(@NotNull UUID uuid, @NotNull c<?> cVar) {
        this.f11257a = uuid;
        this.f11258b = cVar;
    }

    public boolean a() {
        return !Intrinsics.a(e.g(this.f11258b.getView()).b(), this.f11257a);
    }

    public void dispose() {
        if (!a()) {
            e.g(this.f11258b.getView()).a();
        }
    }
}
