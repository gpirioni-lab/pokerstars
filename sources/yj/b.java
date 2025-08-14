package yj;

import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicReference;
import nk.a;
import vj.e;

public enum b implements uj.b {
    DISPOSED;

    public static boolean dispose(AtomicReference<uj.b> atomicReference) {
        uj.b andSet;
        uj.b bVar = atomicReference.get();
        b bVar2 = DISPOSED;
        if (bVar == bVar2 || (andSet = atomicReference.getAndSet(bVar2)) == bVar2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(uj.b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean replace(AtomicReference<uj.b> atomicReference, uj.b bVar) {
        uj.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!h.a(atomicReference, bVar2, bVar));
        return true;
    }

    public static void reportDisposableSet() {
        a.p(new e("Disposable already set!"));
    }

    public static boolean set(AtomicReference<uj.b> atomicReference, uj.b bVar) {
        uj.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!h.a(atomicReference, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<uj.b> atomicReference, uj.b bVar) {
        zj.b.d(bVar, "d is null");
        if (h.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<uj.b> atomicReference, uj.b bVar) {
        if (h.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        bVar.dispose();
        return false;
    }

    public static boolean validate(uj.b bVar, uj.b bVar2) {
        if (bVar2 == null) {
            a.p(new NullPointerException("next is null"));
            return false;
        } else if (bVar == null) {
            return true;
        } else {
            bVar2.dispose();
            reportDisposableSet();
            return false;
        }
    }

    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }
}
