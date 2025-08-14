package d2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aA\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"La2/f;", "Ld2/d;", "Lkotlin/Function2;", "Ld2/a;", "Lkotlin/coroutines/d;", "", "", "transform", "a", "(La2/f;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "datastore-preferences-core"}, k = 2, mv = {1, 5, 1})
public final class g {

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Ld2/d;", "it", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {329}, m = "invokeSuspend")
    static final class a extends l implements Function2<d, d<? super d>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f10852q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f10853r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function2<a, d<? super Unit>, Object> f10854s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function2<? super a, ? super d<? super Unit>, ? extends Object> function2, d<? super a> dVar) {
            super(2, dVar);
            this.f10854s = function2;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f10854s, dVar);
            aVar.f10853r = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f10852q;
            if (i10 == 0) {
                u.b(obj);
                a c10 = ((d) this.f10853r).c();
                Function2<a, d<? super Unit>, Object> function2 = this.f10854s;
                this.f10853r = c10;
                this.f10852q = 1;
                if (function2.invoke(c10, this) == f10) {
                    return f10;
                }
                return c10;
            } else if (i10 == 1) {
                a aVar = (a) this.f10853r;
                u.b(obj);
                return aVar;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* renamed from: l */
        public final Object invoke(@NotNull d dVar, d<? super d> dVar2) {
            return ((a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }
    }

    public static final Object a(@NotNull a2.f<d> fVar, @NotNull Function2<? super a, ? super d<? super Unit>, ? extends Object> function2, @NotNull d<? super d> dVar) {
        return fVar.a(new a(function2, (d<? super a>) null), dVar);
    }
}
