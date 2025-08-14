package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

final class a implements GenericArrayType, Type {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Type f39181a;

    public a(@NotNull Type type) {
        this.f39181a = type;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && Intrinsics.a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @NotNull
    public Type getGenericComponentType() {
        return this.f39181a;
    }

    @NotNull
    public String getTypeName() {
        return v.h(this.f39181a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
