package bo;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import wn.b;
import wn.c;
import wn.l;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J.\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016JB\u0010\f\u001a\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032 \u0010\u000b\u001a\u001c\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\tH&JF\u0010\u0012\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\u0001\"\b\b\u0001\u0010\u000e*\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H&J<\u0010\u0015\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00130\tH'J@\u0010\u0019\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u001e\u0010\u0018\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00170\tH'¨\u0006\u001a"}, d2 = {"Lbo/g;", "", "T", "Lkotlin/reflect/d;", "kClass", "Lwn/c;", "serializer", "", "b", "Lkotlin/Function1;", "", "provider", "e", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "d", "Lwn/l;", "defaultSerializerProvider", "c", "", "Lwn/b;", "defaultDeserializerProvider", "a", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public interface g {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "", "Lwn/c;", "it", "a", "(Ljava/util/List;)Lwn/c;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: bo.g$a$a  reason: collision with other inner class name */
        static final class C0742a extends t implements Function1<List<? extends c<?>>, c<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c<T> f41453l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0742a(c<T> cVar) {
                super(1);
                this.f41453l = cVar;
            }

            @NotNull
            /* renamed from: a */
            public final c<?> invoke(@NotNull List<? extends c<?>> list) {
                return this.f41453l;
            }
        }

        public static <T> void a(@NotNull g gVar, @NotNull d<T> dVar, @NotNull c<T> cVar) {
            gVar.e(dVar, new C0742a(cVar));
        }
    }

    <Base> void a(@NotNull d<Base> dVar, @NotNull Function1<? super String, ? extends b<? extends Base>> function1);

    <T> void b(@NotNull d<T> dVar, @NotNull c<T> cVar);

    <Base> void c(@NotNull d<Base> dVar, @NotNull Function1<? super Base, ? extends l<? super Base>> function1);

    <Base, Sub extends Base> void d(@NotNull d<Base> dVar, @NotNull d<Sub> dVar2, @NotNull c<Sub> cVar);

    <T> void e(@NotNull d<T> dVar, @NotNull Function1<? super List<? extends c<?>>, ? extends c<?>> function1);
}
