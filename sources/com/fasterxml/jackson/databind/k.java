package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.format.b;
import java.io.IOException;
import p6.a;

public class k extends JsonFactory {
    private static final long serialVersionUID = -1;

    public k() {
        this((ObjectMapper) null);
    }

    public String h() {
        return "JSON";
    }

    public a i(b bVar) throws IOException {
        if (getClass() == k.class) {
            return j(bVar);
        }
        return null;
    }

    /* renamed from: n */
    public final ObjectMapper g() {
        return (ObjectMapper) this.f9024c;
    }

    public k(ObjectMapper objectMapper) {
        super(objectMapper);
        if (objectMapper == null) {
            l(new ObjectMapper(this));
        }
    }
}
