package sj;

import java.util.concurrent.Callable;
import rj.m;
import vj.b;
import xj.e;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile e<Callable<m>, m> f39749a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile e<m, m> f39750b;

    static <T, R> R a(e<T, R> eVar, T t10) {
        try {
            return eVar.apply(t10);
        } catch (Throwable th2) {
            throw b.a(th2);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [xj.e, xj.e<java.util.concurrent.Callable<rj.m>, rj.m>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static rj.m b(xj.e<java.util.concurrent.Callable<rj.m>, rj.m> r0, java.util.concurrent.Callable<rj.m> r1) {
        /*
            java.lang.Object r0 = a(r0, r1)
            rj.m r0 = (rj.m) r0
            if (r0 == 0) goto L_0x0009
            return r0
        L_0x0009:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Scheduler Callable returned null"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sj.a.b(xj.e, java.util.concurrent.Callable):rj.m");
    }

    static m c(Callable<m> callable) {
        try {
            m call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw b.a(th2);
        }
    }

    public static m d(Callable<m> callable) {
        if (callable != null) {
            e<Callable<m>, m> eVar = f39749a;
            if (eVar == null) {
                return c(callable);
            }
            return b(eVar, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static m e(m mVar) {
        if (mVar != null) {
            e eVar = f39750b;
            if (eVar == null) {
                return mVar;
            }
            return (m) a(eVar, mVar);
        }
        throw new NullPointerException("scheduler == null");
    }
}
