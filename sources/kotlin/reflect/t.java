package kotlin.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

final class t implements ParameterizedType, Type {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f39182a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f39183b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Type[] f39184c;

    /* synthetic */ class a extends p implements Function1<Type, String> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f39185a = new a();

        a() {
            super(1, v.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @NotNull
        /* renamed from: j */
        public final String invoke(@NotNull Type type) {
            return v.h(type);
        }
    }

    public t(@NotNull Class<?> cls, Type type, @NotNull List<? extends Type> list) {
        this.f39182a = cls;
        this.f39183b = type;
        this.f39184c = (Type[]) list.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (!Intrinsics.a(this.f39182a, parameterizedType.getRawType()) || !Intrinsics.a(this.f39183b, parameterizedType.getOwnerType()) || !Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments())) {
                return false;
            }
            return true;
        }
        return false;
    }

    @NotNull
    public Type[] getActualTypeArguments() {
        return this.f39184c;
    }

    public Type getOwnerType() {
        return this.f39183b;
    }

    @NotNull
    public Type getRawType() {
        return this.f39182a;
    }

    @NotNull
    public String getTypeName() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        Type type = this.f39183b;
        if (type != null) {
            sb2.append(v.h(type));
            sb2.append("$");
            sb2.append(this.f39182a.getSimpleName());
        } else {
            sb2.append(v.h(this.f39182a));
        }
        Type[] typeArr = this.f39184c;
        if (typeArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Appendable unused = m.V(typeArr, sb2, (CharSequence) null, "<", ">", 0, (CharSequence) null, a.f39185a, 50, (Object) null);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int hashCode = this.f39182a.hashCode();
        Type type = this.f39183b;
        return (hashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
