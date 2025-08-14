package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.databind.cfg.e;
import java.io.Serializable;

public final class j implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final Class<Enum<?>> f10628a;

    /* renamed from: b  reason: collision with root package name */
    private final Enum<?>[] f10629b;

    /* renamed from: c  reason: collision with root package name */
    private final k[] f10630c;

    private j(Class<Enum<?>> cls, k[] kVarArr) {
        this.f10628a = cls;
        this.f10629b = (Enum[]) cls.getEnumConstants();
        this.f10630c = kVarArr;
    }

    public static j a(e<?> eVar, Class<Enum<?>> cls) {
        Class<? extends Enum<?>> n10 = ClassUtil.n(cls);
        Enum[] enumArr = (Enum[]) n10.getEnumConstants();
        if (enumArr != null) {
            String[] k10 = eVar.g().k(n10, enumArr, new String[enumArr.length]);
            k[] kVarArr = new k[enumArr.length];
            int length = enumArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                Enum enumR = enumArr[i10];
                String str = k10[i10];
                if (str == null) {
                    str = enumR.name();
                }
                kVarArr[enumR.ordinal()] = eVar.d(str);
            }
            return new j(cls, kVarArr);
        }
        throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
    }

    public Class<Enum<?>> b() {
        return this.f10628a;
    }

    public k c(Enum<?> enumR) {
        return this.f10630c[enumR.ordinal()];
    }
}
