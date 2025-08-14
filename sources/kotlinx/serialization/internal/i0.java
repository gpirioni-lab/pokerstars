package kotlinx.serialization.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/internal/i0;", "T", "Lwn/c;", "", "childSerializers", "()[Lwn/c;", "typeParametersSerializers", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public interface i0<T> extends c<T> {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @NotNull
        public static <T> c<?>[] a(@NotNull i0<T> i0Var) {
            return r1.f43579a;
        }
    }

    @NotNull
    c<?>[] childSerializers();

    @NotNull
    c<?>[] typeParametersSerializers();
}
