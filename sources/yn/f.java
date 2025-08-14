package yn;

import bo.d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0017J\b\u0010\u0004\u001a\u00020\u0002H'J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000eH&J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0010H&J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0012H&J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0014H&J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0016H&J\u0018\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000eH&J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0018H&J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0018H&J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000eH\u0016J+\u0010%\u001a\u00020\u0002\"\u0004\b\u0000\u0010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lyn/f;", "", "", "v", "o", "", "value", "r", "", "h", "", "q", "", "u", "", "B", "", "m", "", "t", "", "g", "", "G", "Lkotlinx/serialization/descriptors/f;", "enumDescriptor", "index", "k", "descriptor", "l", "Lyn/d;", "b", "collectionSize", "j", "T", "Lwn/l;", "serializer", "C", "(Lwn/l;Ljava/lang/Object;)V", "Lbo/d;", "a", "()Lbo/d;", "serializersModule", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public interface f {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @NotNull
        public static d a(@NotNull f fVar, @NotNull kotlinx.serialization.descriptors.f fVar2, int i10) {
            return fVar.b(fVar2);
        }

        public static void b(@NotNull f fVar) {
        }

        public static <T> void c(@NotNull f fVar, @NotNull l<? super T> lVar, T t10) {
            if (lVar.getDescriptor().b()) {
                fVar.C(lVar, t10);
            } else if (t10 == null) {
                fVar.o();
            } else {
                fVar.v();
                fVar.C(lVar, t10);
            }
        }

        public static <T> void d(@NotNull f fVar, @NotNull l<? super T> lVar, T t10) {
            lVar.serialize(fVar, t10);
        }
    }

    void B(int i10);

    <T> void C(@NotNull l<? super T> lVar, T t10);

    void G(@NotNull String str);

    @NotNull
    d a();

    @NotNull
    d b(@NotNull kotlinx.serialization.descriptors.f fVar);

    void g(double d10);

    void h(byte b10);

    @NotNull
    d j(@NotNull kotlinx.serialization.descriptors.f fVar, int i10);

    void k(@NotNull kotlinx.serialization.descriptors.f fVar, int i10);

    @NotNull
    f l(@NotNull kotlinx.serialization.descriptors.f fVar);

    void m(long j10);

    void o();

    void q(short s10);

    void r(boolean z10);

    void t(float f10);

    void u(char c10);

    void v();
}
