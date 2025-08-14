package s4;

import androidx.annotation.Nullable;
import l4.j0;
import l4.k;
import n4.c;
import n4.l;
import t4.b;
import x4.f;

public class i implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14823a;

    /* renamed from: b  reason: collision with root package name */
    private final a f14824b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f14825c;

    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a forId(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 == 4) {
                return INTERSECT;
            }
            if (i10 != 5) {
                return MERGE;
            }
            return EXCLUDE_INTERSECTIONS;
        }
    }

    public i(String str, a aVar, boolean z10) {
        this.f14823a = str;
        this.f14824b = aVar;
        this.f14825c = z10;
    }

    @Nullable
    public c a(j0 j0Var, k kVar, b bVar) {
        if (j0Var.A()) {
            return new l(this);
        }
        f.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f14824b;
    }

    public String c() {
        return this.f14823a;
    }

    public boolean d() {
        return this.f14825c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f14824b + '}';
    }
}
