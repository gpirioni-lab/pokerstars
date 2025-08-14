package lk;

import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicReference;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Throwable f39292a = new a();

    static final class a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        a() {
            super("No further exceptions");
        }

        public Throwable fillInStackTrace() {
            return this;
        }
    }

    public static <T> boolean a(AtomicReference<Throwable> atomicReference, Throwable th2) {
        Throwable th3;
        Throwable th4;
        do {
            th3 = atomicReference.get();
            if (th3 == f39292a) {
                return false;
            }
            if (th3 == null) {
                th4 = th2;
            } else {
                th4 = new vj.a(th3, th2);
            }
        } while (!h.a(atomicReference, th3, th4));
        return true;
    }

    public static <T> Throwable b(AtomicReference<Throwable> atomicReference) {
        Throwable th2 = atomicReference.get();
        Throwable th3 = f39292a;
        if (th2 != th3) {
            return atomicReference.getAndSet(th3);
        }
        return th2;
    }

    public static RuntimeException c(Throwable th2) {
        if (th2 instanceof Error) {
            throw ((Error) th2);
        } else if (th2 instanceof RuntimeException) {
            return (RuntimeException) th2;
        } else {
            return new RuntimeException(th2);
        }
    }
}
