package b5;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u00062\u00020\u0001:\u0003\u0006\u0010\u0011J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0002J\u0014\u0010\u0010\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¨\u0006\u0012"}, d2 = {"Lb5/o;", "", "Lb5/o$c;", "E", "Lb5/o$d;", "key", "a", "(Lb5/o$d;)Lb5/o$c;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "context", "b", "c", "d", "apollo-api"}, k = 1, mv = {1, 5, 1})
public interface o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f8115a = a.f8117a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final o f8116b = k.f8106c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lb5/o$a;", "", "Lb5/o;", "Empty", "Lb5/o;", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f8117a = new a();

        private a() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class b {

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lb5/o;", "acc", "Lb5/o$c;", "element", "a", "(Lb5/o;Lb5/o$c;)Lb5/o;"}, k = 3, mv = {1, 5, 1})
        static final class a extends t implements Function2<o, c, o> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f8118l = new a();

            a() {
                super(2);
            }

            @NotNull
            /* renamed from: a */
            public final o invoke(@NotNull o oVar, @NotNull c cVar) {
                o c10 = oVar.c(cVar.getKey());
                if (c10 == k.f8106c) {
                    return cVar;
                }
                return new h(c10, cVar);
            }
        }

        @NotNull
        public static o a(@NotNull o oVar, @NotNull o oVar2) {
            if (oVar2 == k.f8106c) {
                return oVar;
            }
            return (o) oVar2.fold(oVar, a.f8118l);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lb5/o$c;", "Lb5/o;", "E", "Lb5/o$d;", "key", "a", "(Lb5/o$d;)Lb5/o$c;", "getKey", "()Lb5/o$d;", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public interface c extends o {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class a {
            public static <R> R a(@NotNull c cVar, R r10, @NotNull Function2<? super R, ? super c, ? extends R> function2) {
                return function2.invoke(r10, cVar);
            }

            public static <E extends c> E b(@NotNull c cVar, @NotNull d<E> dVar) {
                if (Intrinsics.a(cVar.getKey(), dVar)) {
                    return cVar;
                }
                return null;
            }

            @NotNull
            public static o c(@NotNull c cVar, @NotNull d<?> dVar) {
                return Intrinsics.a(cVar.getKey(), dVar) ? k.f8106c : cVar;
            }

            @NotNull
            public static o d(@NotNull c cVar, @NotNull o oVar) {
                return b.a(cVar, oVar);
            }
        }

        <E extends c> E a(@NotNull d<E> dVar);

        @NotNull
        d<?> getKey();
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lb5/o$d;", "Lb5/o$c;", "E", "", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public interface d<E extends c> {
    }

    <E extends c> E a(@NotNull d<E> dVar);

    @NotNull
    o b(@NotNull o oVar);

    @NotNull
    o c(@NotNull d<?> dVar);

    <R> R fold(R r10, @NotNull Function2<? super R, ? super c, ? extends R> function2);
}
