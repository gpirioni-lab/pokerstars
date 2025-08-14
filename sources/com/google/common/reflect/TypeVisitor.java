package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

@ElementTypesAreNonnullByDefault
abstract class TypeVisitor {
    private final Set<Type> visited = Sets.newHashSet();

    TypeVisitor() {
    }

    public final void visit(Type... typeArr) {
        for (TypeVariable typeVariable : typeArr) {
            if (typeVariable != null && this.visited.add(typeVariable)) {
                try {
                    if (typeVariable instanceof TypeVariable) {
                        visitTypeVariable(typeVariable);
                    } else if (typeVariable instanceof WildcardType) {
                        visitWildcardType((WildcardType) typeVariable);
                    } else if (typeVariable instanceof ParameterizedType) {
                        visitParameterizedType(typeVariable);
                    } else if (typeVariable instanceof Class) {
                        visitClass(typeVariable);
                    } else if (typeVariable instanceof GenericArrayType) {
                        visitGenericArrayType(typeVariable);
                    } else {
                        String valueOf = String.valueOf(typeVariable);
                        StringBuilder sb2 = new StringBuilder(valueOf.length() + 14);
                        sb2.append("Unknown type: ");
                        sb2.append(valueOf);
                        throw new AssertionError(sb2.toString());
                    }
                } catch (Throwable th2) {
                    this.visited.remove(typeVariable);
                    throw th2;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void visitClass(Class<?> cls) {
    }

    /* access modifiers changed from: package-private */
    public void visitGenericArrayType(GenericArrayType genericArrayType) {
    }

    /* access modifiers changed from: package-private */
    public void visitParameterizedType(ParameterizedType parameterizedType) {
    }

    /* access modifiers changed from: package-private */
    public void visitTypeVariable(TypeVariable<?> typeVariable) {
    }

    /* access modifiers changed from: package-private */
    public void visitWildcardType(WildcardType wildcardType) {
    }
}
