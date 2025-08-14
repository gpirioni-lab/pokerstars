package oo;

import java.io.Serializable;
import org.joda.time.e;
import org.joda.time.i;
import org.joda.time.p;
import org.joda.time.s;
import org.joda.time.v;

public abstract class j implements v, Comparable<j>, Serializable {
    private static final long serialVersionUID = 9386874258972L;

    /* renamed from: a  reason: collision with root package name */
    private volatile int f44655a;

    protected j(int i10) {
        this.f44655a = i10;
    }

    protected static int d(s sVar, s sVar2, i iVar) {
        if (sVar != null && sVar2 != null) {
            return iVar.d(e.f(sVar)).d(sVar2.getMillis(), sVar.getMillis());
        }
        throw new IllegalArgumentException("ReadableInstant objects must not be null");
    }

    public int a(i iVar) {
        if (iVar == l()) {
            return m();
        }
        return 0;
    }

    public i b(int i10) {
        if (i10 == 0) {
            return l();
        }
        throw new IndexOutOfBoundsException(String.valueOf(i10));
    }

    public abstract p c();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (vVar.c() == c() && vVar.getValue(0) == m()) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public int compareTo(j jVar) {
        if (jVar.getClass() == getClass()) {
            int m10 = jVar.m();
            int m11 = m();
            if (m11 > m10) {
                return 1;
            }
            if (m11 < m10) {
                return -1;
            }
            return 0;
        }
        throw new ClassCastException(getClass() + " cannot be compared to " + jVar.getClass());
    }

    public int getValue(int i10) {
        if (i10 == 0) {
            return m();
        }
        throw new IndexOutOfBoundsException(String.valueOf(i10));
    }

    public int hashCode() {
        return ((459 + m()) * 27) + l().hashCode();
    }

    public abstract i l();

    /* access modifiers changed from: protected */
    public int m() {
        return this.f44655a;
    }

    public int size() {
        return 1;
    }
}
