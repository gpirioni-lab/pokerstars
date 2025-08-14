package lk;

import rj.l;
import xj.g;

public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final int f39288a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f39289b;

    /* renamed from: c  reason: collision with root package name */
    Object[] f39290c;

    /* renamed from: d  reason: collision with root package name */
    int f39291d;

    /* renamed from: lk.a$a  reason: collision with other inner class name */
    public interface C0685a<T> extends g<T> {
        boolean test(T t10);
    }

    public a(int i10) {
        this.f39288a = i10;
        Object[] objArr = new Object[(i10 + 1)];
        this.f39289b = objArr;
        this.f39290c = objArr;
    }

    public <U> boolean a(l<? super U> lVar) {
        Object[] objArr = this.f39289b;
        int i10 = this.f39288a;
        while (true) {
            int i11 = 0;
            if (objArr == null) {
                return false;
            }
            while (i11 < i10) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    continue;
                    break;
                } else if (g.acceptFull((Object) objArr2, lVar)) {
                    return true;
                } else {
                    i11++;
                }
            }
            objArr = objArr[i10];
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(T r4) {
        /*
            r3 = this;
            int r0 = r3.f39288a
            int r1 = r3.f39291d
            if (r1 != r0) goto L_0x0011
            int r1 = r0 + 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Object[] r2 = r3.f39290c
            r2[r0] = r1
            r3.f39290c = r1
            r1 = 0
        L_0x0011:
            java.lang.Object[] r0 = r3.f39290c
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f39291d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lk.a.b(java.lang.Object):void");
    }

    public void c(C0685a<? super T> aVar) {
        int i10 = this.f39288a;
        for (Object[] objArr = this.f39289b; objArr != null; objArr = objArr[i10]) {
            int i11 = 0;
            while (i11 < i10) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    continue;
                    break;
                } else if (!aVar.test(objArr2)) {
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    public void d(T t10) {
        this.f39289b[0] = t10;
    }
}
