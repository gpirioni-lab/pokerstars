package org.joda.time.format;

class f implements l {

    /* renamed from: a  reason: collision with root package name */
    private final d f45350a;

    private f(d dVar) {
        this.f45350a = dVar;
    }

    static l b(d dVar) {
        if (dVar instanceof m) {
            return (l) dVar;
        }
        if (dVar == null) {
            return null;
        }
        return new f(dVar);
    }

    /* access modifiers changed from: package-private */
    public d a() {
        return this.f45350a;
    }

    public int estimateParsedLength() {
        return this.f45350a.estimateParsedLength();
    }

    public int parseInto(e eVar, CharSequence charSequence, int i10) {
        return this.f45350a.a(eVar, charSequence.toString(), i10);
    }
}
