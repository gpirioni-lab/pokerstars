package coil.util;

import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.v;
import kotlin.Metadata;
import kotlin.Unit;
import ln.o;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"coil/util/-Lifecycles$observeStarted$2$1", "Landroidx/lifecycle/g;", "Landroidx/lifecycle/v;", "owner", "", "onStart", "coil-base_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: coil.util.-Lifecycles$observeStarted$2$1  reason: invalid class name */
public final class Lifecycles$observeStarted$2$1 implements g {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ o f8563a;

    Lifecycles$observeStarted$2$1(o oVar) {
        this.f8563a = oVar;
    }

    public /* synthetic */ void onCreate(v vVar) {
        f.a(this, vVar);
    }

    public /* synthetic */ void onDestroy(v vVar) {
        f.b(this, vVar);
    }

    public /* synthetic */ void onPause(v vVar) {
        f.c(this, vVar);
    }

    public /* synthetic */ void onResume(v vVar) {
        f.d(this, vVar);
    }

    public void onStart(@NotNull v vVar) {
        this.f8563a.resumeWith(t.b(Unit.f39065a));
    }

    public /* synthetic */ void onStop(v vVar) {
        f.f(this, vVar);
    }
}
