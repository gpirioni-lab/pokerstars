package q4;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class e {

    /* renamed from: c  reason: collision with root package name */
    public static final e f13909c = new e("COMPOSITION");

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f13910a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private f f13911b;

    public e(String... strArr) {
        this.f13910a = Arrays.asList(strArr);
    }

    private boolean b() {
        List<String> list = this.f13910a;
        return list.get(list.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    public e a(String str) {
        e eVar = new e(this);
        eVar.f13910a.add(str);
        return eVar;
    }

    public boolean c(String str, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (i10 >= this.f13910a.size()) {
            return false;
        }
        if (i10 == this.f13910a.size() - 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = this.f13910a.get(i10);
        if (!str2.equals("**")) {
            if (str2.equals(str) || str2.equals(StyleConstants.SpecialSymbols.WILD_CARD)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if ((z10 || (i10 == this.f13910a.size() - 2 && b())) && z12) {
                return true;
            }
            return false;
        }
        if (z10 || !this.f13910a.get(i10 + 1).equals(str)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            if (i10 == this.f13910a.size() - 2 || (i10 == this.f13910a.size() - 3 && b())) {
                return true;
            }
            return false;
        } else if (z10) {
            return true;
        } else {
            int i11 = i10 + 1;
            if (i11 < this.f13910a.size() - 1) {
                return false;
            }
            return this.f13910a.get(i11).equals(str);
        }
    }

    @Nullable
    public f d() {
        return this.f13911b;
    }

    public int e(String str, int i10) {
        if (f(str)) {
            return 0;
        }
        if (!this.f13910a.get(i10).equals("**")) {
            return 1;
        }
        if (i10 != this.f13910a.size() - 1 && this.f13910a.get(i10 + 1).equals(str)) {
            return 2;
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f13910a.equals(eVar.f13910a)) {
            return false;
        }
        f fVar = this.f13911b;
        f fVar2 = eVar.f13911b;
        if (fVar != null) {
            return fVar.equals(fVar2);
        }
        if (fVar2 == null) {
            return true;
        }
        return false;
    }

    public boolean g(String str, int i10) {
        if (f(str)) {
            return true;
        }
        if (i10 >= this.f13910a.size()) {
            return false;
        }
        if (this.f13910a.get(i10).equals(str) || this.f13910a.get(i10).equals("**") || this.f13910a.get(i10).equals(StyleConstants.SpecialSymbols.WILD_CARD)) {
            return true;
        }
        return false;
    }

    public boolean h(String str, int i10) {
        if (!"__container".equals(str) && i10 >= this.f13910a.size() - 1 && !this.f13910a.get(i10).equals("**")) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        int hashCode = this.f13910a.hashCode() * 31;
        f fVar = this.f13911b;
        if (fVar != null) {
            i10 = fVar.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public e i(f fVar) {
        e eVar = new e(this);
        eVar.f13911b = fVar;
        return eVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f13910a);
        sb2.append(",resolved=");
        sb2.append(this.f13911b != null);
        sb2.append('}');
        return sb2.toString();
    }

    private e(e eVar) {
        this.f13910a = new ArrayList(eVar.f13910a);
        this.f13911b = eVar.f13911b;
    }
}
