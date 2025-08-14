package kk;

import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import nk.a;
import vj.e;
import zj.b;

public enum c implements to.c {
    CANCELLED;

    public static boolean cancel(AtomicReference<to.c> atomicReference) {
        to.c andSet;
        to.c cVar = atomicReference.get();
        c cVar2 = CANCELLED;
        if (cVar == cVar2 || (andSet = atomicReference.getAndSet(cVar2)) == cVar2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<to.c> atomicReference, AtomicLong atomicLong, long j10) {
        to.c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.request(j10);
        } else if (validate(j10)) {
            lk.c.a(atomicLong, j10);
            to.c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0);
                if (andSet != 0) {
                    cVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<to.c> atomicReference, AtomicLong atomicLong, to.c cVar) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0);
        if (andSet == 0) {
            return true;
        }
        cVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<to.c> atomicReference, to.c cVar) {
        to.c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == CANCELLED) {
                if (cVar == null) {
                    return false;
                }
                cVar.cancel();
                return false;
            }
        } while (!h.a(atomicReference, cVar2, cVar));
        return true;
    }

    public static void reportMoreProduced(long j10) {
        a.p(new e("More produced than requested: " + j10));
    }

    public static void reportSubscriptionSet() {
        a.p(new e("Subscription already set!"));
    }

    public static boolean set(AtomicReference<to.c> atomicReference, to.c cVar) {
        to.c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == CANCELLED) {
                if (cVar == null) {
                    return false;
                }
                cVar.cancel();
                return false;
            }
        } while (!h.a(atomicReference, cVar2, cVar));
        if (cVar2 == null) {
            return true;
        }
        cVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<to.c> atomicReference, to.c cVar) {
        b.d(cVar, "s is null");
        if (h.a(atomicReference, (Object) null, cVar)) {
            return true;
        }
        cVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(to.c cVar, to.c cVar2) {
        if (cVar2 == null) {
            a.p(new NullPointerException("next is null"));
            return false;
        } else if (cVar == null) {
            return true;
        } else {
            cVar2.cancel();
            reportSubscriptionSet();
            return false;
        }
    }

    public void cancel() {
    }

    public void request(long j10) {
    }

    public static boolean validate(long j10) {
        if (j10 > 0) {
            return true;
        }
        a.p(new IllegalArgumentException("n > 0 required but it was " + j10));
        return false;
    }

    public static boolean setOnce(AtomicReference<to.c> atomicReference, to.c cVar, long j10) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        cVar.request(j10);
        return true;
    }
}
