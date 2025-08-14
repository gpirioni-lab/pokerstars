package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.h;
import androidx.lifecycle.a1;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import androidx.loader.app.a;
import androidx.loader.content.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

class b extends a {

    /* renamed from: c  reason: collision with root package name */
    static boolean f6028c = false;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final v f6029a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final c f6030b;

    public static class a<D> extends d0<D> implements b.C0087b<D> {

        /* renamed from: b  reason: collision with root package name */
        private final int f6031b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Bundle f6032c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final androidx.loader.content.b<D> f6033d;

        /* renamed from: e  reason: collision with root package name */
        private v f6034e;

        /* renamed from: f  reason: collision with root package name */
        private C0085b<D> f6035f;

        /* renamed from: g  reason: collision with root package name */
        private androidx.loader.content.b<D> f6036g;

        a(int i10, @Nullable Bundle bundle, @NonNull androidx.loader.content.b<D> bVar, @Nullable androidx.loader.content.b<D> bVar2) {
            this.f6031b = i10;
            this.f6032c = bundle;
            this.f6033d = bVar;
            this.f6036g = bVar2;
            bVar.registerListener(i10, this);
        }

        public void a(@NonNull androidx.loader.content.b<D> bVar, @Nullable D d10) {
            if (b.f6028c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(d10);
                return;
            }
            if (b.f6028c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            postValue(d10);
        }

        /* access modifiers changed from: package-private */
        public androidx.loader.content.b<D> b(boolean z10) {
            if (b.f6028c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f6033d.cancelLoad();
            this.f6033d.abandon();
            C0085b<D> bVar = this.f6035f;
            if (bVar != null) {
                removeObserver(bVar);
                if (z10) {
                    bVar.c();
                }
            }
            this.f6033d.unregisterListener(this);
            if ((bVar == null || bVar.b()) && !z10) {
                return this.f6033d;
            }
            this.f6033d.reset();
            return this.f6036g;
        }

        public void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f6031b);
            printWriter.print(" mArgs=");
            printWriter.println(this.f6032c);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f6033d);
            androidx.loader.content.b<D> bVar = this.f6033d;
            bVar.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f6035f != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f6035f);
                C0085b<D> bVar2 = this.f6035f;
                bVar2.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(d().dataToString(getValue()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(hasActiveObservers());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.loader.content.b<D> d() {
            return this.f6033d;
        }

        /* access modifiers changed from: package-private */
        public void e() {
            v vVar = this.f6034e;
            C0085b<D> bVar = this.f6035f;
            if (vVar != null && bVar != null) {
                super.removeObserver(bVar);
                observe(vVar, bVar);
            }
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.loader.content.b<D> f(@NonNull v vVar, @NonNull a.C0084a<D> aVar) {
            C0085b<D> bVar = new C0085b<>(this.f6033d, aVar);
            observe(vVar, bVar);
            C0085b<D> bVar2 = this.f6035f;
            if (bVar2 != null) {
                removeObserver(bVar2);
            }
            this.f6034e = vVar;
            this.f6035f = bVar;
            return this.f6033d;
        }

        /* access modifiers changed from: protected */
        public void onActive() {
            if (b.f6028c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f6033d.startLoading();
        }

        /* access modifiers changed from: protected */
        public void onInactive() {
            if (b.f6028c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f6033d.stopLoading();
        }

        public void removeObserver(@NonNull e0<? super D> e0Var) {
            super.removeObserver(e0Var);
            this.f6034e = null;
            this.f6035f = null;
        }

        public void setValue(D d10) {
            super.setValue(d10);
            androidx.loader.content.b<D> bVar = this.f6036g;
            if (bVar != null) {
                bVar.reset();
                this.f6036g = null;
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f6031b);
            sb2.append(" : ");
            androidx.core.util.b.a(this.f6033d, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b  reason: collision with other inner class name */
    static class C0085b<D> implements e0<D> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final androidx.loader.content.b<D> f6037a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final a.C0084a<D> f6038b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f6039c = false;

        C0085b(@NonNull androidx.loader.content.b<D> bVar, @NonNull a.C0084a<D> aVar) {
            this.f6037a = bVar;
            this.f6038b = aVar;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f6039c);
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f6039c;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (this.f6039c) {
                if (b.f6028c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f6037a);
                }
                this.f6038b.onLoaderReset(this.f6037a);
            }
        }

        public void onChanged(@Nullable D d10) {
            if (b.f6028c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f6037a + ": " + this.f6037a.dataToString(d10));
            }
            this.f6038b.onLoadFinished(this.f6037a, d10);
            this.f6039c = true;
        }

        public String toString() {
            return this.f6038b.toString();
        }
    }

    static class c extends u0 {
        private static final x0.b I = new a();
        private h<a> B = new h<>();
        private boolean C = false;

        static class a implements x0.b {
            a() {
            }

            @NonNull
            public <T extends u0> T create(@NonNull Class<T> cls) {
                return new c();
            }

            public /* synthetic */ u0 create(Class cls, o2.a aVar) {
                return y0.b(this, cls, aVar);
            }
        }

        c() {
        }

        @NonNull
        static c C(a1 a1Var) {
            return (c) new x0(a1Var, I).a(c.class);
        }

        /* access modifiers changed from: package-private */
        public void B() {
            this.C = false;
        }

        /* access modifiers changed from: package-private */
        public <D> a<D> D(int i10) {
            return this.B.f(i10);
        }

        /* access modifiers changed from: package-private */
        public boolean E() {
            return this.C;
        }

        /* access modifiers changed from: package-private */
        public void F() {
            int n10 = this.B.n();
            for (int i10 = 0; i10 < n10; i10++) {
                this.B.o(i10).e();
            }
        }

        /* access modifiers changed from: package-private */
        public void G(int i10, @NonNull a aVar) {
            this.B.k(i10, aVar);
        }

        /* access modifiers changed from: package-private */
        public void H() {
            this.C = true;
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.B.n() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.B.n(); i10++) {
                    a o10 = this.B.o(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.B.j(i10));
                    printWriter.print(": ");
                    printWriter.println(o10.toString());
                    o10.c(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* access modifiers changed from: protected */
        public void onCleared() {
            super.onCleared();
            int n10 = this.B.n();
            for (int i10 = 0; i10 < n10; i10++) {
                this.B.o(i10).b(true);
            }
            this.B.b();
        }
    }

    b(@NonNull v vVar, @NonNull a1 a1Var) {
        this.f6029a = vVar;
        this.f6030b = c.C(a1Var);
    }

    /* JADX INFO: finally extract failed */
    @NonNull
    private <D> androidx.loader.content.b<D> e(int i10, @Nullable Bundle bundle, @NonNull a.C0084a<D> aVar, @Nullable androidx.loader.content.b<D> bVar) {
        try {
            this.f6030b.H();
            androidx.loader.content.b<D> onCreateLoader = aVar.onCreateLoader(i10, bundle);
            if (onCreateLoader != null) {
                if (onCreateLoader.getClass().isMemberClass()) {
                    if (!Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                        throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
                    }
                }
                a aVar2 = new a(i10, bundle, onCreateLoader, bVar);
                if (f6028c) {
                    Log.v("LoaderManager", "  Created new loader " + aVar2);
                }
                this.f6030b.G(i10, aVar2);
                this.f6030b.B();
                return aVar2.f(this.f6029a, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th2) {
            this.f6030b.B();
            throw th2;
        }
    }

    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f6030b.a(str, fileDescriptor, printWriter, strArr);
    }

    @NonNull
    public <D> androidx.loader.content.b<D> c(int i10, @Nullable Bundle bundle, @NonNull a.C0084a<D> aVar) {
        if (this.f6030b.E()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            a D = this.f6030b.D(i10);
            if (f6028c) {
                Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
            }
            if (D == null) {
                return e(i10, bundle, aVar, (androidx.loader.content.b) null);
            }
            if (f6028c) {
                Log.v("LoaderManager", "  Re-using existing loader " + D);
            }
            return D.f(this.f6029a, aVar);
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    public void d() {
        this.f6030b.F();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        androidx.core.util.b.a(this.f6029a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
