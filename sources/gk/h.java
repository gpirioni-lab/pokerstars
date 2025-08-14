package gk;

import bk.c;
import rj.j;
import rj.l;
import zj.b;

public final class h<T> extends j<T> {

    /* renamed from: a  reason: collision with root package name */
    final T[] f38531a;

    static final class a<T> extends c<T> {

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f38532a;

        /* renamed from: b  reason: collision with root package name */
        final T[] f38533b;

        /* renamed from: c  reason: collision with root package name */
        int f38534c;

        /* renamed from: d  reason: collision with root package name */
        boolean f38535d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f38536e;

        a(l<? super T> lVar, T[] tArr) {
            this.f38532a = lVar;
            this.f38533b = tArr;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            T[] tArr = this.f38533b;
            int length = tArr.length;
            for (int i10 = 0; i10 < length && !isDisposed(); i10++) {
                T t10 = tArr[i10];
                if (t10 == null) {
                    l<? super T> lVar = this.f38532a;
                    lVar.onError(new NullPointerException("The " + i10 + "th element is null"));
                    return;
                }
                this.f38532a.onNext(t10);
            }
            if (!isDisposed()) {
                this.f38532a.onComplete();
            }
        }

        public void clear() {
            this.f38534c = this.f38533b.length;
        }

        public void dispose() {
            this.f38536e = true;
        }

        public boolean isDisposed() {
            return this.f38536e;
        }

        public boolean isEmpty() {
            return this.f38534c == this.f38533b.length;
        }

        public T poll() {
            int i10 = this.f38534c;
            T[] tArr = this.f38533b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f38534c = i10 + 1;
            return b.d(tArr[i10], "The array element is null");
        }

        public int requestFusion(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.f38535d = true;
            return 1;
        }
    }

    public h(T[] tArr) {
        this.f38531a = tArr;
    }

    public void w(l<? super T> lVar) {
        a aVar = new a(lVar, this.f38531a);
        lVar.a(aVar);
        if (!aVar.f38535d) {
            aVar.b();
        }
    }
}
