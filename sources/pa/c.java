package pa;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pa.i;
import pa.l;
import sk.r;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b+\u0010,J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u001a\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016R\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'¨\u0006-"}, d2 = {"Lpa/c;", "Lpa/i;", "Ljava/util/Calendar;", "start", "end", "", "k", "c", "e", "", "d", "month", "", "g", "startMonth", "endMonth", "j", "startDate", "endDate", "i", "h", "b", "selectedDate", "Lpa/i$a;", "a", "date", "", "f", "Ljava/util/Calendar;", "mStartVisibleMonth", "mEndVisibleMonth", "mStartSelectableDate", "mEndSelectableDate", "mMinSelectedDate", "mMaxSelectedDate", "", "Ljava/util/List;", "mVisibleMonths", "Loa/c;", "Loa/c;", "calendarStyleAttributes", "startMonthDate", "endMonthDate", "<init>", "(Ljava/util/Calendar;Ljava/util/Calendar;Loa/c;)V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class c implements i {

    /* renamed from: i  reason: collision with root package name */
    public static final a f27630i = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Calendar f27631a;

    /* renamed from: b  reason: collision with root package name */
    private Calendar f27632b;

    /* renamed from: c  reason: collision with root package name */
    private Calendar f27633c;

    /* renamed from: d  reason: collision with root package name */
    private Calendar f27634d;

    /* renamed from: e  reason: collision with root package name */
    private Calendar f27635e;

    /* renamed from: f  reason: collision with root package name */
    private Calendar f27636f;

    /* renamed from: g  reason: collision with root package name */
    private final List<Calendar> f27637g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final oa.c f27638h;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lpa/c$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull oa.c cVar) {
        this.f27638h = cVar;
        j(calendar, calendar2);
    }

    private final void k(Calendar calendar, Calendar calendar2) {
        if (calendar.after(calendar2)) {
            throw new m("Start date(" + f.c(calendar) + ") can not be after end date(" + f.c(calendar2) + ").");
        }
    }

    @NotNull
    public i.a a(@NotNull Calendar calendar) {
        Calendar calendar2 = this.f27635e;
        if (calendar2 != null && this.f27636f != null) {
            l.a aVar = l.f27644e0;
            long a10 = aVar.a(calendar);
            Calendar calendar3 = this.f27635e;
            if (calendar3 == null) {
                Intrinsics.j();
            }
            long a11 = aVar.a(calendar3);
            Calendar calendar4 = this.f27636f;
            if (calendar4 == null) {
                Intrinsics.j();
            }
            long a12 = aVar.a(calendar4);
            Calendar calendar5 = this.f27635e;
            if (calendar5 == null) {
                Intrinsics.j();
            }
            if (f.a(calendar, calendar5)) {
                Calendar calendar6 = this.f27636f;
                if (calendar6 == null) {
                    Intrinsics.j();
                }
                if (f.a(calendar, calendar6)) {
                    return i.a.START_END_SAME;
                }
            }
            Calendar calendar7 = this.f27635e;
            if (calendar7 == null) {
                Intrinsics.j();
            }
            if (f.a(calendar, calendar7)) {
                return i.a.START_DATE;
            }
            Calendar calendar8 = this.f27636f;
            if (calendar8 == null) {
                Intrinsics.j();
            }
            if (f.a(calendar, calendar8)) {
                return i.a.LAST_DATE;
            }
            if (a11 <= a10 && a12 > a10) {
                return i.a.IN_SELECTED_RANGE;
            }
        } else if (calendar2 != null) {
            if (calendar2 == null) {
                Intrinsics.j();
            }
            if (f.a(calendar, calendar2)) {
                return i.a.START_END_SAME;
            }
        }
        return i.a.UNKNOWN;
    }

    public void b(@NotNull Calendar calendar, Calendar calendar2) {
        Object obj;
        k(calendar, calendar2);
        if (calendar.before(this.f27633c)) {
            throw new m("Start date(" + f.c(calendar) + ") is out of selectable date range.");
        } else if (calendar2 == null || !calendar2.after(this.f27634d)) {
            int i10 = d.f27639a[this.f27638h.j().ordinal()];
            if (i10 == 1) {
                Object clone = calendar.clone();
                if (clone != null) {
                    calendar2 = (Calendar) clone;
                } else {
                    throw new z("null cannot be cast to non-null type java.util.Calendar");
                }
            } else if (i10 == 2) {
                Object clone2 = calendar.clone();
                if (clone2 != null) {
                    calendar2 = (Calendar) clone2;
                    calendar2.add(5, this.f27638h.k());
                } else {
                    throw new z("null cannot be cast to non-null type java.util.Calendar");
                }
            } else if (i10 != 3) {
                throw new r();
            }
            Object clone3 = calendar.clone();
            if (clone3 != null) {
                this.f27635e = (Calendar) clone3;
                if (calendar2 != null) {
                    obj = calendar2.clone();
                } else {
                    obj = null;
                }
                this.f27636f = (Calendar) obj;
                return;
            }
            throw new z("null cannot be cast to non-null type java.util.Calendar");
        } else {
            throw new m("End date(" + f.c(calendar2) + ") is out of selectable date range.");
        }
    }

    public Calendar c() {
        return this.f27636f;
    }

    @NotNull
    public List<Calendar> d() {
        return this.f27637g;
    }

    public Calendar e() {
        return this.f27635e;
    }

    public boolean f(@NotNull Calendar calendar) {
        boolean z10;
        if (calendar.before(this.f27633c) || calendar.after(this.f27634d)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || a(calendar) == i.a.UNKNOWN) {
            f.c(calendar);
            f.c(this.f27635e);
            f.c(this.f27636f);
        }
        return z10;
    }

    public int g(@NotNull Calendar calendar) {
        int size = this.f27637g.size();
        for (int i10 = 0; i10 < size; i10++) {
            Calendar calendar2 = this.f27637g.get(i10);
            if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2)) {
                return i10;
            }
        }
        throw new RuntimeException("Month(" + calendar.getTime().toString() + ") is not available in the given month range.");
    }

    public void h() {
        this.f27635e = null;
        this.f27636f = null;
    }

    public void i(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        k(calendar, calendar2);
        Object clone = calendar.clone();
        if (clone != null) {
            Calendar calendar3 = (Calendar) clone;
            this.f27633c = calendar3;
            f.d(calendar3, a.START);
            Object clone2 = calendar2.clone();
            if (clone2 != null) {
                Calendar calendar4 = (Calendar) clone2;
                this.f27634d = calendar4;
                f.d(calendar4, a.END);
                if (this.f27633c.before(this.f27631a)) {
                    throw new m("Selectable start date " + f.c(calendar) + " is out of visible months" + '(' + f.c(this.f27631a) + ' ' + "- " + f.c(this.f27632b) + ").");
                } else if (!this.f27634d.after(this.f27632b)) {
                    h();
                } else {
                    throw new m("Selectable end date " + f.c(calendar2) + " is out of visible months" + '(' + f.c(this.f27631a) + ' ' + "- " + f.c(this.f27632b) + ").");
                }
            } else {
                throw new z("null cannot be cast to non-null type java.util.Calendar");
            }
        } else {
            throw new z("null cannot be cast to non-null type java.util.Calendar");
        }
    }

    public void j(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        k(calendar, calendar2);
        Object clone = calendar.clone();
        if (clone != null) {
            Calendar calendar3 = (Calendar) clone;
            Object clone2 = calendar2.clone();
            if (clone2 != null) {
                Calendar calendar4 = (Calendar) clone2;
                calendar3.set(5, 1);
                a aVar = a.START;
                f.d(calendar3, aVar);
                calendar4.set(5, calendar4.getActualMaximum(5));
                a aVar2 = a.END;
                f.d(calendar4, aVar2);
                Object clone3 = calendar3.clone();
                if (clone3 != null) {
                    Calendar calendar5 = (Calendar) clone3;
                    this.f27631a = calendar5;
                    f.d(calendar5, aVar);
                    Object clone4 = calendar4.clone();
                    if (clone4 != null) {
                        Calendar calendar6 = (Calendar) clone4;
                        this.f27632b = calendar6;
                        f.d(calendar6, aVar2);
                        this.f27637g.clear();
                        Object clone5 = this.f27631a.clone();
                        if (clone5 != null) {
                            Calendar calendar7 = (Calendar) clone5;
                            while (!f.b(calendar7, this.f27632b)) {
                                List<Calendar> list = this.f27637g;
                                Object clone6 = calendar7.clone();
                                if (clone6 != null) {
                                    list.add((Calendar) clone6);
                                    calendar7.add(2, 1);
                                } else {
                                    throw new z("null cannot be cast to non-null type java.util.Calendar");
                                }
                            }
                            List<Calendar> list2 = this.f27637g;
                            Object clone7 = calendar7.clone();
                            if (clone7 != null) {
                                list2.add((Calendar) clone7);
                                i(this.f27631a, this.f27632b);
                                return;
                            }
                            throw new z("null cannot be cast to non-null type java.util.Calendar");
                        }
                        throw new z("null cannot be cast to non-null type java.util.Calendar");
                    }
                    throw new z("null cannot be cast to non-null type java.util.Calendar");
                }
                throw new z("null cannot be cast to non-null type java.util.Calendar");
            }
            throw new z("null cannot be cast to non-null type java.util.Calendar");
        }
        throw new z("null cannot be cast to non-null type java.util.Calendar");
    }
}
