package h6;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import k6.h;
import n6.k;

public final class q implements i {

    /* renamed from: a  reason: collision with root package name */
    private final Set<h<?>> f11596a = Collections.newSetFromMap(new WeakHashMap());

    public void h() {
        this.f11596a.clear();
    }

    @NonNull
    public List<h<?>> i() {
        return k.i(this.f11596a);
    }

    public void j(@NonNull h<?> hVar) {
        this.f11596a.add(hVar);
    }

    public void k(@NonNull h<?> hVar) {
        this.f11596a.remove(hVar);
    }

    public void onDestroy() {
        for (T onDestroy : k.i(this.f11596a)) {
            onDestroy.onDestroy();
        }
    }

    public void onStart() {
        for (T onStart : k.i(this.f11596a)) {
            onStart.onStart();
        }
    }

    public void onStop() {
        for (T onStop : k.i(this.f11596a)) {
            onStop.onStop();
        }
    }
}
