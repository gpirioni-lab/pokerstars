package com.pokerstars.mf;

import bl.a;

public final class b3 {
    /* access modifiers changed from: private */
    public static final String b(Object obj) {
        String str;
        Class<?> enclosingClass;
        if (!obj.getClass().isAnonymousClass()) {
            String simpleName = obj.getClass().getSimpleName();
            if (obj instanceof Class) {
                simpleName = ((Class) obj).getSimpleName();
            }
            if (!a.e(obj.getClass()).h()) {
                return simpleName;
            }
            Class<?> enclosingClass2 = obj.getClass().getEnclosingClass();
            if (enclosingClass2 != null) {
                str = enclosingClass2.getSimpleName();
            } else {
                str = "enclosingClass is null and javaClass is not isAnonymousClass";
            }
        } else {
            Class<?> enclosingClass3 = obj.getClass().getEnclosingClass();
            boolean z10 = true;
            if (enclosingClass3 == null || !enclosingClass3.isAnonymousClass()) {
                z10 = false;
            }
            String str2 = null;
            if (z10) {
                Class<?> enclosingClass4 = obj.getClass().getEnclosingClass();
                if (!(enclosingClass4 == null || (enclosingClass = enclosingClass4.getEnclosingClass()) == null)) {
                    str2 = enclosingClass.getSimpleName();
                }
                if (str2 != null) {
                    return str2;
                }
                str = "javaClass is isAnonymousClass and enclosingClass of enclosingClass is null";
            } else {
                Class<?> enclosingClass5 = obj.getClass().getEnclosingClass();
                if (enclosingClass5 != null) {
                    str2 = enclosingClass5.getSimpleName();
                }
                if (str2 != null) {
                    return str2;
                }
                str = "javaClass is isAnonymousClass and enclosingClass is null";
            }
        }
        return str;
    }
}
