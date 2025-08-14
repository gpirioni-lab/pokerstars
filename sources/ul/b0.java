package ul;

import java.lang.annotation.Annotation;
import java.util.List;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class b0 extends p implements em.b0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final z f46586a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Annotation[] f46587b;

    /* renamed from: c  reason: collision with root package name */
    private final String f46588c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f46589d;

    public b0(@NotNull z zVar, @NotNull Annotation[] annotationArr, String str, boolean z10) {
        this.f46586a = zVar;
        this.f46587b = annotationArr;
        this.f46588c = str;
        this.f46589d = z10;
    }

    public boolean C() {
        return false;
    }

    @NotNull
    /* renamed from: O */
    public z getType() {
        return this.f46586a;
    }

    public boolean b() {
        return this.f46589d;
    }

    public f getName() {
        String str = this.f46588c;
        if (str != null) {
            return f.l(str);
        }
        return null;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b0.class.getName());
        sb2.append(": ");
        sb2.append(b() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }

    public e a(@NotNull c cVar) {
        return i.a(this.f46587b, cVar);
    }

    @NotNull
    public List<e> getAnnotations() {
        return i.b(this.f46587b);
    }
}
