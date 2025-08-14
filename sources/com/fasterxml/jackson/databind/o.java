package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.introspect.g;
import java.io.Serializable;

public class o implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final o f10241a;

    /* renamed from: b  reason: collision with root package name */
    public static final o f10242b;

    /* renamed from: c  reason: collision with root package name */
    public static final o f10243c = new o();

    /* renamed from: d  reason: collision with root package name */
    public static final o f10244d = new b();

    /* renamed from: e  reason: collision with root package name */
    public static final o f10245e = new a();
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public static final o f10246f;
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public static final o f10247g;

    public static class a extends c {
        public String e(String str) {
            int length;
            if (str == null || (length = str.length()) == 0) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder((length >> 1) + length);
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char charAt = str.charAt(i11);
                char lowerCase = Character.toLowerCase(charAt);
                if (lowerCase == charAt) {
                    if (i10 > 1) {
                        sb2.insert(sb2.length() - 1, '-');
                    }
                    i10 = 0;
                } else {
                    if (i10 == 0 && i11 > 0) {
                        sb2.append('-');
                    }
                    i10++;
                }
                sb2.append(lowerCase);
            }
            return sb2.toString();
        }
    }

    public static class b extends c {
        public String e(String str) {
            return str.toLowerCase();
        }
    }

    public static abstract class c extends o {
        public String a(com.fasterxml.jackson.databind.cfg.e<?> eVar, g gVar, String str) {
            return e(str);
        }

        public String b(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.c cVar, String str) {
            return e(str);
        }

        public String c(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.e eVar2, String str) {
            return e(str);
        }

        public String d(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.e eVar2, String str) {
            return e(str);
        }

        public abstract String e(String str);
    }

    public static class d extends c {
        public String e(String str) {
            if (str == null) {
                return str;
            }
            int length = str.length();
            StringBuilder sb2 = new StringBuilder(length * 2);
            int i10 = 0;
            boolean z10 = false;
            for (int i11 = 0; i11 < length; i11++) {
                char charAt = str.charAt(i11);
                if (i11 > 0 || charAt != '_') {
                    if (Character.isUpperCase(charAt)) {
                        if (!z10 && i10 > 0 && sb2.charAt(i10 - 1) != '_') {
                            sb2.append('_');
                            i10++;
                        }
                        charAt = Character.toLowerCase(charAt);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sb2.append(charAt);
                    i10++;
                }
            }
            if (i10 > 0) {
                return sb2.toString();
            }
            return str;
        }
    }

    public static class e extends c {
        public String e(String str) {
            char charAt;
            char upperCase;
            if (str == null || str.length() == 0 || (charAt = str.charAt(0)) == (upperCase = Character.toUpperCase(charAt))) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder(str);
            sb2.setCharAt(0, upperCase);
            return sb2.toString();
        }
    }

    static {
        d dVar = new d();
        f10241a = dVar;
        e eVar = new e();
        f10242b = eVar;
        f10246f = dVar;
        f10247g = eVar;
    }

    public String a(com.fasterxml.jackson.databind.cfg.e<?> eVar, g gVar, String str) {
        return str;
    }

    public String b(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.c cVar, String str) {
        return str;
    }

    public String c(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.e eVar2, String str) {
        return str;
    }

    public String d(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.e eVar2, String str) {
        return str;
    }
}
