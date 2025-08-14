package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lkotlinx/serialization/descriptors/i;", "", "", "toString", "", "hashCode", "<init>", "()V", "a", "b", "Lkotlinx/serialization/descriptors/d;", "Lkotlinx/serialization/descriptors/e;", "Lkotlinx/serialization/descriptors/i$a;", "Lkotlinx/serialization/descriptors/i$b;", "Lkotlinx/serialization/descriptors/j;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class i {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/descriptors/i$a;", "Lkotlinx/serialization/descriptors/i;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class a extends i {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f43442a = new a();

        private a() {
            super((DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/descriptors/i$b;", "Lkotlinx/serialization/descriptors/i;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class b extends i {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f43443a = new b();

        private b() {
            super((DefaultConstructorMarker) null);
        }
    }

    private i() {
    }

    public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @NotNull
    public String toString() {
        return n0.b(getClass()).n();
    }
}
