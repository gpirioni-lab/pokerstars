package kk;

import ak.e;

public enum b implements e<Object> {
    INSTANCE;

    public static void complete(to.b<?> bVar) {
        bVar.b(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th2, to.b<?> bVar) {
        bVar.b(INSTANCE);
        bVar.onError(th2);
    }

    public void cancel() {
    }

    public void clear() {
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() {
        return null;
    }

    public void request(long j10) {
        c.validate(j10);
    }

    public int requestFusion(int i10) {
        return i10 & 2;
    }

    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
