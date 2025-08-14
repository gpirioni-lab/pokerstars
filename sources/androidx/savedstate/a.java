package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.savedstate.Recreator;
import b3.d;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"RestrictedApi"})
public final class a {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final b f6779g = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final i0.b<String, c> f6780a = new i0.b<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f6781b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f6782c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f6783d;

    /* renamed from: e  reason: collision with root package name */
    private Recreator.b f6784e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6785f = true;

    /* renamed from: androidx.savedstate.a$a  reason: collision with other inner class name */
    public interface C0102a {
        void a(@NotNull d dVar);
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface c {
        @NotNull
        Bundle a();
    }

    /* access modifiers changed from: private */
    public static final void d(a aVar, v vVar, m.a aVar2) {
        if (aVar2 == m.a.ON_START) {
            aVar.f6785f = true;
        } else if (aVar2 == m.a.ON_STOP) {
            aVar.f6785f = false;
        }
    }

    public final Bundle b(@NotNull String str) {
        Bundle bundle;
        if (this.f6783d) {
            Bundle bundle2 = this.f6782c;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2 != null) {
                bundle = bundle2.getBundle(str);
            } else {
                bundle = null;
            }
            Bundle bundle3 = this.f6782c;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.f6782c;
            boolean z10 = false;
            if (bundle4 != null && !bundle4.isEmpty()) {
                z10 = true;
            }
            if (!z10) {
                this.f6782c = null;
            }
            return bundle;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final c c(@NotNull String str) {
        Iterator<Map.Entry<String, c>> it = this.f6780a.iterator();
        while (it.hasNext()) {
            Map.Entry next = it.next();
            c cVar = (c) next.getValue();
            if (Intrinsics.a((String) next.getKey(), str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(@NotNull m mVar) {
        if (!this.f6781b) {
            mVar.a(new b3.b(this));
            this.f6781b = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
    }

    public final void f(Bundle bundle) {
        Bundle bundle2;
        if (!this.f6781b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        } else if (!this.f6783d) {
            if (bundle != null) {
                bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            } else {
                bundle2 = null;
            }
            this.f6782c = bundle2;
            this.f6783d = true;
        } else {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
    }

    public final void g(@NotNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f6782c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        i0.b<K, V>.d d10 = this.f6780a.d();
        while (d10.hasNext()) {
            Map.Entry entry = (Map.Entry) d10.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void h(@NotNull String str, @NotNull c cVar) {
        boolean z10;
        if (this.f6780a.g(str, cVar) == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void i(@NotNull Class<? extends C0102a> cls) {
        if (this.f6785f) {
            Recreator.b bVar = this.f6784e;
            if (bVar == null) {
                bVar = new Recreator.b(this);
            }
            this.f6784e = bVar;
            try {
                cls.getDeclaredConstructor(new Class[0]);
                Recreator.b bVar2 = this.f6784e;
                if (bVar2 != null) {
                    bVar2.b(cls.getName());
                }
            } catch (NoSuchMethodException e10) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
    }
}
