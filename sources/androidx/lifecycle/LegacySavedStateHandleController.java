package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.savedstate.a;
import b3.d;
import org.jetbrains.annotations.NotNull;

public final class LegacySavedStateHandleController {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final LegacySavedStateHandleController f5848a = new LegacySavedStateHandleController();

    public static final class a implements a.C0102a {
        public void a(@NotNull d dVar) {
            if (dVar instanceof b1) {
                a1 viewModelStore = ((b1) dVar).getViewModelStore();
                androidx.savedstate.a savedStateRegistry = dVar.getSavedStateRegistry();
                for (String b10 : viewModelStore.c()) {
                    LegacySavedStateHandleController.a(viewModelStore.b(b10), savedStateRegistry, dVar.getLifecycle());
                }
                if (!viewModelStore.c().isEmpty()) {
                    savedStateRegistry.i(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(@NotNull u0 u0Var, @NotNull androidx.savedstate.a aVar, @NotNull m mVar) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) u0Var.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController != null && !savedStateHandleController.c()) {
            savedStateHandleController.a(aVar, mVar);
            f5848a.c(aVar, mVar);
        }
    }

    @NotNull
    public static final SavedStateHandleController b(@NotNull androidx.savedstate.a aVar, @NotNull m mVar, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, n0.f5955f.a(aVar.b(str), bundle));
        savedStateHandleController.a(aVar, mVar);
        f5848a.c(aVar, mVar);
        return savedStateHandleController;
    }

    private final void c(androidx.savedstate.a aVar, m mVar) {
        m.b b10 = mVar.b();
        if (b10 == m.b.INITIALIZED || b10.isAtLeast(m.b.STARTED)) {
            aVar.i(a.class);
        } else {
            mVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(mVar, aVar));
        }
    }
}
