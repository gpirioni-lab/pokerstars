package coil.memory;

import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0017J\b\u0010\u0004\u001a\u00020\u0002H\u0017J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0017\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcoil/memory/RequestDelegate;", "Landroidx/lifecycle/g;", "", "a", "b", "Landroidx/lifecycle/v;", "owner", "onDestroy", "<init>", "()V", "Lcoil/memory/BaseRequestDelegate;", "Lcoil/memory/ViewTargetRequestDelegate;", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public abstract class RequestDelegate implements g {
    private RequestDelegate() {
    }

    public /* synthetic */ RequestDelegate(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public void a() {
    }

    public void b() {
    }

    public /* synthetic */ void onCreate(v vVar) {
        f.a(this, vVar);
    }

    public void onDestroy(@NotNull v vVar) {
        b();
    }

    public /* synthetic */ void onPause(v vVar) {
        f.c(this, vVar);
    }

    public /* synthetic */ void onResume(v vVar) {
        f.d(this, vVar);
    }

    public /* synthetic */ void onStart(v vVar) {
        f.e(this, vVar);
    }

    public /* synthetic */ void onStop(v vVar) {
        f.f(this, vVar);
    }
}
