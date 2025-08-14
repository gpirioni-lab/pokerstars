package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.i0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¨\u0006\u0007"}, d2 = {"T", "", "name", "Lwn/c;", "primitiveSerializer", "Lkotlinx/serialization/descriptors/f;", "a", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class o0 {

    @Metadata(bv = {}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"kotlinx/serialization/internal/o0$a", "Lkotlinx/serialization/internal/i0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/f;", "encoder", "value", "", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c<T> f43562a;

        a(c<T> cVar) {
            this.f43562a = cVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: wn.c<?>[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public wn.c<?>[] childSerializers() {
            /*
                r3 = this;
                r0 = 1
                wn.c[] r0 = new wn.c[r0]
                wn.c<T> r1 = r3.f43562a
                r2 = 0
                r0[r2] = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.o0.a.childSerializers():wn.c[]");
        }

        public T deserialize(@NotNull e eVar) {
            throw new IllegalStateException("unsupported".toString());
        }

        @NotNull
        public f getDescriptor() {
            throw new IllegalStateException("unsupported".toString());
        }

        public void serialize(@NotNull yn.f fVar, T t10) {
            throw new IllegalStateException("unsupported".toString());
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    @NotNull
    public static final <T> f a(@NotNull String str, @NotNull c<T> cVar) {
        return new n0(str, new a(cVar));
    }
}
