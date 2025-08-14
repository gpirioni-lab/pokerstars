package com.urbanairship.reactive;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

public class Subject<T> extends Observable<T> implements Observer<T> {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<Observer<T>> f37802b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private boolean f37803c = false;

    /* renamed from: d  reason: collision with root package name */
    private Exception f37804d;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Observer f37805a;

        a(Observer observer) {
            this.f37805a = observer;
        }

        public void run() {
            if (Subject.this.d()) {
                Subject.this.f37802b.remove(this.f37805a);
            }
        }
    }

    protected Subject() {
    }

    @NonNull
    public static <T> Subject<T> create() {
        return new Subject<>();
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean c() {
        return this.f37804d != null;
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean d() {
        return this.f37802b.size() > 0;
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean e() {
        return this.f37803c;
    }

    public synchronized void onCompleted() {
        this.f37803c = true;
        Iterator it = new ArrayList(this.f37802b).iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onCompleted();
        }
    }

    public synchronized void onError(@NonNull Exception exc) {
        this.f37804d = exc;
        Iterator it = new ArrayList(this.f37802b).iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onError(exc);
        }
    }

    public synchronized void onNext(@NonNull T t10) {
        Iterator it = new ArrayList(this.f37802b).iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onNext(t10);
        }
    }

    @NonNull
    public synchronized Subscription subscribe(@NonNull Observer<T> observer) {
        if (!e() && !c()) {
            this.f37802b.add(observer);
        }
        return Subscription.create(new a(observer));
    }
}
