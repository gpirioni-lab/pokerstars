package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.impl.r;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class k extends JsonMappingException {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    private r f9787d;

    /* renamed from: e  reason: collision with root package name */
    private List<l> f9788e;

    public k(JsonParser jsonParser, String str, JsonLocation jsonLocation, r rVar) {
        super((Closeable) jsonParser, str, jsonLocation);
        this.f9787d = rVar;
    }

    public String getMessage() {
        String message = super.getMessage();
        if (this.f9788e == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(message);
        Iterator<l> it = this.f9788e.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append('.');
        return sb2.toString();
    }

    public void q(Object obj, Class<?> cls, JsonLocation jsonLocation) {
        this.f9788e.add(new l(obj, cls, jsonLocation));
    }

    public r r() {
        return this.f9787d;
    }

    public Object s() {
        return this.f9787d.c().f9002c;
    }

    public k(JsonParser jsonParser, String str) {
        super(jsonParser, str);
        this.f9788e = new ArrayList();
    }
}
