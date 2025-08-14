package pa;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.liveperson.lpdatepicker.calendar.views.LPDateRangeMonthView;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import na.h;
import na.i;
import oa.c;
import org.jetbrains.annotations.NotNull;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010,\u001a\u00020)\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00103\u001a\u00020\u001a¢\u0006\u0004\b4\u00105J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0019\u001a\u00020\u0012R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010(\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010-\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b8F@FX\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00066"}, d2 = {"Lpa/b;", "Landroidx/viewpager/widget/a;", "Ljava/util/Calendar;", "calendar", "w", "", "e", "Landroid/view/View;", "view", "", "obj", "", "j", "Landroid/view/ViewGroup;", "container", "position", "i", "collection", "", "b", "object", "f", "Lpa/j;", "calendarListener", "y", "x", "Loa/c;", "c", "Loa/c;", "mCalendarStyleAttr", "d", "Lpa/j;", "mCalendarListener", "Lpa/i;", "Lpa/i;", "mDateRangeCalendarManager", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "g", "calendarAdapterListener", "Landroid/content/Context;", "h", "Landroid/content/Context;", "mContext", "isEditable", "()Z", "z", "(Z)V", "Lpa/c;", "calendarDateRangeManager", "calendarStyleAttr", "<init>", "(Landroid/content/Context;Lpa/c;Loa/c;)V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class b extends androidx.viewpager.widget.a {

    /* renamed from: c  reason: collision with root package name */
    private final c f27620c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public j f27621d;

    /* renamed from: e  reason: collision with root package name */
    private final i f27622e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final Handler f27623f = new Handler();

    /* renamed from: g  reason: collision with root package name */
    private final j f27624g = new a(this);

    /* renamed from: h  reason: collision with root package name */
    private final Context f27625h;

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"pa/b$a", "Lpa/j;", "Ljava/util/Calendar;", "startDate", "", "a", "endDate", "b", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f27626a;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* renamed from: pa.b$a$a  reason: collision with other inner class name */
        static final class C0409a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f27627a;

            C0409a(a aVar) {
                this.f27627a = aVar;
            }

            public final void run() {
                this.f27627a.f27626a.k();
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* renamed from: pa.b$a$b  reason: collision with other inner class name */
        static final class C0410b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f27628a;

            C0410b(a aVar) {
                this.f27628a = aVar;
            }

            public final void run() {
                this.f27628a.f27626a.k();
            }
        }

        a(b bVar) {
            this.f27626a = bVar;
        }

        public void a(@NotNull Calendar calendar) {
            this.f27626a.f27623f.postDelayed(new C0410b(this), 50);
            if (this.f27626a.f27621d != null) {
                j u10 = this.f27626a.f27621d;
                if (u10 == null) {
                    Intrinsics.j();
                }
                u10.a(calendar);
            }
        }

        public void b(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
            this.f27626a.f27623f.postDelayed(new C0409a(this), 50);
            if (this.f27626a.f27621d != null) {
                j u10 = this.f27626a.f27621d;
                if (u10 == null) {
                    Intrinsics.j();
                }
                u10.b(calendar, calendar2);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: pa.b$b  reason: collision with other inner class name */
    static final class C0411b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f27629a;

        C0411b(b bVar) {
            this.f27629a = bVar;
        }

        public final void run() {
            this.f27629a.k();
        }
    }

    public b(@NotNull Context context, @NotNull c cVar, @NotNull c cVar2) {
        this.f27625h = context;
        this.f27622e = cVar;
        this.f27620c = cVar2;
    }

    private final Calendar w(Calendar calendar) {
        Object clone = calendar.clone();
        if (clone != null) {
            Calendar calendar2 = (Calendar) clone;
            calendar2.set(5, 1);
            return calendar2;
        }
        throw new z("null cannot be cast to non-null type java.util.Calendar");
    }

    public void b(@NotNull ViewGroup viewGroup, int i10, @NotNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    public int e() {
        return this.f27622e.d().size();
    }

    public int f(@NotNull Object obj) {
        return -2;
    }

    @NotNull
    public Object i(@NotNull ViewGroup viewGroup, int i10) {
        Calendar calendar = this.f27622e.d().get(i10);
        View inflate = LayoutInflater.from(this.f27625h).inflate(i.lp_layout_pager_month, viewGroup, false);
        if (inflate != null) {
            ViewGroup viewGroup2 = (ViewGroup) inflate;
            LPDateRangeMonthView lPDateRangeMonthView = (LPDateRangeMonthView) viewGroup2.findViewById(h.cvEventCalendarView);
            lPDateRangeMonthView.d(this.f27620c, w(calendar), this.f27622e);
            lPDateRangeMonthView.setCalendarListener(this.f27624g);
            viewGroup.addView(viewGroup2);
            return viewGroup2;
        }
        throw new z("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public boolean j(@NotNull View view, @NotNull Object obj) {
        return view == obj;
    }

    public final void x() {
        this.f27623f.postDelayed(new C0411b(this), 50);
    }

    public final void y(j jVar) {
        this.f27621d = jVar;
    }

    public final void z(boolean z10) {
        this.f27620c.b(z10);
        k();
    }
}
