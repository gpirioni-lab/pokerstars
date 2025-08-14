package ha;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.liveperson.lpappointmentscheduler.views.LPAppointmentDateView;
import java.util.ArrayList;
import ka.d;
import ka.e;
import ka.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010#\u001a\u00020 \u0012\b\u0010'\u001a\u0004\u0018\u00010$\u0012\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b,\u0010-J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016J \u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u0004\u0018\u00010$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lha/c;", "Landroidx/viewpager/widget/a;", "Lka/d;", "day", "Lcom/liveperson/lpappointmentscheduler/views/LPAppointmentDateView;", "dateView", "", "v", "", "e", "Landroid/view/View;", "view", "", "obj", "", "j", "Landroid/view/ViewGroup;", "container", "position", "i", "collection", "b", "c", "Lcom/liveperson/lpappointmentscheduler/views/LPAppointmentDateView;", "currentSelectedDay", "d", "Z", "isFirstActiveDayOfFirstWeek", "()Z", "setFirstActiveDayOfFirstWeek", "(Z)V", "isRightToLeft", "Landroid/content/Context;", "f", "Landroid/content/Context;", "context", "Lka/e;", "g", "Lka/e;", "lpAppointmentInfo", "Lma/a;", "h", "Lma/a;", "lpAppointmentWeekInterface", "<init>", "(Landroid/content/Context;Lka/e;Lma/a;)V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class c extends androidx.viewpager.widget.a {

    /* renamed from: c  reason: collision with root package name */
    private LPAppointmentDateView f26049c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f26050d = true;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f26051e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f26052f;

    /* renamed from: g  reason: collision with root package name */
    private final e f26053g;

    /* renamed from: h  reason: collision with root package name */
    private final ma.a f26054h;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/liveperson/lpappointmentscheduler/adapters/LPAppointmentWeekViewAdapter$instantiateItem$1$1"}, k = 3, mv = {1, 1, 16})
    static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f26055a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LPAppointmentDateView f26056b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f26057c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LinearLayout f26058d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f26059e;

        a(d dVar, LPAppointmentDateView lPAppointmentDateView, c cVar, LinearLayout linearLayout, int i10) {
            this.f26055a = dVar;
            this.f26056b = lPAppointmentDateView;
            this.f26057c = cVar;
            this.f26058d = linearLayout;
            this.f26059e = i10;
        }

        public final void onClick(View view) {
            this.f26057c.v(this.f26055a, this.f26056b);
        }
    }

    public c(@NotNull Context context, e eVar, @NotNull ma.a aVar) {
        this.f26052f = context;
        this.f26053g = eVar;
        this.f26054h = aVar;
        this.f26051e = context.getResources().getBoolean(ga.e.lp_appointment_is_right_to_left);
    }

    /* access modifiers changed from: private */
    public final void v(d dVar, LPAppointmentDateView lPAppointmentDateView) {
        LPAppointmentDateView lPAppointmentDateView2 = this.f26049c;
        if (lPAppointmentDateView2 != null) {
            lPAppointmentDateView2.setActive(false);
        }
        lPAppointmentDateView.setActive(true);
        this.f26049c = lPAppointmentDateView;
        this.f26054h.a(dVar, lPAppointmentDateView);
    }

    public void b(@NotNull ViewGroup viewGroup, int i10, @NotNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    public int e() {
        e eVar = this.f26053g;
        ArrayList<f> j10 = eVar != null ? eVar.j() : null;
        if (j10 == null) {
            Intrinsics.j();
        }
        return j10.size();
    }

    @NotNull
    public Object i(@NotNull ViewGroup viewGroup, int i10) {
        f fVar;
        ArrayList<d> a10;
        ArrayList<f> j10;
        int i11 = i10;
        ia.c c10 = ia.c.c(LayoutInflater.from(this.f26052f));
        LinearLayout linearLayout = c10.f26109b;
        if (this.f26051e) {
            linearLayout.setRotationY(180.0f);
        }
        e eVar = this.f26053g;
        if (eVar == null || (j10 = eVar.j()) == null) {
            fVar = null;
        } else {
            fVar = j10.get(i11);
        }
        if (!(fVar == null || (a10 = fVar.a()) == null)) {
            int i12 = 0;
            for (T next : a10) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    r.t();
                }
                d dVar = (d) next;
                View childAt = linearLayout.getChildAt(i12);
                if (childAt != null) {
                    LPAppointmentDateView lPAppointmentDateView = (LPAppointmentDateView) childAt;
                    lPAppointmentDateView.setDate(dVar);
                    if (!dVar.b()) {
                        lPAppointmentDateView.a();
                    } else {
                        lPAppointmentDateView.setClickListener(new a(dVar, lPAppointmentDateView, this, linearLayout, i10));
                        if (i11 == 0 && this.f26050d) {
                            this.f26050d = false;
                            v(dVar, lPAppointmentDateView);
                        } else if (Intrinsics.a(lPAppointmentDateView, this.f26049c)) {
                            v(dVar, lPAppointmentDateView);
                        }
                    }
                    i12 = i13;
                } else {
                    throw new z("null cannot be cast to non-null type com.liveperson.lpappointmentscheduler.views.LPAppointmentDateView");
                }
            }
        }
        viewGroup.addView(c10.b());
        return c10.b();
    }

    public boolean j(@NotNull View view, @NotNull Object obj) {
        return view == obj;
    }
}
