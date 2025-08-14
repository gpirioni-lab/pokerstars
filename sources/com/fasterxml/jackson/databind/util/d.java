package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.e;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class d {
    public static Object a(JavaType javaType) {
        Class<?> p10 = javaType.p();
        Class<?> U = ClassUtil.U(p10);
        if (U != null) {
            return ClassUtil.i(U);
        }
        if (javaType.C() || javaType.b()) {
            return n.a.NON_EMPTY;
        }
        if (p10 == String.class) {
            return "";
        }
        if (javaType.K(Date.class)) {
            return new Date(0);
        }
        if (!javaType.K(Calendar.class)) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(0);
        return gregorianCalendar;
    }

    protected static boolean b(e eVar) {
        String D;
        Class<?> e10 = eVar.e();
        if (!e10.isArray() || (D = ClassUtil.D(e10.getComponentType())) == null || !D.contains(".cglib")) {
            return false;
        }
        if (D.startsWith("net.sf.cglib") || D.startsWith("org.hibernate.repackage.cglib") || D.startsWith("org.springframework.cglib")) {
            return true;
        }
        return false;
    }

    protected static boolean c(e eVar) {
        String D = ClassUtil.D(eVar.e());
        if (D == null || !D.startsWith("groovy.lang")) {
            return false;
        }
        return true;
    }

    protected static String d(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char charAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(charAt);
        if (charAt == lowerCase) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        while (true) {
            i10++;
            if (i10 >= length) {
                break;
            }
            char charAt2 = str.charAt(i10);
            char lowerCase2 = Character.toLowerCase(charAt2);
            if (charAt2 == lowerCase2) {
                sb2.append(str, i10, length);
                break;
            }
            sb2.append(lowerCase2);
        }
        return sb2.toString();
    }

    public static String e(e eVar, boolean z10) {
        String d10 = eVar.d();
        String f10 = f(eVar, d10, z10);
        if (f10 == null) {
            return h(eVar, d10, z10);
        }
        return f10;
    }

    public static String f(e eVar, String str, boolean z10) {
        if (!str.startsWith("is")) {
            return null;
        }
        Class<?> e10 = eVar.e();
        if (e10 != Boolean.class && e10 != Boolean.TYPE) {
            return null;
        }
        if (z10) {
            return i(str, 2);
        }
        return d(str, 2);
    }

    public static String g(e eVar, String str, boolean z10) {
        String d10 = eVar.d();
        if (!d10.startsWith(str)) {
            return null;
        }
        if (z10) {
            return i(d10, str.length());
        }
        return d(d10, str.length());
    }

    public static String h(e eVar, String str, boolean z10) {
        if (!str.startsWith("get")) {
            return null;
        }
        if ("getCallbacks".equals(str)) {
            if (b(eVar)) {
                return null;
            }
        } else if ("getMetaClass".equals(str) && c(eVar)) {
            return null;
        }
        if (z10) {
            return i(str, 3);
        }
        return d(str, 3);
    }

    protected static String i(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char charAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(charAt);
        if (charAt == lowerCase) {
            return str.substring(i10);
        }
        int i11 = i10 + 1;
        if (i11 < length && Character.isUpperCase(str.charAt(i11))) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        sb2.append(str, i11, length);
        return sb2.toString();
    }
}
