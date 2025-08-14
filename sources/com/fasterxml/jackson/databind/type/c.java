package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class c implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f10517e;

    /* renamed from: f  reason: collision with root package name */
    private static final JavaType[] f10518f;

    /* renamed from: g  reason: collision with root package name */
    private static final c f10519g;
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final String[] f10520a;

    /* renamed from: b  reason: collision with root package name */
    private final JavaType[] f10521b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f10522c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10523d;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f10524a;

        /* renamed from: b  reason: collision with root package name */
        private final JavaType[] f10525b;

        /* renamed from: c  reason: collision with root package name */
        private final int f10526c;

        public a(Class<?> cls, JavaType[] javaTypeArr, int i10) {
            this.f10524a = cls;
            this.f10525b = javaTypeArr;
            this.f10526c = i10;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f10526c == aVar.f10526c && this.f10524a == aVar.f10524a) {
                JavaType[] javaTypeArr = aVar.f10525b;
                int length = this.f10525b.length;
                if (length == javaTypeArr.length) {
                    for (int i10 = 0; i10 < length; i10++) {
                        if (!this.f10525b[i10].equals(javaTypeArr[i10])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f10526c;
        }

        public String toString() {
            return this.f10524a.getName() + "<>";
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final TypeVariable<?>[] f10527a = AbstractList.class.getTypeParameters();

        /* renamed from: b  reason: collision with root package name */
        private static final TypeVariable<?>[] f10528b = Collection.class.getTypeParameters();

        /* renamed from: c  reason: collision with root package name */
        private static final TypeVariable<?>[] f10529c = Iterable.class.getTypeParameters();

        /* renamed from: d  reason: collision with root package name */
        private static final TypeVariable<?>[] f10530d = List.class.getTypeParameters();

        /* renamed from: e  reason: collision with root package name */
        private static final TypeVariable<?>[] f10531e = ArrayList.class.getTypeParameters();

        /* renamed from: f  reason: collision with root package name */
        private static final TypeVariable<?>[] f10532f = Map.class.getTypeParameters();

        /* renamed from: g  reason: collision with root package name */
        private static final TypeVariable<?>[] f10533g = HashMap.class.getTypeParameters();

        /* renamed from: h  reason: collision with root package name */
        private static final TypeVariable<?>[] f10534h = LinkedHashMap.class.getTypeParameters();

        public static TypeVariable<?>[] a(Class<?> cls) {
            if (cls == Collection.class) {
                return f10528b;
            }
            if (cls == List.class) {
                return f10530d;
            }
            if (cls == ArrayList.class) {
                return f10531e;
            }
            if (cls == AbstractList.class) {
                return f10527a;
            }
            if (cls == Iterable.class) {
                return f10529c;
            }
            return cls.getTypeParameters();
        }

        public static TypeVariable<?>[] b(Class<?> cls) {
            if (cls == Map.class) {
                return f10532f;
            }
            if (cls == HashMap.class) {
                return f10533g;
            }
            if (cls == LinkedHashMap.class) {
                return f10534h;
            }
            return cls.getTypeParameters();
        }
    }

    static {
        String[] strArr = new String[0];
        f10517e = strArr;
        JavaType[] javaTypeArr = new JavaType[0];
        f10518f = javaTypeArr;
        f10519g = new c(strArr, javaTypeArr, (String[]) null);
    }

    private c(String[] strArr, JavaType[] javaTypeArr, String[] strArr2) {
        strArr = strArr == null ? f10517e : strArr;
        this.f10520a = strArr;
        javaTypeArr = javaTypeArr == null ? f10518f : javaTypeArr;
        this.f10521b = javaTypeArr;
        if (strArr.length == javaTypeArr.length) {
            int length = javaTypeArr.length;
            int i10 = 1;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f10521b[i11].hashCode();
            }
            this.f10522c = strArr2;
            this.f10523d = i10;
            return;
        }
        throw new IllegalArgumentException("Mismatching names (" + strArr.length + "), types (" + javaTypeArr.length + ")");
    }

    public static c b(Class<?> cls, JavaType javaType) {
        int i10;
        TypeVariable[] a10 = b.a(cls);
        if (a10 == null) {
            i10 = 0;
        } else {
            i10 = a10.length;
        }
        if (i10 == 1) {
            return new c(new String[]{a10[0].getName()}, new JavaType[]{javaType}, (String[]) null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + i10);
    }

    public static c c(Class<?> cls, JavaType javaType, JavaType javaType2) {
        int i10;
        TypeVariable[] b10 = b.b(cls);
        if (b10 == null) {
            i10 = 0;
        } else {
            i10 = b10.length;
        }
        if (i10 == 2) {
            return new c(new String[]{b10[0].getName(), b10[1].getName()}, new JavaType[]{javaType, javaType2}, (String[]) null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + i10);
    }

    public static c d(Class<?> cls, List<JavaType> list) {
        JavaType[] javaTypeArr;
        if (list == null || list.isEmpty()) {
            javaTypeArr = f10518f;
        } else {
            javaTypeArr = (JavaType[]) list.toArray(new JavaType[list.size()]);
        }
        return e(cls, javaTypeArr);
    }

    public static c e(Class<?> cls, JavaType[] javaTypeArr) {
        String[] strArr;
        String str;
        if (javaTypeArr == null) {
            javaTypeArr = f10518f;
        } else {
            int length = javaTypeArr.length;
            if (length == 1) {
                return b(cls, javaTypeArr[0]);
            }
            if (length == 2) {
                return c(cls, javaTypeArr[0], javaTypeArr[1]);
            }
        }
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f10517e;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i10 = 0; i10 < length2; i10++) {
                strArr[i10] = typeParameters[i10].getName();
            }
        }
        if (strArr.length == javaTypeArr.length) {
            return new c(strArr, javaTypeArr, (String[]) null);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot create TypeBindings for class ");
        sb2.append(cls.getName());
        sb2.append(" with ");
        sb2.append(javaTypeArr.length);
        sb2.append(" type parameter");
        if (javaTypeArr.length == 1) {
            str = "";
        } else {
            str = CmcdHeadersFactory.STREAMING_FORMAT_SS;
        }
        sb2.append(str);
        sb2.append(": class expects ");
        sb2.append(strArr.length);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static c f(Class<?> cls, JavaType javaType) {
        int i10;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null) {
            i10 = 0;
        } else {
            i10 = typeParameters.length;
        }
        if (i10 == 0) {
            return f10519g;
        }
        if (i10 == 1) {
            return new c(new String[]{typeParameters[0].getName()}, new JavaType[]{javaType}, (String[]) null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + i10);
    }

    public static c g(Class<?> cls, JavaType[] javaTypeArr) {
        String str;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            return f10519g;
        }
        if (javaTypeArr == null) {
            javaTypeArr = f10518f;
        }
        int length = typeParameters.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = typeParameters[i10].getName();
        }
        if (length == javaTypeArr.length) {
            return new c(strArr, javaTypeArr, (String[]) null);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot create TypeBindings for class ");
        sb2.append(cls.getName());
        sb2.append(" with ");
        sb2.append(javaTypeArr.length);
        sb2.append(" type parameter");
        if (javaTypeArr.length == 1) {
            str = "";
        } else {
            str = CmcdHeadersFactory.STREAMING_FORMAT_SS;
        }
        sb2.append(str);
        sb2.append(": class expects ");
        sb2.append(length);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static c h() {
        return f10519g;
    }

    public Object a(Class<?> cls) {
        return new a(cls, this.f10521b, this.f10523d);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.F(obj, getClass())) {
            return false;
        }
        c cVar = (c) obj;
        int length = this.f10521b.length;
        if (length != cVar.n()) {
            return false;
        }
        JavaType[] javaTypeArr = cVar.f10521b;
        for (int i10 = 0; i10 < length; i10++) {
            if (!javaTypeArr[i10].equals(this.f10521b[i10])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f10523d;
    }

    public JavaType i(String str) {
        JavaType W;
        int length = this.f10520a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(this.f10520a[i10])) {
                JavaType javaType = this.f10521b[i10];
                if (!(javaType instanceof ResolvedRecursiveType) || (W = ((ResolvedRecursiveType) javaType).W()) == null) {
                    return javaType;
                }
                return W;
            }
        }
        return null;
    }

    public JavaType j(int i10) {
        if (i10 < 0) {
            return null;
        }
        JavaType[] javaTypeArr = this.f10521b;
        if (i10 >= javaTypeArr.length) {
            return null;
        }
        return javaTypeArr[i10];
    }

    public List<JavaType> k() {
        JavaType[] javaTypeArr = this.f10521b;
        if (javaTypeArr.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(javaTypeArr);
    }

    public boolean l(String str) {
        String[] strArr = this.f10522c;
        if (strArr == null) {
            return false;
        }
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (!str.equals(this.f10522c[length]));
        return true;
    }

    public boolean m() {
        return this.f10521b.length == 0;
    }

    public int n() {
        return this.f10521b.length;
    }

    /* access modifiers changed from: protected */
    public JavaType[] o() {
        return this.f10521b;
    }

    public c p(String str) {
        int i10;
        String[] strArr;
        String[] strArr2 = this.f10522c;
        if (strArr2 == null) {
            i10 = 0;
        } else {
            i10 = strArr2.length;
        }
        if (i10 == 0) {
            strArr = new String[1];
        } else {
            strArr = (String[]) Arrays.copyOf(strArr2, i10 + 1);
        }
        strArr[i10] = str;
        return new c(this.f10520a, this.f10521b, strArr);
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        String[] strArr = this.f10520a;
        if (strArr == null || strArr.length == 0) {
            return f10519g;
        }
        return this;
    }

    public String toString() {
        if (this.f10521b.length == 0) {
            return "<>";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('<');
        int length = this.f10521b.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append(this.f10521b[i10].l());
        }
        sb2.append('>');
        return sb2.toString();
    }
}
