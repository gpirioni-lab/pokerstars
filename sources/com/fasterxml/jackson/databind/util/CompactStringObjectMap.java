package com.fasterxml.jackson.databind.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class CompactStringObjectMap implements Serializable {

    /* renamed from: d  reason: collision with root package name */
    private static final CompactStringObjectMap f10555d = new CompactStringObjectMap(1, 0, new Object[4]);
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final int f10556a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10557b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f10558c;

    private CompactStringObjectMap(int i10, int i11, Object[] objArr) {
        this.f10556a = i10;
        this.f10557b = i11;
        this.f10558c = objArr;
    }

    private final Object _find2(String str, int i10, Object obj) {
        if (obj == null) {
            return null;
        }
        int i11 = this.f10556a + 1;
        int i12 = ((i10 >> 1) + i11) << 1;
        Object obj2 = this.f10558c[i12];
        if (str.equals(obj2)) {
            return this.f10558c[i12 + 1];
        }
        if (obj2 != null) {
            int i13 = (i11 + (i11 >> 1)) << 1;
            int i14 = this.f10557b + i13;
            while (i13 < i14) {
                Object obj3 = this.f10558c[i13];
                if (obj3 == str || str.equals(obj3)) {
                    return this.f10558c[i13 + 1];
                }
                i13 += 2;
            }
        }
        return null;
    }

    public static <T> CompactStringObjectMap a(Map<String, T> map) {
        if (map.isEmpty()) {
            return f10555d;
        }
        int d10 = d(map.size());
        int i10 = d10 - 1;
        int i11 = (d10 >> 1) + d10;
        Object[] objArr = new Object[(i11 * 2)];
        int i12 = 0;
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            int hashCode = str.hashCode() & i10;
            int i13 = hashCode + hashCode;
            if (objArr[i13] != null) {
                i13 = ((hashCode >> 1) + d10) << 1;
                if (objArr[i13] != null) {
                    i13 = (i11 << 1) + i12;
                    i12 += 2;
                    if (i13 >= objArr.length) {
                        objArr = Arrays.copyOf(objArr, objArr.length + 4);
                    }
                }
            }
            objArr[i13] = str;
            objArr[i13 + 1] = next.getValue();
        }
        return new CompactStringObjectMap(i10, i12, objArr);
    }

    private static final int d(int i10) {
        if (i10 <= 5) {
            return 8;
        }
        if (i10 <= 12) {
            return 16;
        }
        int i11 = 32;
        while (i11 < i10 + (i10 >> 2)) {
            i11 += i11;
        }
        return i11;
    }

    public Object b(String str) {
        int hashCode = str.hashCode() & this.f10556a;
        int i10 = hashCode << 1;
        Object obj = this.f10558c[i10];
        if (obj == str || str.equals(obj)) {
            return this.f10558c[i10 + 1];
        }
        return _find2(str, hashCode, obj);
    }

    public Object c(String str) {
        int length = this.f10558c.length;
        for (int i10 = 0; i10 < length; i10 += 2) {
            Object obj = this.f10558c[i10];
            if (obj != null && ((String) obj).equalsIgnoreCase(str)) {
                return this.f10558c[i10 + 1];
            }
        }
        return null;
    }

    public List<String> e() {
        int length = this.f10558c.length;
        ArrayList arrayList = new ArrayList(length >> 2);
        for (int i10 = 0; i10 < length; i10 += 2) {
            Object obj = this.f10558c[i10];
            if (obj != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }
}
