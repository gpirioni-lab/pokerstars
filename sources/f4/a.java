package f4;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import ln.y1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\t¨\u0006\r"}, d2 = {"Lf4/a;", "Lf4/e;", "", "dispose", "Lln/y1;", "a", "Lln/y1;", "job", "", "()Z", "isDisposed", "<init>", "(Lln/y1;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a implements e {

    /* renamed from: a  reason: collision with root package name */
    private final y1 f11158a;

    public a(@NotNull y1 y1Var) {
        this.f11158a = y1Var;
    }

    public boolean a() {
        return !this.f11158a.isActive();
    }

    public void dispose() {
        if (!a()) {
            y1.a.a(this.f11158a, (CancellationException) null, 1, (Object) null);
        }
    }
}
