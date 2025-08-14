package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.List;

public final class ObjectBuffer {

    /* renamed from: a  reason: collision with root package name */
    private l<Object[]> f10559a;

    /* renamed from: b  reason: collision with root package name */
    private l<Object[]> f10560b;

    /* renamed from: c  reason: collision with root package name */
    private int f10561c;

    /* renamed from: d  reason: collision with root package name */
    private Object[] f10562d;

    /* access modifiers changed from: protected */
    public final void _copyTo(Object obj, int i10, Object[] objArr, int i11) {
        int i12 = 0;
        for (l<Object[]> lVar = this.f10559a; lVar != null; lVar = lVar.b()) {
            Object[] c10 = lVar.c();
            int length = c10.length;
            System.arraycopy(c10, 0, obj, i12, length);
            i12 += length;
        }
        System.arraycopy(objArr, 0, obj, i12, i11);
        int i13 = i12 + i11;
        if (i13 != i10) {
            throw new IllegalStateException("Should have gotten " + i10 + " entries, got " + i13);
        }
    }

    /* access modifiers changed from: protected */
    public void _reset() {
        l<Object[]> lVar = this.f10560b;
        if (lVar != null) {
            this.f10562d = lVar.c();
        }
        this.f10560b = null;
        this.f10559a = null;
        this.f10561c = 0;
    }

    public Object[] a(Object[] objArr) {
        l<Object[]> lVar = new l<>(objArr, (l) null);
        if (this.f10559a == null) {
            this.f10560b = lVar;
            this.f10559a = lVar;
        } else {
            this.f10560b.a(lVar);
            this.f10560b = lVar;
        }
        int length = objArr.length;
        this.f10561c += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    public int b() {
        return this.f10561c;
    }

    public void c(Object[] objArr, int i10, List<Object> list) {
        int i11;
        l<Object[]> lVar = this.f10559a;
        while (true) {
            i11 = 0;
            if (lVar == null) {
                break;
            }
            Object[] c10 = lVar.c();
            int length = c10.length;
            while (i11 < length) {
                list.add(c10[i11]);
                i11++;
            }
            lVar = lVar.b();
        }
        while (i11 < i10) {
            list.add(objArr[i11]);
            i11++;
        }
        _reset();
    }

    public Object[] d(Object[] objArr, int i10) {
        int i11 = this.f10561c + i10;
        Object[] objArr2 = new Object[i11];
        _copyTo(objArr2, i11, objArr, i10);
        _reset();
        return objArr2;
    }

    public <T> T[] e(Object[] objArr, int i10, Class<T> cls) {
        int i11 = this.f10561c + i10;
        T[] tArr = (Object[]) Array.newInstance(cls, i11);
        _copyTo(tArr, i11, objArr, i10);
        _reset();
        return tArr;
    }

    public int f() {
        Object[] objArr = this.f10562d;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public Object[] g() {
        _reset();
        Object[] objArr = this.f10562d;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.f10562d = objArr2;
        return objArr2;
    }

    public Object[] h(Object[] objArr, int i10) {
        _reset();
        Object[] objArr2 = this.f10562d;
        if (objArr2 == null || objArr2.length < i10) {
            this.f10562d = new Object[Math.max(12, i10)];
        }
        System.arraycopy(objArr, 0, this.f10562d, 0, i10);
        return this.f10562d;
    }
}
