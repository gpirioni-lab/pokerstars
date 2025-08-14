package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.h;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class JavaUtilCollectionsDeserializers {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f9709a = Arrays.asList(new Object[]{null, null}).getClass();

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?> f9710b;

    /* renamed from: c  reason: collision with root package name */
    private static final Class<?> f9711c;

    /* renamed from: d  reason: collision with root package name */
    private static final Class<?> f9712d;

    /* renamed from: e  reason: collision with root package name */
    private static final Class<?> f9713e;

    /* renamed from: f  reason: collision with root package name */
    private static final Class<?> f9714f;

    /* renamed from: g  reason: collision with root package name */
    private static final Class<?> f9715g;

    private static class JavaUtilCollectionsConverter implements h<Object, Object> {

        /* renamed from: a  reason: collision with root package name */
        private final JavaType f9716a;

        /* renamed from: b  reason: collision with root package name */
        private final int f9717b;

        private void _checkSingleton(int i10) {
            if (i10 != 1) {
                throw new IllegalArgumentException("Can not deserialize Singleton container from " + i10 + " entries");
            }
        }

        public JavaType a(TypeFactory typeFactory) {
            return this.f9716a;
        }

        public JavaType b(TypeFactory typeFactory) {
            return this.f9716a;
        }

        public Object convert(Object obj) {
            if (obj == null) {
                return null;
            }
            switch (this.f9717b) {
                case 1:
                    Set set = (Set) obj;
                    _checkSingleton(set.size());
                    return Collections.singleton(set.iterator().next());
                case 2:
                    List list = (List) obj;
                    _checkSingleton(list.size());
                    return Collections.singletonList(list.get(0));
                case 3:
                    Map map = (Map) obj;
                    _checkSingleton(map.size());
                    Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                case 4:
                    return Collections.unmodifiableSet((Set) obj);
                case 5:
                    return Collections.unmodifiableList((List) obj);
                case 6:
                    return Collections.unmodifiableMap((Map) obj);
                default:
                    return obj;
            }
        }

        private JavaUtilCollectionsConverter(int i10, JavaType javaType) {
            this.f9716a = javaType;
            this.f9717b = i10;
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        Set singleton = Collections.singleton(bool);
        f9710b = singleton.getClass();
        f9713e = Collections.unmodifiableSet(singleton).getClass();
        List singletonList = Collections.singletonList(bool);
        f9711c = singletonList.getClass();
        f9714f = Collections.unmodifiableList(singletonList).getClass();
        Map singletonMap = Collections.singletonMap(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY, "b");
        f9712d = singletonMap.getClass();
        f9715g = Collections.unmodifiableMap(singletonMap).getClass();
    }

    static JavaUtilCollectionsConverter a(int i10, JavaType javaType, Class<?> cls) {
        return new JavaUtilCollectionsConverter(i10, javaType.i(cls));
    }

    public static f<?> b(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        JavaUtilCollectionsConverter javaUtilCollectionsConverter;
        if (javaType.x(f9709a)) {
            javaUtilCollectionsConverter = a(7, javaType, List.class);
        } else if (javaType.x(f9711c)) {
            javaUtilCollectionsConverter = a(2, javaType, List.class);
        } else if (javaType.x(f9710b)) {
            javaUtilCollectionsConverter = a(1, javaType, Set.class);
        } else if (javaType.x(f9714f)) {
            javaUtilCollectionsConverter = a(5, javaType, List.class);
        } else if (!javaType.x(f9713e)) {
            return null;
        } else {
            javaUtilCollectionsConverter = a(4, javaType, Set.class);
        }
        return new StdDelegatingDeserializer(javaUtilCollectionsConverter);
    }

    public static f<?> c(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        JavaUtilCollectionsConverter javaUtilCollectionsConverter;
        if (javaType.x(f9712d)) {
            javaUtilCollectionsConverter = a(3, javaType, Map.class);
        } else if (!javaType.x(f9715g)) {
            return null;
        } else {
            javaUtilCollectionsConverter = a(6, javaType, Map.class);
        }
        return new StdDelegatingDeserializer(javaUtilCollectionsConverter);
    }
}
