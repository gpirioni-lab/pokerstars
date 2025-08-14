package od;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import cf.b0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.o1;
import ln.c1;
import ln.i;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.u;
import we.p1;

public abstract class b<T> extends RecyclerView.h<b0> implements Filterable {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final List<T> f27568f;

    /* renamed from: g  reason: collision with root package name */
    private Object f27569g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Function1<T, Unit> f27570h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private List<T> f27571i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final boolean f27572j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f27573k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m f27574l;

    private final class a extends h.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<T> f27575a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<T> f27576b;

        public a(@NotNull List<? extends T> list, @NotNull List<? extends T> list2) {
            this.f27575a = list;
            this.f27576b = list2;
        }

        public boolean areContentsTheSame(int i10, int i11) {
            return b.this.H(this.f27575a.get(i10), this.f27576b.get(i11));
        }

        public boolean areItemsTheSame(int i10, int i11) {
            return Intrinsics.a(this.f27575a.get(i10), this.f27576b.get(i11));
        }

        public int getNewListSize() {
            return this.f27576b.size();
        }

        public int getOldListSize() {
            return this.f27575a.size();
        }
    }

    /* renamed from: od.b$b  reason: collision with other inner class name */
    private final class C0406b extends Filter {

        /* renamed from: a  reason: collision with root package name */
        private y1 f27578a;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final AtomicReference<CharSequence> f27579b = new AtomicReference<>();

        @f(c = "com.pokerstars.casinog.adapters.choice.ChoiceAdapter$ChoiceFilter$performFiltering$1", f = "ChoiceAdapter.kt", l = {106}, m = "invokeSuspend")
        /* renamed from: od.b$b$a */
        static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f27581q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ b<T> f27582r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ CharSequence f27583s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ b<T>.b f27584t;

            @f(c = "com.pokerstars.casinog.adapters.choice.ChoiceAdapter$ChoiceFilter$performFiltering$1$1", f = "ChoiceAdapter.kt", l = {}, m = "invokeSuspend")
            /* renamed from: od.b$b$a$a  reason: collision with other inner class name */
            static final class C0407a extends l implements Function2<m0, d<? super Unit>, Object> {

                /* renamed from: q  reason: collision with root package name */
                int f27585q;

                /* renamed from: r  reason: collision with root package name */
                final /* synthetic */ b<T>.b f27586r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ CharSequence f27587s;

                /* renamed from: t  reason: collision with root package name */
                final /* synthetic */ b<T> f27588t;

                /* renamed from: u  reason: collision with root package name */
                final /* synthetic */ List<T> f27589u;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0407a(b<T>.b bVar, CharSequence charSequence, b<T> bVar2, List<? extends T> list, d<? super C0407a> dVar) {
                    super(2, dVar);
                    this.f27586r = bVar;
                    this.f27587s = charSequence;
                    this.f27588t = bVar2;
                    this.f27589u = list;
                }

                @NotNull
                public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                    return new C0407a(this.f27586r, this.f27587s, this.f27588t, this.f27589u, dVar);
                }

                public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                    return ((C0407a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    Object unused = d.f();
                    if (this.f27585q == 0) {
                        u.b(obj);
                        if (Intrinsics.a(this.f27586r.f27579b.get(), this.f27587s)) {
                            this.f27588t.Q(this.f27589u);
                        }
                        return Unit.f39065a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b<T> bVar, CharSequence charSequence, b<T>.b bVar2, d<? super a> dVar) {
                super(2, dVar);
                this.f27582r = bVar;
                this.f27583s = charSequence;
                this.f27584t = bVar2;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new a(this.f27582r, this.f27583s, this.f27584t, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                CharSequence charSequence;
                List list;
                Object f10 = d.f();
                int i10 = this.f27581q;
                if (i10 == 0) {
                    u.b(obj);
                    if (this.f27582r.K()) {
                        charSequence = we.a.f28610a.i(this.f27583s.toString());
                    } else {
                        charSequence = this.f27583s;
                    }
                    if (p1.u(charSequence)) {
                        List F = this.f27582r.f27568f;
                        b<T> bVar = this.f27582r;
                        list = new ArrayList();
                        for (Object next : F) {
                            if (bVar.I(next, charSequence)) {
                                list.add(next);
                            }
                        }
                    } else {
                        list = this.f27582r.f27568f;
                    }
                    k2 c10 = c1.c();
                    C0407a aVar = new C0407a(this.f27584t, this.f27583s, this.f27582r, list, (d<? super C0407a>) null);
                    this.f27581q = 1;
                    if (i.g(c10, aVar, this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        public C0406b() {
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Filter.FilterResults performFiltering(@NotNull CharSequence charSequence) {
            this.f27579b.set(charSequence);
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = r.j();
            filterResults.count = 0;
            y1 y1Var = this.f27578a;
            if (y1Var != null) {
                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f27578a = k.d(n0.a(c1.a()), (CoroutineContext) null, (o0) null, new a(b.this, charSequence, this, (d<? super a>) null), 3, (Object) null);
            return filterResults;
        }

        /* access modifiers changed from: protected */
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        }
    }

    static final class c extends t implements Function0<b<T>.b> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b<T> f27590l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b<T> bVar) {
            super(0);
            this.f27590l = bVar;
        }

        @NotNull
        /* renamed from: b */
        public final b<T>.b invoke() {
            return new C0406b();
        }
    }

    public b(@NotNull List<? extends T> list, Object obj, @NotNull Function1<? super T, Unit> function1) {
        this.f27568f = list;
        this.f27569g = obj;
        this.f27570h = function1;
        Q(list);
        this.f27574l = o.a(new c(this));
    }

    private final b<T>.b J() {
        return (C0406b) this.f27574l.getValue();
    }

    /* access modifiers changed from: private */
    public static final void N(b bVar, Object obj, View view) {
        bVar.f27570h.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void Q(List<? extends T> list) {
        if (L()) {
            this.f27571i = z.V0(list);
            notifyDataSetChanged();
            return;
        }
        h.b(new a(this.f27571i, list)).c(this);
        this.f27571i.clear();
        this.f27571i.addAll(list);
    }

    public abstract boolean H(T t10, T t11);

    public abstract boolean I(T t10, @NotNull CharSequence charSequence);

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f27573k;
    }

    /* access modifiers changed from: protected */
    public boolean L() {
        return this.f27572j;
    }

    /* renamed from: M */
    public void onBindViewHolder(@NotNull b0 b0Var, int i10) {
        boolean z10;
        Object item = getItem(i10);
        ImageView m10 = b0Var.m();
        if (m10 != null) {
            int i11 = 0;
            if (item == null || !Intrinsics.a(item, this.f27569g)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                i11 = 8;
            }
            m10.setVisibility(i11);
        }
        b0Var.itemView.setOnClickListener(new a(this, item));
    }

    @NotNull
    /* renamed from: O */
    public b0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new b0(LayoutInflater.from(viewGroup.getContext()).inflate(o1.item_selection, viewGroup, false));
    }

    public final void P(Object obj) {
        this.f27569g = obj;
    }

    @NotNull
    public Filter getFilter() {
        return J();
    }

    /* access modifiers changed from: protected */
    public final T getItem(int i10) {
        return this.f27571i.get(i10);
    }

    public int getItemCount() {
        return this.f27571i.size();
    }
}
