package org.joda.time.format;

class m implements d, l {

    /* renamed from: a  reason: collision with root package name */
    private final l f45387a;

    private m(l lVar) {
        this.f45387a = lVar;
    }

    static d b(l lVar) {
        if (lVar instanceof f) {
            return ((f) lVar).a();
        }
        if (lVar instanceof d) {
            return (d) lVar;
        }
        if (lVar == null) {
            return null;
        }
        return new m(lVar);
    }

    public int a(e eVar, String str, int i10) {
        return this.f45387a.parseInto(eVar, str, i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return this.f45387a.equals(((m) obj).f45387a);
        }
        return false;
    }

    public int estimateParsedLength() {
        return this.f45387a.estimateParsedLength();
    }

    public int hashCode() {
        return this.f45387a.hashCode();
    }

    public int parseInto(e eVar, CharSequence charSequence, int i10) {
        return this.f45387a.parseInto(eVar, charSequence, i10);
    }
}
