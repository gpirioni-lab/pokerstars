package oo;

import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.u;
import ro.h;

public abstract class d implements u, Comparable<u> {
    protected d() {
    }

    public int a(u uVar) {
        if (this == uVar) {
            return 0;
        }
        if (size() == uVar.size()) {
            int size = size();
            int i10 = 0;
            while (i10 < size) {
                if (b(i10) == uVar.b(i10)) {
                    i10++;
                } else {
                    throw new ClassCastException("ReadablePartial objects must have matching field types");
                }
            }
            int size2 = size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (getValue(i11) > uVar.getValue(i11)) {
                    return 1;
                }
                if (getValue(i11) < uVar.getValue(i11)) {
                    return -1;
                }
            }
            return 0;
        }
        throw new ClassCastException("ReadablePartial objects must have matching field types");
    }

    public org.joda.time.d b(int i10) {
        return c(i10, getChronology()).s();
    }

    /* access modifiers changed from: protected */
    public abstract c c(int i10, a aVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (size() != uVar.size()) {
            return false;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (getValue(i10) != uVar.getValue(i10) || b(i10) != uVar.b(i10)) {
                return false;
            }
        }
        return h.a(getChronology(), uVar.getChronology());
    }

    public int hashCode() {
        int size = size();
        int i10 = 157;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = (((i10 * 23) + getValue(i11)) * 23) + b(i11).hashCode();
        }
        return i10 + getChronology().hashCode();
    }
}
