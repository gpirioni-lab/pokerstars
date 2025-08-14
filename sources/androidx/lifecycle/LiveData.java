package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.m;
import java.util.Iterator;
import java.util.Map;

public abstract class LiveData<T> {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private i0.b<e0<? super T>, LiveData<T>.c> mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    class LifecycleBoundObserver extends LiveData<T>.c implements s {
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        final v f5856e;

        LifecycleBoundObserver(@NonNull v vVar, e0<? super T> e0Var) {
            super(e0Var);
            this.f5856e = vVar;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f5856e.getLifecycle().d(this);
        }

        /* access modifiers changed from: package-private */
        public boolean c(v vVar) {
            return this.f5856e == vVar;
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return this.f5856e.getLifecycle().b().isAtLeast(m.b.STARTED);
        }

        public void k(@NonNull v vVar, @NonNull m.a aVar) {
            m.b b10 = this.f5856e.getLifecycle().b();
            if (b10 == m.b.DESTROYED) {
                LiveData.this.removeObserver(this.f5860a);
                return;
            }
            m.b bVar = null;
            while (bVar != b10) {
                a(d());
                bVar = b10;
                b10 = this.f5856e.getLifecycle().b();
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        public void run() {
            Object obj;
            synchronized (LiveData.this.mDataLock) {
                obj = LiveData.this.mPendingData;
                LiveData.this.mPendingData = LiveData.NOT_SET;
            }
            LiveData.this.setValue(obj);
        }
    }

    private class b extends LiveData<T>.c {
        b(e0<? super T> e0Var) {
            super(e0Var);
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return true;
        }
    }

    private abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final e0<? super T> f5860a;

        /* renamed from: b  reason: collision with root package name */
        boolean f5861b;

        /* renamed from: c  reason: collision with root package name */
        int f5862c = -1;

        c(e0<? super T> e0Var) {
            this.f5860a = e0Var;
        }

        /* access modifiers changed from: package-private */
        public void a(boolean z10) {
            int i10;
            if (z10 != this.f5861b) {
                this.f5861b = z10;
                LiveData liveData = LiveData.this;
                if (z10) {
                    i10 = 1;
                } else {
                    i10 = -1;
                }
                liveData.changeActiveCounter(i10);
                if (this.f5861b) {
                    LiveData.this.dispatchingValue(this);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
        }

        /* access modifiers changed from: package-private */
        public boolean c(v vVar) {
            return false;
        }

        /* access modifiers changed from: package-private */
        public abstract boolean d();
    }

    public LiveData(T t10) {
        this.mDataLock = new Object();
        this.mObservers = new i0.b<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = t10;
        this.mVersion = 0;
    }

    static void assertMainThread(String str) {
        if (!h0.c.g().b()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }

    private void considerNotify(LiveData<T>.c cVar) {
        if (cVar.f5861b) {
            if (!cVar.d()) {
                cVar.a(false);
                return;
            }
            int i10 = cVar.f5862c;
            int i11 = this.mVersion;
            if (i10 < i11) {
                cVar.f5862c = i11;
                cVar.f5860a.onChanged(this.mData);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void changeActiveCounter(int i10) {
        boolean z10;
        boolean z11;
        int i11 = this.mActiveCount;
        this.mActiveCount = i10 + i11;
        if (!this.mChangingActiveState) {
            this.mChangingActiveState = true;
            while (true) {
                try {
                    int i12 = this.mActiveCount;
                    if (i11 != i12) {
                        if (i11 != 0 || i12 <= 0) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (i11 <= 0 || i12 != 0) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z10) {
                            onActive();
                        } else if (z11) {
                            onInactive();
                        }
                        i11 = i12;
                    } else {
                        return;
                    }
                } finally {
                    this.mChangingActiveState = false;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void dispatchingValue(@Nullable LiveData<T>.c cVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (cVar == null) {
                i0.b<K, V>.d d10 = this.mObservers.d();
                while (d10.hasNext()) {
                    considerNotify((c) ((Map.Entry) d10.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            } else {
                considerNotify(cVar);
                cVar = null;
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    @Nullable
    public T getValue() {
        T t10 = this.mData;
        if (t10 != NOT_SET) {
            return t10;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.size() > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(@NonNull v vVar, @NonNull e0<? super T> e0Var) {
        assertMainThread("observe");
        if (vVar.getLifecycle().b() != m.b.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(vVar, e0Var);
            c g10 = this.mObservers.g(e0Var, lifecycleBoundObserver);
            if (g10 != null && !g10.c(vVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (g10 == null) {
                vVar.getLifecycle().a(lifecycleBoundObserver);
            }
        }
    }

    public void observeForever(@NonNull e0<? super T> e0Var) {
        assertMainThread("observeForever");
        b bVar = new b(e0Var);
        c g10 = this.mObservers.g(e0Var, bVar);
        if (g10 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (g10 == null) {
            bVar.a(true);
        }
    }

    /* access modifiers changed from: protected */
    public void onActive() {
    }

    /* access modifiers changed from: protected */
    public void onInactive() {
    }

    /* access modifiers changed from: protected */
    public void postValue(T t10) {
        boolean z10;
        synchronized (this.mDataLock) {
            if (this.mPendingData == NOT_SET) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.mPendingData = t10;
        }
        if (z10) {
            h0.c.g().c(this.mPostValueRunnable);
        }
    }

    public void removeObserver(@NonNull e0<? super T> e0Var) {
        assertMainThread("removeObserver");
        c h10 = this.mObservers.h(e0Var);
        if (h10 != null) {
            h10.b();
            h10.a(false);
        }
    }

    public void removeObservers(@NonNull v vVar) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<e0<? super T>, LiveData<T>.c>> it = this.mObservers.iterator();
        while (it.hasNext()) {
            Map.Entry next = it.next();
            if (((c) next.getValue()).c(vVar)) {
                removeObserver((e0) next.getKey());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void setValue(T t10) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t10;
        dispatchingValue((LiveData<T>.c) null);
    }

    public LiveData() {
        this.mDataLock = new Object();
        this.mObservers = new i0.b<>();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = -1;
    }
}
