package kotlin.reflect.jvm.internal.impl.types;

import bn.n;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import jn.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h;
import pl.m;
import tm.c;

public abstract class b extends g {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull n nVar) {
        super(nVar);
        if (nVar == null) {
            u(0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ void u(int r9) {
        /*
            r0 = 4
            r1 = 3
            r2 = 1
            if (r9 == r2) goto L_0x000c
            if (r9 == r1) goto L_0x000c
            if (r9 == r0) goto L_0x000c
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L_0x000e
        L_0x000c:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        L_0x000e:
            r4 = 2
            if (r9 == r2) goto L_0x0017
            if (r9 == r1) goto L_0x0017
            if (r9 == r0) goto L_0x0017
            r5 = 3
            goto L_0x0018
        L_0x0017:
            r5 = 2
        L_0x0018:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"
            r7 = 0
            if (r9 == r2) goto L_0x002f
            if (r9 == r4) goto L_0x002a
            if (r9 == r1) goto L_0x002f
            if (r9 == r0) goto L_0x002f
            java.lang.String r8 = "storageManager"
            r5[r7] = r8
            goto L_0x0031
        L_0x002a:
            java.lang.String r8 = "classifier"
            r5[r7] = r8
            goto L_0x0031
        L_0x002f:
            r5[r7] = r6
        L_0x0031:
            if (r9 == r2) goto L_0x003f
            if (r9 == r1) goto L_0x003a
            if (r9 == r0) goto L_0x003a
            r5[r2] = r6
            goto L_0x0043
        L_0x003a:
            java.lang.String r6 = "getAdditionalNeighboursInSupertypeGraph"
            r5[r2] = r6
            goto L_0x0043
        L_0x003f:
            java.lang.String r6 = "getBuiltIns"
            r5[r2] = r6
        L_0x0043:
            if (r9 == r2) goto L_0x0054
            if (r9 == r4) goto L_0x0050
            if (r9 == r1) goto L_0x0054
            if (r9 == r0) goto L_0x0054
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L_0x0054
        L_0x0050:
            java.lang.String r6 = "isSameClassifier"
            r5[r4] = r6
        L_0x0054:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L_0x0064
            if (r9 == r1) goto L_0x0064
            if (r9 == r0) goto L_0x0064
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L_0x0069
        L_0x0064:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L_0x0069:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.b.u(int):void");
    }

    /* access modifiers changed from: protected */
    public boolean d(@NotNull h hVar) {
        if (hVar == null) {
            u(2);
        }
        return (hVar instanceof e) && b(v(), hVar);
    }

    /* access modifiers changed from: protected */
    public g0 h() {
        if (ml.h.u0(v())) {
            return null;
        }
        return l().i();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Collection<g0> j(boolean z10) {
        m b10 = v().b();
        if (!(b10 instanceof e)) {
            List emptyList = Collections.emptyList();
            if (emptyList == null) {
                u(3);
            }
            return emptyList;
        }
        f fVar = new f();
        e eVar = (e) b10;
        fVar.add(eVar.n());
        e m02 = eVar.m0();
        if (z10 && m02 != null) {
            fVar.add(m02.n());
        }
        return fVar;
    }

    @NotNull
    public ml.h l() {
        ml.h j10 = c.j(v());
        if (j10 == null) {
            u(1);
        }
        return j10;
    }

    @NotNull
    public abstract e v();
}
