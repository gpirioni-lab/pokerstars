package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class w implements WildcardType, Type {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f39189c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final w f39190d = new w((Type) null, (Type) null);

    /* renamed from: a  reason: collision with root package name */
    private final Type f39191a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f39192b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final w a() {
            return w.f39190d;
        }
    }

    public w(Type type, Type type2) {
        this.f39191a = type;
        this.f39192b = type2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
        }
    }

    @NotNull
    public Type[] getLowerBounds() {
        Type type = this.f39192b;
        if (type == null) {
            return new Type[0];
        }
        return new Type[]{type};
    }

    @NotNull
    public String getTypeName() {
        if (this.f39192b != null) {
            return "? super " + v.h(this.f39192b);
        }
        Type type = this.f39191a;
        if (type == null || Intrinsics.a(type, Object.class)) {
            return "?";
        }
        return "? extends " + v.h(this.f39191a);
    }

    @NotNull
    public Type[] getUpperBounds() {
        Type[] typeArr = new Type[1];
        Type type = this.f39191a;
        if (type == null) {
            type = Object.class;
        }
        typeArr[0] = type;
        return typeArr;
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
