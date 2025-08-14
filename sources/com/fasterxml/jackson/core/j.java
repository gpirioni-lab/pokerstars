package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.e;
import com.fasterxml.jackson.core.util.k;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;

public interface j {
    public static final k J = k.a();
    public static final e M = new e(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);

    void a(JsonGenerator jsonGenerator) throws IOException;

    void b(JsonGenerator jsonGenerator) throws IOException;

    void c(JsonGenerator jsonGenerator) throws IOException;

    void d(JsonGenerator jsonGenerator) throws IOException;

    void e(JsonGenerator jsonGenerator) throws IOException;

    void f(JsonGenerator jsonGenerator) throws IOException;

    void g(JsonGenerator jsonGenerator, int i10) throws IOException;

    void h(JsonGenerator jsonGenerator) throws IOException;

    void j(JsonGenerator jsonGenerator, int i10) throws IOException;

    void k(JsonGenerator jsonGenerator) throws IOException;
}
