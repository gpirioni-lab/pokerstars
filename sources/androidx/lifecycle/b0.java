package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import i0.b;
import java.util.Iterator;
import java.util.Map;

public class b0<T> extends d0<T> {

    /* renamed from: b  reason: collision with root package name */
    private b<LiveData<?>, a<?>> f5909b = new b<>();

    private static class a<V> implements e0<V> {

        /* renamed from: a  reason: collision with root package name */
        final LiveData<V> f5910a;

        /* renamed from: b  reason: collision with root package name */
        final e0<? super V> f5911b;

        /* renamed from: c  reason: collision with root package name */
        int f5912c = -1;

        a(LiveData<V> liveData, e0<? super V> e0Var) {
            this.f5910a = liveData;
            this.f5911b = e0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f5910a.observeForever(this);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f5910a.removeObserver(this);
        }

        public void onChanged(@Nullable V v10) {
            if (this.f5912c != this.f5910a.getVersion()) {
                this.f5912c = this.f5910a.getVersion();
                this.f5911b.onChanged(v10);
            }
        }
    }

    public <S> void b(@NonNull LiveData<S> liveData, @NonNull e0<? super S> e0Var) {
        if (liveData != null) {
            a aVar = new a(liveData, e0Var);
            a g10 = this.f5909b.g(liveData, aVar);
            if (g10 != null && g10.f5911b != e0Var) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            } else if (g10 == null && hasActiveObservers()) {
                aVar.a();
            }
        } else {
            throw new NullPointerException("source cannot be null");
        }
    }

    public <S> void c(@NonNull LiveData<S> liveData) {
        a h10 = this.f5909b.h(liveData);
        if (h10 != null) {
            h10.b();
        }
    }

    /* access modifiers changed from: protected */
    public void onActive() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f5909b.iterator();
        while (it.hasNext()) {
            ((a) it.next().getValue()).a();
        }
    }

    /* access modifiers changed from: protected */
    public void onInactive() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f5909b.iterator();
        while (it.hasNext()) {
            ((a) it.next().getValue()).b();
        }
    }
}
