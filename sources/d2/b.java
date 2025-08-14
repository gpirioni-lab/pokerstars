package d2;

import a2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0007\u001a\u00020\u00022\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Ld2/b;", "La2/f;", "Ld2/d;", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "La2/f;", "delegate", "Lon/f;", "getData", "()Lon/f;", "data", "<init>", "(La2/f;)V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class b implements f<d> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f<d> f10843a;

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Ld2/d;", "it", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {85}, m = "invokeSuspend")
    static final class a extends l implements Function2<d, d<? super d>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f10844q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f10845r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function2<d, d<? super d>, Object> f10846s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function2<? super d, ? super d<? super d>, ? extends Object> function2, d<? super a> dVar) {
            super(2, dVar);
            this.f10846s = function2;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f10846s, dVar);
            aVar.f10845r = obj;
            return aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f10844q;
            if (i10 == 0) {
                u.b(obj);
                Function2<d, d<? super d>, Object> function2 = this.f10846s;
                this.f10844q = 1;
                obj = function2.invoke((d) this.f10845r, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d dVar = (d) obj;
            ((a) dVar).g();
            return dVar;
        }

        /* renamed from: l */
        public final Object invoke(@NotNull d dVar, d<? super d> dVar2) {
            return ((a) create(dVar, dVar2)).invokeSuspend(Unit.f39065a);
        }
    }

    public b(@NotNull f<d> fVar) {
        this.f10843a = fVar;
    }

    public Object a(@NotNull Function2<? super d, ? super d<? super d>, ? extends Object> function2, @NotNull d<? super d> dVar) {
        return this.f10843a.a(new a(function2, (d<? super a>) null), dVar);
    }

    @NotNull
    public on.f<d> getData() {
        return this.f10843a.getData();
    }
}
