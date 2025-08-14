package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.x0;
import androidx.savedstate.a;
import b3.d;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.NotNull;

public final class r0 extends x0.d implements x0.b {

    /* renamed from: d  reason: collision with root package name */
    private Application f5985d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final x0.b f5986e;

    /* renamed from: f  reason: collision with root package name */
    private Bundle f5987f;

    /* renamed from: g  reason: collision with root package name */
    private m f5988g;

    /* renamed from: h  reason: collision with root package name */
    private a f5989h;

    @SuppressLint({"LambdaLast"})
    public r0(Application application, @NotNull d dVar, Bundle bundle) {
        x0.a aVar;
        this.f5989h = dVar.getSavedStateRegistry();
        this.f5988g = dVar.getLifecycle();
        this.f5987f = bundle;
        this.f5985d = application;
        if (application != null) {
            aVar = x0.a.f6018e.b(application);
        } else {
            aVar = new x0.a();
        }
        this.f5986e = aVar;
    }

    @NotNull
    public <T extends u0> T create(@NotNull Class<T> cls, @NotNull o2.a aVar) {
        Constructor<T> constructor;
        String str = (String) aVar.a(x0.c.f6025c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (aVar.a(o0.f5968a) != null && aVar.a(o0.f5969b) != null) {
            Application application = (Application) aVar.a(x0.a.f6020g);
            boolean isAssignableFrom = b.class.isAssignableFrom(cls);
            if (!isAssignableFrom || application == null) {
                constructor = s0.c(cls, s0.f5991b);
            } else {
                constructor = s0.c(cls, s0.f5990a);
            }
            if (constructor == null) {
                return this.f5986e.create(cls, aVar);
            }
            if (!isAssignableFrom || application == null) {
                return s0.d(cls, constructor, o0.b(aVar));
            }
            return s0.d(cls, constructor, application, o0.b(aVar));
        } else if (this.f5988g != null) {
            return create(str, cls);
        } else {
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
    }

    public void onRequery(@NotNull u0 u0Var) {
        if (this.f5988g != null) {
            LegacySavedStateHandleController.a(u0Var, this.f5989h, this.f5988g);
        }
    }

    @NotNull
    public final <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls) {
        Constructor<T> constructor;
        T t10;
        Application application;
        m mVar = this.f5988g;
        if (mVar != null) {
            boolean isAssignableFrom = b.class.isAssignableFrom(cls);
            if (!isAssignableFrom || this.f5985d == null) {
                constructor = s0.c(cls, s0.f5991b);
            } else {
                constructor = s0.c(cls, s0.f5990a);
            }
            if (constructor != null) {
                SavedStateHandleController b10 = LegacySavedStateHandleController.b(this.f5989h, mVar, str, this.f5987f);
                if (!isAssignableFrom || (application = this.f5985d) == null) {
                    t10 = s0.d(cls, constructor, b10.b());
                } else {
                    t10 = s0.d(cls, constructor, application, b10.b());
                }
                t10.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b10);
                return t10;
            } else if (this.f5985d != null) {
                return this.f5986e.create(cls);
            } else {
                return x0.c.f6023a.a().create(cls);
            }
        } else {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    @NotNull
    public <T extends u0> T create(@NotNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return create(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
