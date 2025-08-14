package oo;

import org.joda.convert.ToString;
import org.joda.time.format.k;
import org.joda.time.i;
import org.joda.time.v;

public abstract class e implements v {
    protected e() {
    }

    public int a(i iVar) {
        int e10 = e(iVar);
        if (e10 == -1) {
            return 0;
        }
        return getValue(e10);
    }

    public i b(int i10) {
        return c().b(i10);
    }

    public int[] d() {
        int size = size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = getValue(i10);
        }
        return iArr;
    }

    public int e(i iVar) {
        return c().e(iVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (size() != vVar.size()) {
            return false;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (getValue(i10) != vVar.getValue(i10) || b(i10) != vVar.b(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int size = size();
        int i10 = 17;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = (((i10 * 27) + getValue(i11)) * 27) + b(i11).hashCode();
        }
        return i10;
    }

    public int size() {
        return c().i();
    }

    @ToString
    public String toString() {
        return k.a().e(this);
    }
}
