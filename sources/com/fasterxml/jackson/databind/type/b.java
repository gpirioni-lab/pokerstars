package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.ArrayList;
import java.util.Iterator;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    protected final b f10514a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<?> f10515b;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<ResolvedRecursiveType> f10516c;

    public b(Class<?> cls) {
        this((b) null, cls);
    }

    public void a(ResolvedRecursiveType resolvedRecursiveType) {
        if (this.f10516c == null) {
            this.f10516c = new ArrayList<>();
        }
        this.f10516c.add(resolvedRecursiveType);
    }

    public b b(Class<?> cls) {
        return new b(this, cls);
    }

    public b c(Class<?> cls) {
        if (this.f10515b == cls) {
            return this;
        }
        for (b bVar = this.f10514a; bVar != null; bVar = bVar.f10514a) {
            if (bVar.f10515b == cls) {
                return bVar;
            }
        }
        return null;
    }

    public void d(JavaType javaType) {
        ArrayList<ResolvedRecursiveType> arrayList = this.f10516c;
        if (arrayList != null) {
            Iterator<ResolvedRecursiveType> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().X(javaType);
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[ClassStack (self-refs: ");
        ArrayList<ResolvedRecursiveType> arrayList = this.f10516c;
        if (arrayList == null) {
            str = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            str = String.valueOf(arrayList.size());
        }
        sb2.append(str);
        sb2.append(')');
        for (b bVar = this; bVar != null; bVar = bVar.f10514a) {
            sb2.append(' ');
            sb2.append(bVar.f10515b.getName());
        }
        sb2.append(']');
        return sb2.toString();
    }

    private b(b bVar, Class<?> cls) {
        this.f10514a = bVar;
        this.f10515b = cls;
    }
}
