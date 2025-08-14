package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.joda.time.a;
import org.joda.time.f;
import org.joda.time.u;

class h implements n {

    /* renamed from: a  reason: collision with root package name */
    private final g f45351a;

    private h(g gVar) {
        this.f45351a = gVar;
    }

    static n a(g gVar) {
        if (gVar == null) {
            return null;
        }
        return new h(gVar);
    }

    public int estimatePrintedLength() {
        return this.f45351a.estimatePrintedLength();
    }

    public void printTo(Appendable appendable, long j10, a aVar, int i10, f fVar, Locale locale) throws IOException {
        Appendable appendable2 = appendable;
        if (appendable2 instanceof StringBuffer) {
            this.f45351a.b((StringBuffer) appendable2, j10, aVar, i10, fVar, locale);
        } else if (appendable2 instanceof Writer) {
            this.f45351a.a((Writer) appendable2, j10, aVar, i10, fVar, locale);
        } else {
            StringBuffer stringBuffer = new StringBuffer(estimatePrintedLength());
            this.f45351a.b(stringBuffer, j10, aVar, i10, fVar, locale);
            appendable.append(stringBuffer);
        }
    }

    public void printTo(Appendable appendable, u uVar, Locale locale) throws IOException {
        if (appendable instanceof StringBuffer) {
            this.f45351a.d((StringBuffer) appendable, uVar, locale);
        } else if (appendable instanceof Writer) {
            this.f45351a.c((Writer) appendable, uVar, locale);
        } else {
            StringBuffer stringBuffer = new StringBuffer(estimatePrintedLength());
            this.f45351a.d(stringBuffer, uVar, locale);
            appendable.append(stringBuffer);
        }
    }
}
