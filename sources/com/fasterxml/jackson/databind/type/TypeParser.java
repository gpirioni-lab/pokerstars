package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class TypeParser implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final TypeFactory f10507a;

    static final class a extends StringTokenizer {

        /* renamed from: a  reason: collision with root package name */
        protected final String f10508a;

        /* renamed from: b  reason: collision with root package name */
        protected int f10509b;

        /* renamed from: c  reason: collision with root package name */
        protected String f10510c;

        public a(String str) {
            super(str, "<,>", true);
            this.f10508a = str;
        }

        public String a() {
            return this.f10508a;
        }

        public String b() {
            return this.f10508a.substring(this.f10509b);
        }

        public void c(String str) {
            this.f10510c = str;
        }

        public boolean hasMoreTokens() {
            return this.f10510c != null || super.hasMoreTokens();
        }

        public String nextToken() {
            String str = this.f10510c;
            if (str != null) {
                this.f10510c = null;
                return str;
            }
            String nextToken = super.nextToken();
            this.f10509b += nextToken.length();
            return nextToken.trim();
        }
    }

    public TypeParser(TypeFactory typeFactory) {
        this.f10507a = typeFactory;
    }

    /* access modifiers changed from: protected */
    public IllegalArgumentException _problem(a aVar, String str) {
        return new IllegalArgumentException(String.format("Failed to parse type '%s' (remaining: '%s'): %s", new Object[]{aVar.a(), aVar.b(), str}));
    }

    /* access modifiers changed from: protected */
    public Class<?> a(String str, a aVar) {
        try {
            return this.f10507a.m(str);
        } catch (Exception e10) {
            ClassUtil.c0(e10);
            throw _problem(aVar, "Cannot locate class '" + str + "', problem: " + e10.getMessage());
        }
    }

    public JavaType b(String str) throws IllegalArgumentException {
        a aVar = new a(str.trim());
        JavaType c10 = c(aVar);
        if (!aVar.hasMoreTokens()) {
            return c10;
        }
        throw _problem(aVar, "Unexpected tokens after complete type");
    }

    /* access modifiers changed from: protected */
    public JavaType c(a aVar) throws IllegalArgumentException {
        if (aVar.hasMoreTokens()) {
            Class<?> a10 = a(aVar.nextToken(), aVar);
            if (aVar.hasMoreTokens()) {
                String nextToken = aVar.nextToken();
                if ("<".equals(nextToken)) {
                    return this.f10507a._fromClass((b) null, a10, c.d(a10, d(aVar)));
                }
                aVar.c(nextToken);
            }
            return this.f10507a._fromClass((b) null, a10, c.h());
        }
        throw _problem(aVar, "Unexpected end-of-string");
    }

    /* access modifiers changed from: protected */
    public List<JavaType> d(a aVar) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        while (aVar.hasMoreTokens()) {
            arrayList.add(c(aVar));
            if (!aVar.hasMoreTokens()) {
                break;
            }
            String nextToken = aVar.nextToken();
            if (">".equals(nextToken)) {
                return arrayList;
            }
            if (!",".equals(nextToken)) {
                throw _problem(aVar, "Unexpected token '" + nextToken + "', expected ',' or '>')");
            }
        }
        throw _problem(aVar, "Unexpected end-of-string");
    }
}
