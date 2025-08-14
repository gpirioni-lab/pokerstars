package androidx.lifecycle;

import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.m;
import androidx.savedstate.a;
import org.jetbrains.annotations.NotNull;

public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m f5849a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f5850b;

    LegacySavedStateHandleController$tryToAddRecreator$1(m mVar, a aVar) {
        this.f5849a = mVar;
        this.f5850b = aVar;
    }

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        if (aVar == m.a.ON_START) {
            this.f5849a.d(this);
            this.f5850b.i(LegacySavedStateHandleController.a.class);
        }
    }
}
