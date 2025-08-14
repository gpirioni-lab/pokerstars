package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.e;
import java.util.HashSet;

public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f9269a;

    /* renamed from: b  reason: collision with root package name */
    protected String f9270b;

    /* renamed from: c  reason: collision with root package name */
    protected String f9271c;

    /* renamed from: d  reason: collision with root package name */
    protected HashSet<String> f9272d;

    private b(Object obj) {
        this.f9269a = obj;
    }

    public static b e(JsonGenerator jsonGenerator) {
        return new b(jsonGenerator);
    }

    public static b f(JsonParser jsonParser) {
        return new b(jsonParser);
    }

    public b a() {
        return new b(this.f9269a);
    }

    public Object b() {
        return this.f9269a;
    }

    public boolean c(String str) throws e {
        String str2 = this.f9270b;
        if (str2 == null) {
            this.f9270b = str;
            return false;
        } else if (str.equals(str2)) {
            return true;
        } else {
            String str3 = this.f9271c;
            if (str3 == null) {
                this.f9271c = str;
                return false;
            } else if (str.equals(str3)) {
                return true;
            } else {
                if (this.f9272d == null) {
                    HashSet<String> hashSet = new HashSet<>(16);
                    this.f9272d = hashSet;
                    hashSet.add(this.f9270b);
                    this.f9272d.add(this.f9271c);
                }
                return !this.f9272d.add(str);
            }
        }
    }

    public void d() {
        this.f9270b = null;
        this.f9271c = null;
        this.f9272d = null;
    }
}
