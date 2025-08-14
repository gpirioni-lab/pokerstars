package ha;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import com.liveperson.lpappointmentscheduler.views.CustomTextView;
import ga.f;
import ga.j;
import ka.c;
import ka.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0003H\u0016R\"\u0010\u0014\u001a\u00020\u00038\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lha/b;", "Landroidx/recyclerview/widget/o;", "Lka/c;", "Lha/b$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "H", "holder", "position", "", "G", "I", "f", "Lha/b$a;", "F", "()Lha/b$a;", "J", "(Lha/b$a;)V", "selectedViewHolder", "Lka/e;", "g", "Lka/e;", "lpAppointmentInfo", "<init>", "(Lka/e;)V", "a", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class b extends o<c, a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public a f26041f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final e f26042g;

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lha/b$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lka/c;", "item", "Lka/e;", "lpAppointmentInfo", "", "m", "p", "n", "", "d", "Z", "o", "()Z", "setItemSelected", "(Z)V", "isItemSelected", "Lia/a;", "e", "Lia/a;", "getBinding", "()Lia/a;", "binding", "<init>", "(Lia/a;)V", "f", "a", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends RecyclerView.f0 {

        /* renamed from: f  reason: collision with root package name */
        public static final C0370a f26043f = new C0370a((DefaultConstructorMarker) null);

        /* renamed from: d  reason: collision with root package name */
        private boolean f26044d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final ia.a f26045e;

        @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lha/b$a$a;", "", "Landroid/view/ViewGroup;", "parent", "Lha/b$a;", "a", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
        /* renamed from: ha.b$a$a  reason: collision with other inner class name */
        public static final class C0370a {
            private C0370a() {
            }

            public /* synthetic */ C0370a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a a(@NotNull ViewGroup viewGroup) {
                return new a(ia.a.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false), (DefaultConstructorMarker) null);
            }
        }

        public /* synthetic */ a(ia.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar);
        }

        public final void m(@NotNull c cVar, @NotNull e eVar) {
            String str;
            boolean z10;
            c f10 = eVar.f();
            if (eVar.h()) {
                this.f26045e.f26093e.setVisibility(8);
                this.f26045e.f26090b.setVisibility(8);
            } else {
                this.f26045e.f26093e.setText(String.valueOf(cVar.f()));
                String a10 = cVar.a();
                if (a10 == null || a10.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f26045e.f26090b.setVisibility(8);
                } else {
                    this.f26045e.f26090b.setText(cVar.a().toString());
                }
            }
            String string = this.itemView.getContext().getString(j.f25390c);
            StringBuilder sb2 = new StringBuilder();
            la.a aVar = la.a.f26490b;
            sb2.append(aVar.f(cVar.e(), string, this.itemView.getContext()));
            if (cVar.b() > 0) {
                str = " - " + aVar.f(cVar.b(), string, this.itemView.getContext());
            } else {
                str = "";
            }
            sb2.append(str);
            this.f26045e.f26092d.setText(sb2.toString());
            if (eVar.g() && eVar.h()) {
                d dVar = new d();
                dVar.n(this.f26045e.b());
                dVar.M(this.f26045e.f26092d.getId(), 0.5f);
                dVar.i(this.f26045e.b());
            }
            if (eVar.g()) {
                this.f26045e.f26091c.setVisibility(8);
            } else {
                eVar.d().a(this.f26045e.f26091c, cVar.d());
            }
            if (f10 != null && Intrinsics.a(f10, cVar)) {
                p();
                this.f26044d = true;
            }
        }

        public final void n() {
            this.f26044d = false;
            View view = this.itemView;
            view.setBackgroundColor(androidx.core.content.a.getColor(view.getContext(), f.lp_appointment_scheduler_background_color));
            CustomTextView customTextView = this.f26045e.f26093e;
            Context context = this.itemView.getContext();
            int i10 = f.lp_appointment_title_text_color;
            customTextView.setTextColor(androidx.core.content.a.getColor(context, i10));
            this.f26045e.f26090b.setTextColor(androidx.core.content.a.getColor(this.itemView.getContext(), i10));
            this.f26045e.f26092d.setTextColor(androidx.core.content.a.getColor(this.itemView.getContext(), f.lp_appointment_time_text_color));
        }

        public final boolean o() {
            return this.f26044d;
        }

        public final void p() {
            this.f26044d = true;
            View view = this.itemView;
            view.setBackgroundColor(androidx.core.content.a.getColor(view.getContext(), f.lp_appointment_selected_background_color));
            CustomTextView customTextView = this.f26045e.f26093e;
            Context context = this.itemView.getContext();
            int i10 = f.lp_appointment_selected_title_text_color;
            customTextView.setTextColor(androidx.core.content.a.getColor(context, i10));
            this.f26045e.f26090b.setTextColor(androidx.core.content.a.getColor(this.itemView.getContext(), i10));
            this.f26045e.f26092d.setTextColor(androidx.core.content.a.getColor(this.itemView.getContext(), f.lp_appointment_selected_time_text_color));
        }

        private a(ia.a aVar) {
            super(aVar.b());
            this.f26045e = aVar;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: ha.b$b  reason: collision with other inner class name */
    static final class C0371b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f26046a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f26047b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f26048c;

        C0371b(b bVar, a aVar, c cVar) {
            this.f26046a = bVar;
            this.f26047b = aVar;
            this.f26048c = cVar;
        }

        public final void onClick(View view) {
            b bVar = this.f26046a;
            if (bVar.f26041f != null) {
                bVar.F().n();
            }
            this.f26047b.p();
            this.f26046a.f26042g.k(this.f26048c);
            this.f26046a.J(this.f26047b);
        }
    }

    public b(@NotNull e eVar) {
        super(new a());
        this.f26042g = eVar;
    }

    @NotNull
    public final a F() {
        return this.f26041f;
    }

    /* renamed from: G */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        c cVar = (c) getItem(i10);
        aVar.m(cVar, this.f26042g);
        aVar.itemView.setOnClickListener(new C0371b(this, aVar, cVar));
    }

    @NotNull
    /* renamed from: H */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return a.f26043f.a(viewGroup);
    }

    /* renamed from: I */
    public void onViewRecycled(@NotNull a aVar) {
        if (aVar.o()) {
            aVar.n();
        }
    }

    public final void J(@NotNull a aVar) {
        this.f26041f = aVar;
    }
}
