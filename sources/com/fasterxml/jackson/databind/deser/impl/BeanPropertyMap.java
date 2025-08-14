package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class BeanPropertyMap implements Iterable<SettableBeanProperty>, Serializable {
    private static final long serialVersionUID = 2;

    /* renamed from: a  reason: collision with root package name */
    protected final boolean f9677a;

    /* renamed from: b  reason: collision with root package name */
    private int f9678b;

    /* renamed from: c  reason: collision with root package name */
    private int f9679c;

    /* renamed from: d  reason: collision with root package name */
    private int f9680d;

    /* renamed from: e  reason: collision with root package name */
    private Object[] f9681e;

    /* renamed from: f  reason: collision with root package name */
    private final SettableBeanProperty[] f9682f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, List<n>> f9683g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, String> f9684h;

    public BeanPropertyMap(boolean z10, Collection<SettableBeanProperty> collection, Map<String, List<n>> map) {
        this.f9677a = z10;
        this.f9682f = (SettableBeanProperty[]) collection.toArray(new SettableBeanProperty[collection.size()]);
        this.f9683g = map;
        this.f9684h = _buildAliasMapping(map);
        i(collection);
    }

    private Map<String, String> _buildAliasMapping(Map<String, List<n>> map) {
        if (map == null || map.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            if (this.f9677a) {
                str = str.toLowerCase();
            }
            for (n c10 : (List) next.getValue()) {
                String c11 = c10.c();
                if (this.f9677a) {
                    c11 = c11.toLowerCase();
                }
                hashMap.put(c11, str);
            }
        }
        return hashMap;
    }

    private final SettableBeanProperty _find2(String str, int i10, Object obj) {
        if (obj == null) {
            return _findWithAlias(this.f9684h.get(str));
        }
        int i11 = this.f9678b + 1;
        int i12 = ((i10 >> 1) + i11) << 1;
        Object obj2 = this.f9681e[i12];
        if (str.equals(obj2)) {
            return (SettableBeanProperty) this.f9681e[i12 + 1];
        }
        if (obj2 != null) {
            int i13 = (i11 + (i11 >> 1)) << 1;
            int i14 = this.f9680d + i13;
            while (i13 < i14) {
                Object obj3 = this.f9681e[i13];
                if (obj3 == str || str.equals(obj3)) {
                    return (SettableBeanProperty) this.f9681e[i13 + 1];
                }
                i13 += 2;
            }
        }
        return _findWithAlias(this.f9684h.get(str));
    }

    private SettableBeanProperty _find2ViaAlias(String str, int i10, Object obj) {
        int i11 = this.f9678b + 1;
        int i12 = ((i10 >> 1) + i11) << 1;
        Object obj2 = this.f9681e[i12];
        if (str.equals(obj2)) {
            return (SettableBeanProperty) this.f9681e[i12 + 1];
        }
        if (obj2 == null) {
            return null;
        }
        int i13 = (i11 + (i11 >> 1)) << 1;
        int i14 = this.f9680d + i13;
        while (i13 < i14) {
            Object obj3 = this.f9681e[i13];
            if (obj3 == str || str.equals(obj3)) {
                return (SettableBeanProperty) this.f9681e[i13 + 1];
            }
            i13 += 2;
        }
        return null;
    }

    private final int _findFromOrdered(SettableBeanProperty settableBeanProperty) {
        int length = this.f9682f.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f9682f[i10] == settableBeanProperty) {
                return i10;
            }
        }
        throw new IllegalStateException("Illegal state: property '" + settableBeanProperty.getName() + "' missing from _propsInOrder");
    }

    private final int _findIndexInHash(String str) {
        int _hashCode = _hashCode(str);
        int i10 = _hashCode << 1;
        if (str.equals(this.f9681e[i10])) {
            return i10 + 1;
        }
        int i11 = this.f9678b + 1;
        int i12 = ((_hashCode >> 1) + i11) << 1;
        if (str.equals(this.f9681e[i12])) {
            return i12 + 1;
        }
        int i13 = (i11 + (i11 >> 1)) << 1;
        int i14 = this.f9680d + i13;
        while (i13 < i14) {
            if (str.equals(this.f9681e[i13])) {
                return i13 + 1;
            }
            i13 += 2;
        }
        return -1;
    }

    private SettableBeanProperty _findWithAlias(String str) {
        if (str == null) {
            return null;
        }
        int _hashCode = _hashCode(str);
        int i10 = _hashCode << 1;
        Object obj = this.f9681e[i10];
        if (str.equals(obj)) {
            return (SettableBeanProperty) this.f9681e[i10 + 1];
        }
        if (obj == null) {
            return null;
        }
        return _find2ViaAlias(str, _hashCode, obj);
    }

    private final int _hashCode(String str) {
        return str.hashCode() & this.f9678b;
    }

    private List<SettableBeanProperty> _properties() {
        ArrayList arrayList = new ArrayList(this.f9679c);
        int length = this.f9681e.length;
        for (int i10 = 1; i10 < length; i10 += 2) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) this.f9681e[i10];
            if (settableBeanProperty != null) {
                arrayList.add(settableBeanProperty);
            }
        }
        return arrayList;
    }

    public static BeanPropertyMap c(Collection<SettableBeanProperty> collection, boolean z10, Map<String, List<n>> map) {
        return new BeanPropertyMap(z10, collection, map);
    }

    private static final int e(int i10) {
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

    /* access modifiers changed from: protected */
    public SettableBeanProperty _rename(SettableBeanProperty settableBeanProperty, m mVar) {
        f<Object> p10;
        if (settableBeanProperty == null) {
            return settableBeanProperty;
        }
        SettableBeanProperty G = settableBeanProperty.G(mVar.c(settableBeanProperty.getName()));
        f<Object> r10 = G.r();
        if (r10 == null || (p10 = r10.p(mVar)) == r10) {
            return G;
        }
        return G.H(p10);
    }

    public BeanPropertyMap b() {
        int length = this.f9681e.length;
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11 += 2) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) this.f9681e[i11];
            if (settableBeanProperty != null) {
                settableBeanProperty.f(i10);
                i10++;
            }
        }
        return this;
    }

    public SettableBeanProperty d(String str) {
        if (str != null) {
            if (this.f9677a) {
                str = str.toLowerCase();
            }
            int hashCode = str.hashCode() & this.f9678b;
            int i10 = hashCode << 1;
            Object obj = this.f9681e[i10];
            if (obj == str || str.equals(obj)) {
                return (SettableBeanProperty) this.f9681e[i10 + 1];
            }
            return _find2(str, hashCode, obj);
        }
        throw new IllegalArgumentException("Cannot pass null property name");
    }

    public SettableBeanProperty[] f() {
        return this.f9682f;
    }

    /* access modifiers changed from: protected */
    public final String g(SettableBeanProperty settableBeanProperty) {
        boolean z10 = this.f9677a;
        String name = settableBeanProperty.getName();
        return z10 ? name.toLowerCase() : name;
    }

    public boolean h() {
        return !this.f9683g.isEmpty();
    }

    /* access modifiers changed from: protected */
    public void i(Collection<SettableBeanProperty> collection) {
        int size = collection.size();
        this.f9679c = size;
        int e10 = e(size);
        this.f9678b = e10 - 1;
        int i10 = (e10 >> 1) + e10;
        Object[] objArr = new Object[(i10 * 2)];
        int i11 = 0;
        for (SettableBeanProperty next : collection) {
            if (next != null) {
                String g10 = g(next);
                int _hashCode = _hashCode(g10);
                int i12 = _hashCode << 1;
                if (objArr[i12] != null) {
                    i12 = ((_hashCode >> 1) + e10) << 1;
                    if (objArr[i12] != null) {
                        i12 = (i10 << 1) + i11;
                        i11 += 2;
                        if (i12 >= objArr.length) {
                            objArr = Arrays.copyOf(objArr, objArr.length + 4);
                        }
                    }
                }
                objArr[i12] = g10;
                objArr[i12 + 1] = next;
            }
        }
        this.f9681e = objArr;
        this.f9680d = i11;
    }

    public Iterator<SettableBeanProperty> iterator() {
        return _properties().iterator();
    }

    public boolean j() {
        return this.f9677a;
    }

    public void k(SettableBeanProperty settableBeanProperty) {
        ArrayList arrayList = new ArrayList(this.f9679c);
        String g10 = g(settableBeanProperty);
        int length = this.f9681e.length;
        boolean z10 = false;
        for (int i10 = 1; i10 < length; i10 += 2) {
            Object[] objArr = this.f9681e;
            SettableBeanProperty settableBeanProperty2 = (SettableBeanProperty) objArr[i10];
            if (settableBeanProperty2 != null) {
                if (z10 || !(z10 = g10.equals(objArr[i10 - 1]))) {
                    arrayList.add(settableBeanProperty2);
                } else {
                    this.f9682f[_findFromOrdered(settableBeanProperty2)] = null;
                }
            }
        }
        if (z10) {
            i(arrayList);
            return;
        }
        throw new NoSuchElementException("No entry '" + settableBeanProperty.getName() + "' found, can't remove");
    }

    public BeanPropertyMap l(m mVar) {
        if (mVar == null || mVar == m.f10636a) {
            return this;
        }
        ArrayList arrayList = new ArrayList(r0);
        for (SettableBeanProperty settableBeanProperty : this.f9682f) {
            if (settableBeanProperty == null) {
                arrayList.add(settableBeanProperty);
            } else {
                arrayList.add(_rename(settableBeanProperty, mVar));
            }
        }
        return new BeanPropertyMap(this.f9677a, arrayList, this.f9683g);
    }

    public void n(SettableBeanProperty settableBeanProperty, SettableBeanProperty settableBeanProperty2) {
        int length = this.f9681e.length;
        for (int i10 = 1; i10 <= length; i10 += 2) {
            Object[] objArr = this.f9681e;
            if (objArr[i10] == settableBeanProperty) {
                objArr[i10] = settableBeanProperty2;
                this.f9682f[_findFromOrdered(settableBeanProperty)] = settableBeanProperty2;
                return;
            }
        }
        throw new NoSuchElementException("No entry '" + settableBeanProperty.getName() + "' found, can't replace");
    }

    public BeanPropertyMap o(boolean z10) {
        if (this.f9677a == z10) {
            return this;
        }
        return new BeanPropertyMap(this, z10);
    }

    public BeanPropertyMap q(SettableBeanProperty settableBeanProperty) {
        String g10 = g(settableBeanProperty);
        int length = this.f9681e.length;
        for (int i10 = 1; i10 < length; i10 += 2) {
            SettableBeanProperty settableBeanProperty2 = (SettableBeanProperty) this.f9681e[i10];
            if (settableBeanProperty2 != null && settableBeanProperty2.getName().equals(g10)) {
                return new BeanPropertyMap(this, settableBeanProperty, i10, _findFromOrdered(settableBeanProperty2));
            }
        }
        return new BeanPropertyMap(this, settableBeanProperty, g10, _hashCode(g10));
    }

    public BeanPropertyMap r(Collection<String> collection) {
        if (collection.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList(r0);
        for (SettableBeanProperty settableBeanProperty : this.f9682f) {
            if (settableBeanProperty != null && !collection.contains(settableBeanProperty.getName())) {
                arrayList.add(settableBeanProperty);
            }
        }
        return new BeanPropertyMap(this.f9677a, arrayList, this.f9683g);
    }

    public int size() {
        return this.f9679c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Properties=[");
        Iterator<SettableBeanProperty> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            SettableBeanProperty next = it.next();
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(next.getName());
            sb2.append('(');
            sb2.append(next.getType());
            sb2.append(')');
            i10 = i11;
        }
        sb2.append(']');
        if (!this.f9683g.isEmpty()) {
            sb2.append("(aliases: ");
            sb2.append(this.f9683g);
            sb2.append(")");
        }
        return sb2.toString();
    }

    private BeanPropertyMap(BeanPropertyMap beanPropertyMap, SettableBeanProperty settableBeanProperty, int i10, int i11) {
        this.f9677a = beanPropertyMap.f9677a;
        this.f9678b = beanPropertyMap.f9678b;
        this.f9679c = beanPropertyMap.f9679c;
        this.f9680d = beanPropertyMap.f9680d;
        this.f9683g = beanPropertyMap.f9683g;
        this.f9684h = beanPropertyMap.f9684h;
        Object[] objArr = beanPropertyMap.f9681e;
        this.f9681e = Arrays.copyOf(objArr, objArr.length);
        SettableBeanProperty[] settableBeanPropertyArr = beanPropertyMap.f9682f;
        SettableBeanProperty[] settableBeanPropertyArr2 = (SettableBeanProperty[]) Arrays.copyOf(settableBeanPropertyArr, settableBeanPropertyArr.length);
        this.f9682f = settableBeanPropertyArr2;
        this.f9681e[i10] = settableBeanProperty;
        settableBeanPropertyArr2[i11] = settableBeanProperty;
    }

    private BeanPropertyMap(BeanPropertyMap beanPropertyMap, SettableBeanProperty settableBeanProperty, String str, int i10) {
        this.f9677a = beanPropertyMap.f9677a;
        this.f9678b = beanPropertyMap.f9678b;
        this.f9679c = beanPropertyMap.f9679c;
        this.f9680d = beanPropertyMap.f9680d;
        this.f9683g = beanPropertyMap.f9683g;
        this.f9684h = beanPropertyMap.f9684h;
        Object[] objArr = beanPropertyMap.f9681e;
        this.f9681e = Arrays.copyOf(objArr, objArr.length);
        SettableBeanProperty[] settableBeanPropertyArr = beanPropertyMap.f9682f;
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = (SettableBeanProperty[]) Arrays.copyOf(settableBeanPropertyArr, length + 1);
        this.f9682f = settableBeanPropertyArr2;
        settableBeanPropertyArr2[length] = settableBeanProperty;
        int i11 = this.f9678b + 1;
        int i12 = i10 << 1;
        Object[] objArr2 = this.f9681e;
        if (objArr2[i12] != null) {
            i12 = ((i10 >> 1) + i11) << 1;
            if (objArr2[i12] != null) {
                int i13 = this.f9680d;
                i12 = ((i11 + (i11 >> 1)) << 1) + i13;
                this.f9680d = i13 + 2;
                if (i12 >= objArr2.length) {
                    this.f9681e = Arrays.copyOf(objArr2, objArr2.length + 4);
                }
            }
        }
        Object[] objArr3 = this.f9681e;
        objArr3[i12] = str;
        objArr3[i12 + 1] = settableBeanProperty;
    }

    protected BeanPropertyMap(BeanPropertyMap beanPropertyMap, boolean z10) {
        this.f9677a = z10;
        this.f9683g = beanPropertyMap.f9683g;
        this.f9684h = beanPropertyMap.f9684h;
        SettableBeanProperty[] settableBeanPropertyArr = beanPropertyMap.f9682f;
        SettableBeanProperty[] settableBeanPropertyArr2 = (SettableBeanProperty[]) Arrays.copyOf(settableBeanPropertyArr, settableBeanPropertyArr.length);
        this.f9682f = settableBeanPropertyArr2;
        i(Arrays.asList(settableBeanPropertyArr2));
    }
}
