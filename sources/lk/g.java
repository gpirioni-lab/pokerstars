package lk;

import java.io.Serializable;
import rj.l;

public enum g {
    COMPLETE;

    static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;

        /* renamed from: a  reason: collision with root package name */
        final uj.b f39293a;

        a(uj.b bVar) {
            this.f39293a = bVar;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f39293a + "]";
        }
    }

    static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: a  reason: collision with root package name */
        final Throwable f39294a;

        b(Throwable th2) {
            this.f39294a = th2;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return zj.b.c(this.f39294a, ((b) obj).f39294a);
            }
            return false;
        }

        public int hashCode() {
            return this.f39294a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f39294a + "]";
        }
    }

    static final class c implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;

        /* renamed from: a  reason: collision with root package name */
        final to.c f39295a;

        c(to.c cVar) {
            this.f39295a = cVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f39295a + "]";
        }
    }

    public static <T> boolean accept(Object obj, to.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.onComplete();
            return true;
        } else if (obj instanceof b) {
            bVar.onError(((b) obj).f39294a);
            return true;
        } else {
            bVar.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, to.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.onComplete();
            return true;
        } else if (obj instanceof b) {
            bVar.onError(((b) obj).f39294a);
            return true;
        } else if (obj instanceof c) {
            bVar.b(((c) obj).f39295a);
            return false;
        } else {
            bVar.onNext(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(uj.b bVar) {
        return new a(bVar);
    }

    public static Object error(Throwable th2) {
        return new b(th2);
    }

    public static uj.b getDisposable(Object obj) {
        return ((a) obj).f39293a;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).f39294a;
    }

    public static to.c getSubscription(Object obj) {
        return ((c) obj).f39295a;
    }

    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof c;
    }

    public static <T> Object next(T t10) {
        return t10;
    }

    public static Object subscription(to.c cVar) {
        return new c(cVar);
    }

    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, l<? super T> lVar) {
        if (obj == COMPLETE) {
            lVar.onComplete();
            return true;
        } else if (obj instanceof b) {
            lVar.onError(((b) obj).f39294a);
            return true;
        } else {
            lVar.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, l<? super T> lVar) {
        if (obj == COMPLETE) {
            lVar.onComplete();
            return true;
        } else if (obj instanceof b) {
            lVar.onError(((b) obj).f39294a);
            return true;
        } else if (obj instanceof a) {
            lVar.a(((a) obj).f39293a);
            return false;
        } else {
            lVar.onNext(obj);
            return false;
        }
    }
}
