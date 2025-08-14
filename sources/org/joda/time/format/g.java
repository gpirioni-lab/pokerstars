package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.joda.time.a;
import org.joda.time.f;
import org.joda.time.u;

public interface g {
    void a(Writer writer, long j10, a aVar, int i10, f fVar, Locale locale) throws IOException;

    void b(StringBuffer stringBuffer, long j10, a aVar, int i10, f fVar, Locale locale);

    void c(Writer writer, u uVar, Locale locale) throws IOException;

    void d(StringBuffer stringBuffer, u uVar, Locale locale);

    int estimatePrintedLength();
}
