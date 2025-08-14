package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;

public class MinimalClassNameIdResolver extends ClassNameIdResolver {

    /* renamed from: c  reason: collision with root package name */
    protected final String f10141c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f10142d;

    protected MinimalClassNameIdResolver(JavaType javaType, TypeFactory typeFactory) {
        super(javaType, typeFactory);
        String name = javaType.p().getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf < 0) {
            this.f10141c = "";
            this.f10142d = ".";
            return;
        }
        this.f10142d = name.substring(0, lastIndexOf + 1);
        this.f10141c = name.substring(0, lastIndexOf);
    }

    /* access modifiers changed from: protected */
    public JavaType _typeFromId(String str, DatabindContext databindContext) throws IOException {
        if (str.startsWith(".")) {
            StringBuilder sb2 = new StringBuilder(str.length() + this.f10141c.length());
            if (this.f10141c.length() == 0) {
                sb2.append(str.substring(1));
            } else {
                sb2.append(this.f10141c);
                sb2.append(str);
            }
            str = sb2.toString();
        }
        return super._typeFromId(str, databindContext);
    }

    public String a(Object obj) {
        String name = obj.getClass().getName();
        if (name.startsWith(this.f10142d)) {
            return name.substring(this.f10142d.length() - 1);
        }
        return name;
    }
}
