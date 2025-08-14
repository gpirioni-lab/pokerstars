package com.urbanairship.reactive;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Predicate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Observable<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    protected final Function<Observer<T>, Subscription> f37704a;

    class a implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f37705a;

        /* renamed from: com.urbanairship.reactive.Observable$a$a  reason: collision with other inner class name */
        class C0653a implements Observer<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37707a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AtomicBoolean f37708b;

            C0653a(Observer observer, AtomicBoolean atomicBoolean) {
                this.f37707a = observer;
                this.f37708b = atomicBoolean;
            }

            public void onCompleted() {
                if (this.f37708b.get()) {
                    this.f37707a.onNext(a.this.f37705a);
                }
                this.f37707a.onCompleted();
            }

            public void onError(@NonNull Exception exc) {
                this.f37707a.onCompleted();
            }

            public void onNext(@NonNull T t10) {
                this.f37707a.onNext(t10);
                this.f37708b.set(false);
            }
        }

        a(Object obj) {
            this.f37705a = obj;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            return Observable.this.subscribe(new C0653a(observer, new AtomicBoolean(true)));
        }
    }

    class b implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Scheduler f37710a;

        class a implements Observer<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SerialSubscription f37712a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Observer f37713b;

            /* renamed from: com.urbanairship.reactive.Observable$b$a$a  reason: collision with other inner class name */
            class C0654a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Object f37715a;

                C0654a(Object obj) {
                    this.f37715a = obj;
                }

                public void run() {
                    if (!a.this.f37712a.isCancelled()) {
                        a.this.f37713b.onNext(this.f37715a);
                    }
                }
            }

            /* renamed from: com.urbanairship.reactive.Observable$b$a$b  reason: collision with other inner class name */
            class C0655b implements Runnable {
                C0655b() {
                }

                public void run() {
                    if (!a.this.f37712a.isCancelled()) {
                        a.this.f37713b.onCompleted();
                    }
                }
            }

            class c implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Exception f37718a;

                c(Exception exc) {
                    this.f37718a = exc;
                }

                public void run() {
                    if (!a.this.f37712a.isCancelled()) {
                        a.this.f37713b.onError(this.f37718a);
                    }
                }
            }

            a(SerialSubscription serialSubscription, Observer observer) {
                this.f37712a = serialSubscription;
                this.f37713b = observer;
            }

            public void onCompleted() {
                b.this.f37710a.schedule(new C0655b());
            }

            public void onError(@NonNull Exception exc) {
                b.this.f37710a.schedule(new c(exc));
            }

            public void onNext(@NonNull T t10) {
                b.this.f37710a.schedule(new C0654a(t10));
            }
        }

        b(Scheduler scheduler) {
            this.f37710a = scheduler;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            SerialSubscription serialSubscription = new SerialSubscription();
            serialSubscription.setSubscription(Observable.this.subscribe(new a(serialSubscription, observer)));
            return serialSubscription;
        }
    }

    class c implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Scheduler f37720a;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CompoundSubscription f37722a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Observer f37723b;

            a(CompoundSubscription compoundSubscription, Observer observer) {
                this.f37722a = compoundSubscription;
                this.f37723b = observer;
            }

            public void run() {
                this.f37722a.add(Observable.this.subscribe(this.f37723b));
            }
        }

        c(Scheduler scheduler) {
            this.f37720a = scheduler;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            CompoundSubscription compoundSubscription = new CompoundSubscription();
            compoundSubscription.add(this.f37720a.schedule(new a(compoundSubscription, observer)));
            return compoundSubscription;
        }
    }

    class d implements Function<Observer<T>, Subscription> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Observable f37726b;

        class a implements Observer<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37727a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AtomicInteger f37728b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ CompoundSubscription f37729c;

            a(Observer observer, AtomicInteger atomicInteger, CompoundSubscription compoundSubscription) {
                this.f37727a = observer;
                this.f37728b = atomicInteger;
                this.f37729c = compoundSubscription;
            }

            public void onCompleted() {
                synchronized (this.f37727a) {
                    if (this.f37728b.incrementAndGet() == 2) {
                        this.f37727a.onCompleted();
                    }
                }
            }

            public void onError(@NonNull Exception exc) {
                synchronized (this.f37727a) {
                    this.f37729c.cancel();
                    this.f37727a.onError(exc);
                }
            }

            public void onNext(@NonNull T t10) {
                synchronized (this.f37727a) {
                    this.f37727a.onNext(t10);
                }
            }
        }

        d(Observable observable) {
            this.f37726b = observable;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            CompoundSubscription compoundSubscription = new CompoundSubscription();
            a aVar = new a(observer, atomicInteger, compoundSubscription);
            compoundSubscription.add(Observable.this.subscribe(aVar));
            compoundSubscription.add(this.f37726b.subscribe(aVar));
            return compoundSubscription;
        }
    }

    class e implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CompoundSubscription f37731a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Observable f37732b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Observable f37733c;

        class a implements Observer<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37734a;

            a(Observer observer) {
                this.f37734a = observer;
            }

            public void onCompleted() {
                e eVar = e.this;
                eVar.f37731a.add(eVar.f37733c.subscribe(this.f37734a));
            }

            public void onError(@NonNull Exception exc) {
                this.f37734a.onError(exc);
            }

            public void onNext(@NonNull T t10) {
                this.f37734a.onNext(t10);
            }
        }

        class b implements Runnable {
            b() {
            }

            public void run() {
                e.this.f37731a.cancel();
            }
        }

        e(CompoundSubscription compoundSubscription, Observable observable, Observable observable2) {
            this.f37731a = compoundSubscription;
            this.f37732b = observable;
            this.f37733c = observable2;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            this.f37731a.add(this.f37732b.subscribe(new a(observer)));
            return Subscription.create(new b());
        }
    }

    class f implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Supplier f37737a;

        f(Supplier supplier) {
            this.f37737a = supplier;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            return ((Observable) this.f37737a.apply()).subscribe(observer);
        }
    }

    class g implements Function<Observer<R>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiFunction f37738a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Observable f37739b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Observable f37740c;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37741a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ r f37742b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ r f37743c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ ArrayList f37744d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ r f37745e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ ArrayList f37746f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ CompoundSubscription f37747g;

            a(Observer observer, r rVar, r rVar2, ArrayList arrayList, r rVar3, ArrayList arrayList2, CompoundSubscription compoundSubscription) {
                this.f37741a = observer;
                this.f37742b = rVar;
                this.f37743c = rVar2;
                this.f37744d = arrayList;
                this.f37745e = rVar3;
                this.f37746f = arrayList2;
                this.f37747g = compoundSubscription;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:17:0x0051, code lost:
                return;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r3 = this;
                    com.urbanairship.reactive.Observer r0 = r3.f37741a
                    monitor-enter(r0)
                    com.urbanairship.reactive.Observable$r r1 = r3.f37742b     // Catch:{ all -> 0x0052 }
                    java.lang.Object r1 = r1.a()     // Catch:{ all -> 0x0052 }
                    java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0052 }
                    boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0052 }
                    if (r1 == 0) goto L_0x0013
                    monitor-exit(r0)     // Catch:{ all -> 0x0052 }
                    return
                L_0x0013:
                    com.urbanairship.reactive.Observable$r r1 = r3.f37743c     // Catch:{ all -> 0x0052 }
                    java.lang.Object r1 = r1.a()     // Catch:{ all -> 0x0052 }
                    java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0052 }
                    boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0052 }
                    if (r1 == 0) goto L_0x0050
                    java.util.ArrayList r1 = r3.f37744d     // Catch:{ all -> 0x0052 }
                    int r1 = r1.size()     // Catch:{ all -> 0x0052 }
                    if (r1 != 0) goto L_0x0050
                    com.urbanairship.reactive.Observable$r r1 = r3.f37745e     // Catch:{ all -> 0x0052 }
                    java.lang.Object r1 = r1.a()     // Catch:{ all -> 0x0052 }
                    java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0052 }
                    boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0052 }
                    if (r1 == 0) goto L_0x0050
                    java.util.ArrayList r1 = r3.f37746f     // Catch:{ all -> 0x0052 }
                    int r1 = r1.size()     // Catch:{ all -> 0x0052 }
                    if (r1 != 0) goto L_0x0050
                    com.urbanairship.reactive.Observable$r r1 = r3.f37742b     // Catch:{ all -> 0x0052 }
                    java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0052 }
                    r1.b(r2)     // Catch:{ all -> 0x0052 }
                    com.urbanairship.reactive.CompoundSubscription r1 = r3.f37747g     // Catch:{ all -> 0x0052 }
                    r1.cancel()     // Catch:{ all -> 0x0052 }
                    com.urbanairship.reactive.Observer r1 = r3.f37741a     // Catch:{ all -> 0x0052 }
                    r1.onCompleted()     // Catch:{ all -> 0x0052 }
                L_0x0050:
                    monitor-exit(r0)     // Catch:{ all -> 0x0052 }
                    return
                L_0x0052:
                    r1 = move-exception
                    monitor-exit(r0)     // Catch:{ all -> 0x0052 }
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.reactive.Observable.g.a.run():void");
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37749a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ArrayList f37750b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ ArrayList f37751c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Runnable f37752d;

            b(Observer observer, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
                this.f37749a = observer;
                this.f37750b = arrayList;
                this.f37751c = arrayList2;
                this.f37752d = runnable;
            }

            public void run() {
                synchronized (this.f37749a) {
                    if (this.f37750b.size() > 0 && this.f37751c.size() > 0) {
                        Object apply = g.this.f37738a.apply(this.f37750b.get(0), this.f37751c.get(0));
                        this.f37750b.remove(0);
                        this.f37751c.remove(0);
                        this.f37749a.onNext(apply);
                        this.f37752d.run();
                    }
                }
            }
        }

        class c extends Subscriber<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37754a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ArrayList f37755b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Runnable f37756c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ r f37757d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Runnable f37758e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ CompoundSubscription f37759f;

            c(Observer observer, ArrayList arrayList, Runnable runnable, r rVar, Runnable runnable2, CompoundSubscription compoundSubscription) {
                this.f37754a = observer;
                this.f37755b = arrayList;
                this.f37756c = runnable;
                this.f37757d = rVar;
                this.f37758e = runnable2;
                this.f37759f = compoundSubscription;
            }

            public void onCompleted() {
                synchronized (this.f37754a) {
                    this.f37757d.b(Boolean.TRUE);
                    this.f37758e.run();
                }
            }

            public void onError(@NonNull Exception exc) {
                synchronized (this.f37754a) {
                    this.f37759f.cancel();
                    this.f37754a.onError(exc);
                }
            }

            public void onNext(@NonNull T t10) {
                synchronized (this.f37754a) {
                    this.f37755b.add(t10);
                    this.f37756c.run();
                }
            }
        }

        class d extends Subscriber<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Observer f37761a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ArrayList f37762b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Runnable f37763c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ r f37764d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Runnable f37765e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ CompoundSubscription f37766f;

            d(Observer observer, ArrayList arrayList, Runnable runnable, r rVar, Runnable runnable2, CompoundSubscription compoundSubscription) {
                this.f37761a = observer;
                this.f37762b = arrayList;
                this.f37763c = runnable;
                this.f37764d = rVar;
                this.f37765e = runnable2;
                this.f37766f = compoundSubscription;
            }

            public void onCompleted() {
                synchronized (this.f37761a) {
                    this.f37764d.b(Boolean.TRUE);
                    this.f37765e.run();
                }
            }

            public void onError(@NonNull Exception exc) {
                synchronized (this.f37761a) {
                    this.f37766f.cancel();
                    this.f37761a.onError(exc);
                }
            }

            public void onNext(@NonNull T t10) {
                synchronized (this.f37761a) {
                    this.f37762b.add(t10);
                    this.f37763c.run();
                }
            }
        }

        g(BiFunction biFunction, Observable observable, Observable observable2) {
            this.f37738a = biFunction;
            this.f37739b = observable;
            this.f37740c = observable2;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<R> observer) {
            CompoundSubscription compoundSubscription = new CompoundSubscription();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = Boolean.FALSE;
            r rVar = new r(bool);
            r rVar2 = new r(bool);
            Observer<R> observer2 = observer;
            a aVar = new a(observer2, new r(bool), rVar, arrayList, rVar2, arrayList2, compoundSubscription);
            ArrayList arrayList3 = arrayList;
            b bVar = new b(observer2, arrayList3, arrayList2, aVar);
            r rVar3 = rVar;
            c cVar = r0;
            a aVar2 = aVar;
            Observable observable = this.f37739b;
            CompoundSubscription compoundSubscription2 = compoundSubscription;
            c cVar2 = new c(observer2, arrayList3, bVar, rVar3, aVar2, compoundSubscription2);
            compoundSubscription.add(observable.subscribe(cVar));
            compoundSubscription.add(this.f37740c.subscribe(new d(observer2, arrayList2, bVar, rVar2, aVar2, compoundSubscription2)));
            return compoundSubscription;
        }
    }

    class h implements Function<Observer<R>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CompoundSubscription f37768a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WeakReference f37769b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function f37770c;

        class a extends Subscriber<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ s f37772a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ SerialSubscription f37773b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Observer f37774c;

            a(s sVar, SerialSubscription serialSubscription, Observer observer) {
                this.f37772a = sVar;
                this.f37773b = serialSubscription;
                this.f37774c = observer;
            }

            public void onCompleted() {
                this.f37772a.d(this.f37773b);
            }

            public void onError(@NonNull Exception exc) {
                h.this.f37768a.cancel();
                this.f37774c.onError(exc);
            }

            public void onNext(@NonNull T t10) {
                if (!h.this.f37768a.isCancelled()) {
                    this.f37772a.c((Observable) h.this.f37770c.apply(t10));
                    return;
                }
                this.f37773b.cancel();
                this.f37772a.d(this.f37773b);
            }
        }

        h(CompoundSubscription compoundSubscription, WeakReference weakReference, Function function) {
            this.f37768a = compoundSubscription;
            this.f37769b = weakReference;
            this.f37770c = function;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<R> observer) {
            s sVar = new s(observer, this.f37768a);
            Observable observable = (Observable) this.f37769b.get();
            if (observable == null) {
                observer.onCompleted();
                return Subscription.empty();
            }
            SerialSubscription serialSubscription = new SerialSubscription();
            this.f37768a.add(serialSubscription);
            serialSubscription.setSubscription(observable.subscribe(new a(sVar, serialSubscription, observer)));
            return this.f37768a;
        }
    }

    class i implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f37776a;

        i(Object obj) {
            this.f37776a = obj;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            observer.onNext(this.f37776a);
            observer.onCompleted();
            return Subscription.empty();
        }
    }

    class j implements Function<Observer<T>, Subscription> {
        j() {
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            observer.onCompleted();
            return Subscription.empty();
        }
    }

    class k implements Function<Observer<T>, Subscription> {
        k() {
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            return Subscription.empty();
        }
    }

    class l implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Exception f37777a;

        l(Exception exc) {
            this.f37777a = exc;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            observer.onError(this.f37777a);
            return Subscription.empty();
        }
    }

    class m implements Function<Observer<T>, Subscription> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Collection f37778a;

        m(Collection collection) {
            this.f37778a = collection;
        }

        @NonNull
        /* renamed from: a */
        public Subscription apply(@NonNull Observer<T> observer) {
            for (Object onNext : this.f37778a) {
                observer.onNext(onNext);
            }
            observer.onCompleted();
            return Subscription.empty();
        }
    }

    class n implements Function<T, Observable<R>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function f37779a;

        n(Function function) {
            this.f37779a = function;
        }

        @NonNull
        /* renamed from: a */
        public Observable<R> apply(@NonNull T t10) {
            return (Observable) this.f37779a.apply(t10);
        }
    }

    class o implements Function<T, Observable<R>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function f37781a;

        o(Function function) {
            this.f37781a = function;
        }

        @NonNull
        /* renamed from: a */
        public Observable<R> apply(@NonNull T t10) {
            return Observable.just(this.f37781a.apply(t10));
        }
    }

    class p implements Function<T, Observable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Predicate f37783a;

        p(Predicate predicate) {
            this.f37783a = predicate;
        }

        @NonNull
        /* renamed from: a */
        public Observable<T> apply(@NonNull T t10) {
            if (this.f37783a.apply(t10)) {
                return Observable.just(t10);
            }
            return Observable.empty();
        }
    }

    class q implements Function<T, Observable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f37785a;

        q(r rVar) {
            this.f37785a = rVar;
        }

        @NonNull
        /* renamed from: a */
        public Observable<T> apply(@NonNull T t10) {
            if (this.f37785a.a() != null && t10.equals(this.f37785a.a())) {
                return Observable.empty();
            }
            this.f37785a.b(t10);
            return Observable.just(t10);
        }
    }

    private static class r<T> {

        /* renamed from: a  reason: collision with root package name */
        private T f37787a;

        r() {
        }

        /* access modifiers changed from: package-private */
        public T a() {
            return this.f37787a;
        }

        /* access modifiers changed from: package-private */
        public void b(T t10) {
            this.f37787a = t10;
        }

        r(T t10) {
            this.f37787a = t10;
        }
    }

    private static class s<T> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Observer<T> f37788a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final CompoundSubscription f37789b;

        /* renamed from: c  reason: collision with root package name */
        private final AtomicInteger f37790c = new AtomicInteger(1);

        class a implements Observer<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SerialSubscription f37791a;

            a(SerialSubscription serialSubscription) {
                this.f37791a = serialSubscription;
            }

            public void onCompleted() {
                s.this.d(this.f37791a);
            }

            public void onError(@NonNull Exception exc) {
                s.this.f37789b.cancel();
                s.this.f37788a.onError(exc);
            }

            public void onNext(@NonNull T t10) {
                s.this.f37788a.onNext(t10);
            }
        }

        s(Observer<T> observer, CompoundSubscription compoundSubscription) {
            this.f37788a = observer;
            this.f37789b = compoundSubscription;
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull Observable<T> observable) {
            this.f37790c.getAndIncrement();
            SerialSubscription serialSubscription = new SerialSubscription();
            serialSubscription.setSubscription(observable.subscribe(new a(serialSubscription)));
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull Subscription subscription) {
            if (this.f37790c.decrementAndGet() == 0) {
                this.f37788a.onCompleted();
                this.f37789b.cancel();
                return;
            }
            this.f37789b.remove(subscription);
        }
    }

    protected Observable() {
        this((Function) null);
    }

    @NonNull
    private <R> Observable<R> a(@NonNull Function<T, Observable<R>> function) {
        return create(new h(new CompoundSubscription(), new WeakReference(this), function));
    }

    @NonNull
    public static <T> Observable<T> concat(@NonNull Observable<T> observable, @NonNull Observable<T> observable2) {
        return create(new e(new CompoundSubscription(), observable, observable2));
    }

    @NonNull
    public static <T> Observable<T> create(@NonNull Function<Observer<T>, Subscription> function) {
        return new Observable<>(function);
    }

    @NonNull
    public static <T> Observable<T> defer(@NonNull Supplier<Observable<T>> supplier) {
        return create(new f(supplier));
    }

    @NonNull
    public static <T> Observable<T> empty() {
        return create(new j());
    }

    @NonNull
    public static <T> Observable<T> error(@NonNull Exception exc) {
        return create(new l(exc));
    }

    @NonNull
    public static <T> Observable<T> from(@NonNull Collection<T> collection) {
        return create(new m(collection));
    }

    @NonNull
    public static <T> Observable<T> just(@NonNull T t10) {
        return create(new i(t10));
    }

    @NonNull
    public static <T> Observable<T> merge(@NonNull Observable<T> observable, @NonNull Observable<T> observable2) {
        return create(new d(observable2));
    }

    @NonNull
    public static <T> Observable<T> never() {
        return create(new k());
    }

    @NonNull
    public static <T, R> Observable<R> zip(@NonNull Observable<T> observable, @NonNull Observable<T> observable2, @NonNull BiFunction<T, T, R> biFunction) {
        return create(new g(biFunction, observable, observable2));
    }

    @NonNull
    public Observable<T> defaultIfEmpty(@NonNull T t10) {
        return create(new a(t10));
    }

    @NonNull
    public Observable<T> distinctUntilChanged() {
        return a(new q(new r()));
    }

    @NonNull
    public Observable<T> filter(@NonNull Predicate<T> predicate) {
        return flatMap(new p(predicate));
    }

    @NonNull
    public <R> Observable<R> flatMap(@NonNull Function<T, Observable<R>> function) {
        return a(new n(function));
    }

    @NonNull
    public <R> Observable<R> map(@NonNull Function<T, R> function) {
        return flatMap(new o(function));
    }

    @NonNull
    public Observable<T> observeOn(@NonNull Scheduler scheduler) {
        return create(new b(scheduler));
    }

    @NonNull
    public Subscription subscribe(@NonNull Observer<T> observer) {
        Function<Observer<T>, Subscription> function = this.f37704a;
        if (function != null) {
            return function.apply(observer);
        }
        return Subscription.empty();
    }

    @NonNull
    public Observable<T> subscribeOn(@NonNull Scheduler scheduler) {
        return create(new c(scheduler));
    }

    protected Observable(@Nullable Function<Observer<T>, Subscription> function) {
        this.f37704a = function;
    }

    @NonNull
    public static <T> Observable<T> merge(@NonNull Collection<Observable<T>> collection) {
        Observable<T> empty = empty();
        for (Observable<T> merge : collection) {
            empty = merge(empty, merge);
        }
        return empty;
    }
}
