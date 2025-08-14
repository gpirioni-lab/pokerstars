package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0003\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\r\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016R,\u0010\r\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/internal/s;", "T", "Lkotlinx/serialization/internal/a2;", "kotlinx/serialization/internal/s$a", "b", "()Lkotlinx/serialization/internal/s$a;", "Lkotlin/reflect/d;", "", "key", "Lwn/c;", "a", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "compute", "Lkotlinx/serialization/internal/s$a;", "classValue", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
final class s<T> implements a2<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function1<d<?>, c<T>> f43582a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f43583b = b();

    @Metadata(bv = {}, d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001¨\u0006\u0003"}, d2 = {"kotlinx/serialization/internal/s$a", "Ljava/lang/ClassValue;", "Lkotlinx/serialization/internal/m;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ClassValue<m<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s<T> f43584a;

        a(s<T> sVar) {
            this.f43584a = sVar;
        }
    }

    public s(@NotNull Function1<? super d<?>, ? extends c<T>> function1) {
        this.f43582a = function1;
    }

    private final a b() {
        return new a(this);
    }

    public c<T> a(@NotNull d<Object> dVar) {
        return ((m) this.f43583b.get(bl.a.b(dVar))).f43555a;
    }
}
