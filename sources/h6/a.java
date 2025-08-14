package h6;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import n6.k;

class a implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Set<i> f11567a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private boolean f11568b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11569c;

    a() {
    }

    public void a(@NonNull i iVar) {
        this.f11567a.remove(iVar);
    }

    public void b(@NonNull i iVar) {
        this.f11567a.add(iVar);
        if (this.f11569c) {
            iVar.onDestroy();
        } else if (this.f11568b) {
            iVar.onStart();
        } else {
            iVar.onStop();
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        this.f11569c = true;
        for (T onDestroy : k.i(this.f11567a)) {
            onDestroy.onDestroy();
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f11568b = true;
        for (T onStart : k.i(this.f11567a)) {
            onStart.onStart();
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f11568b = false;
        for (T onStop : k.i(this.f11567a)) {
            onStop.onStop();
        }
    }
}
