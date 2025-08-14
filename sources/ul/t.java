package ul;

import em.b0;
import em.q;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nm.f;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.m1;
import pl.n1;
import sl.a;
import sl.b;
import sl.c;

public abstract class t extends p implements h, v, q {
    public boolean C() {
        return false;
    }

    @NotNull
    /* renamed from: O */
    public l N() {
        return new l(P().getDeclaringClass());
    }

    @NotNull
    public abstract Member P();

    /* access modifiers changed from: protected */
    @NotNull
    public final List<b0> Q(@NotNull Type[] typeArr, @NotNull Annotation[][] annotationArr, boolean z10) {
        int i10;
        String str;
        boolean z11;
        ArrayList arrayList = new ArrayList(typeArr.length);
        List<String> b10 = c.f46590a.b(P());
        if (b10 != null) {
            i10 = b10.size() - typeArr.length;
        } else {
            i10 = 0;
        }
        int length = typeArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            z a10 = z.f46634a.a(typeArr[i11]);
            if (b10 != null) {
                str = (String) z.k0(b10, i11 + i10);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i11 + '+' + i10 + " (name=" + getName() + " type=" + a10 + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (!z10 || i11 != m.K(typeArr)) {
                z11 = false;
            } else {
                z11 = true;
            }
            arrayList.add(new b0(a10, annotationArr[i11], str, z11));
        }
        return arrayList;
    }

    public boolean d() {
        return Modifier.isStatic(getModifiers());
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && Intrinsics.a(P(), ((t) obj).P());
    }

    @NotNull
    public AnnotatedElement getElement() {
        return (AnnotatedElement) P();
    }

    public int getModifiers() {
        return P().getModifiers();
    }

    @NotNull
    public f getName() {
        String name = P().getName();
        f m10 = name != null ? f.m(name) : null;
        return m10 == null ? h.f44064b : m10;
    }

    @NotNull
    public n1 getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return m1.h.f45523c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return m1.e.f45520c;
        }
        if (!Modifier.isProtected(modifiers)) {
            return a.f46419c;
        }
        if (Modifier.isStatic(modifiers)) {
            return c.f46421c;
        }
        return b.f46420c;
    }

    public int hashCode() {
        return P().hashCode();
    }

    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @NotNull
    public String toString() {
        return getClass().getName() + ": " + P();
    }

    public e a(nm.c cVar) {
        Annotation[] declaredAnnotations;
        AnnotatedElement element = getElement();
        if (element == null || (declaredAnnotations = element.getDeclaredAnnotations()) == null) {
            return null;
        }
        return i.a(declaredAnnotations, cVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = ul.i.b((r0 = r0.getDeclaredAnnotations()));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<ul.e> getAnnotations() {
        /*
            r1 = this;
            java.lang.reflect.AnnotatedElement r0 = r1.getElement()
            if (r0 == 0) goto L_0x0012
            java.lang.annotation.Annotation[] r0 = r0.getDeclaredAnnotations()
            if (r0 == 0) goto L_0x0012
            java.util.List r0 = ul.i.b(r0)
            if (r0 != 0) goto L_0x0016
        L_0x0012:
            java.util.List r0 = kotlin.collections.r.j()
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ul.t.getAnnotations():java.util.List");
    }
}
