package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.x0;
import b3.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class a extends x0.d implements x0.b {
    @NotNull
    public static final C0078a Companion = new C0078a((DefaultConstructorMarker) null);
    private Bundle defaultArgs;
    private m lifecycle;
    private androidx.savedstate.a savedStateRegistry;

    /* renamed from: androidx.lifecycle.a$a  reason: collision with other inner class name */
    public static final class C0078a {
        private C0078a() {
        }

        public /* synthetic */ C0078a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull d dVar, Bundle bundle) {
        this.savedStateRegistry = dVar.getSavedStateRegistry();
        this.lifecycle = dVar.getLifecycle();
        this.defaultArgs = bundle;
    }

    @NotNull
    public <T extends u0> T create(@NotNull Class<T> cls, @NotNull o2.a aVar) {
        String str = (String) aVar.a(x0.c.f6025c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (this.savedStateRegistry != null) {
            return create(str, cls);
        } else {
            return create(str, cls, o0.b(aVar));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var);

    public void onRequery(@NotNull u0 u0Var) {
        androidx.savedstate.a aVar = this.savedStateRegistry;
        if (aVar != null) {
            LegacySavedStateHandleController.a(u0Var, aVar, this.lifecycle);
        }
    }

    private final <T extends u0> T create(String str, Class<T> cls) {
        SavedStateHandleController b10 = LegacySavedStateHandleController.b(this.savedStateRegistry, this.lifecycle, str, this.defaultArgs);
        T create = create(str, cls, b10.b());
        create.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b10);
        return create;
    }

    @NotNull
    public <T extends u0> T create(@NotNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        } else if (this.lifecycle != null) {
            return create(canonicalName, cls);
        } else {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }
}
