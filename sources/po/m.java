package po;

import org.joda.time.f;
import org.joda.time.l;

class m {

    /* renamed from: a  reason: collision with root package name */
    private final f f45772a;

    /* renamed from: b  reason: collision with root package name */
    private final l f45773b;

    /* renamed from: c  reason: collision with root package name */
    private final int f45774c;

    m(f fVar, l lVar, int i10) {
        this.f45772a = fVar;
        this.f45773b = lVar;
        this.f45774c = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        l lVar = this.f45773b;
        if (lVar == null) {
            if (mVar.f45773b != null) {
                return false;
            }
        } else if (!lVar.equals(mVar.f45773b)) {
            return false;
        }
        if (this.f45774c != mVar.f45774c) {
            return false;
        }
        f fVar = this.f45772a;
        if (fVar == null) {
            if (mVar.f45772a != null) {
                return false;
            }
        } else if (!fVar.equals(mVar.f45772a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        l lVar = this.f45773b;
        int i11 = 0;
        if (lVar == null) {
            i10 = 0;
        } else {
            i10 = lVar.hashCode();
        }
        int i12 = (((i10 + 31) * 31) + this.f45774c) * 31;
        f fVar = this.f45772a;
        if (fVar != null) {
            i11 = fVar.hashCode();
        }
        return i12 + i11;
    }
}
