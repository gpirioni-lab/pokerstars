package com.google.android.play.integrity.internal;

public final class z implements ac {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f17613a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private volatile ac f17614b;

    /* renamed from: c  reason: collision with root package name */
    private volatile Object f17615c = f17613a;

    private z(ac acVar) {
        this.f17614b = acVar;
    }

    public static ac b(ac acVar) {
        acVar.getClass();
        if (acVar instanceof z) {
            return acVar;
        }
        return new z(acVar);
    }

    public final Object a() {
        Object obj = this.f17615c;
        Object obj2 = f17613a;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f17615c;
                if (obj == obj2) {
                    obj = this.f17614b.a();
                    Object obj3 = this.f17615c;
                    if (obj3 != obj2) {
                        if (obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                    }
                    this.f17615c = obj;
                    this.f17614b = null;
                }
            }
        }
        return obj;
    }
}
