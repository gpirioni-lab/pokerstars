package coil.memory;

import androidx.lifecycle.m;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.y1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t¨\u0006\r"}, d2 = {"Lcoil/memory/BaseRequestDelegate;", "Lcoil/memory/RequestDelegate;", "", "a", "b", "Landroidx/lifecycle/m;", "Landroidx/lifecycle/m;", "lifecycle", "Lln/y1;", "Lln/y1;", "job", "<init>", "(Landroidx/lifecycle/m;Lln/y1;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class BaseRequestDelegate extends RequestDelegate {

    /* renamed from: a  reason: collision with root package name */
    private final m f8551a;

    /* renamed from: b  reason: collision with root package name */
    private final y1 f8552b;

    public BaseRequestDelegate(@NotNull m mVar, @NotNull y1 y1Var) {
        super((DefaultConstructorMarker) null);
        this.f8551a = mVar;
        this.f8552b = y1Var;
    }

    public void a() {
        this.f8551a.d(this);
    }

    public void b() {
        y1.a.a(this.f8552b, (CancellationException) null, 1, (Object) null);
    }
}
