package org.joda.time.format;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.a;
import org.joda.time.f;
import org.joda.time.u;

interface n {
    int estimatePrintedLength();

    void printTo(Appendable appendable, long j10, a aVar, int i10, f fVar, Locale locale) throws IOException;

    void printTo(Appendable appendable, u uVar, Locale locale) throws IOException;
}
