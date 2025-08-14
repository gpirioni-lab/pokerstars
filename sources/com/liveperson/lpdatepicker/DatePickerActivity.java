package com.liveperson.lpdatepicker;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import com.liveperson.lpdatepicker.calendar.views.LPDateRangeCalendarView;
import com.liveperson.lpdatepicker.ui.CustomTextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import na.i;
import na.l;
import oa.c;
import org.jetbrains.annotations.NotNull;
import pa.j;
import pa.k;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/liveperson/lpdatepicker/DatePickerActivity;", "Landroidx/appcompat/app/d;", "Lna/a;", "initInfo", "", "C", "B", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lqa/a;", "f", "Lqa/a;", "binding", "", "", "g", "Ljava/util/List;", "yearList", "", "h", "monthList", "Ljava/util/Calendar;", "i", "Ljava/util/Calendar;", "currentDate", "", "j", "Ljava/lang/Long;", "selectedStartDate", "k", "selectedEndDate", "l", "Ljava/lang/String;", "dateFormat", "<init>", "()V", "m", "a", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class DatePickerActivity extends androidx.appcompat.app.d {

    /* renamed from: m  reason: collision with root package name */
    public static final a f21022m = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    private qa.a f21023f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final List<Integer> f21024g = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final List<String> f21025h = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Calendar f21026i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public Long f21027j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public Long f21028k;

    /* renamed from: l  reason: collision with root package name */
    private String f21029l = "";

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/liveperson/lpdatepicker/DatePickerActivity$a;", "", "", "CALENDAR_INIT_INFO", "Ljava/lang/String;", "RESULT_END_DATE_IN_SECONDS", "RESULT_START_DATE_IN_SECONDS", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\f\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\r¸\u0006\u0000"}, d2 = {"com/liveperson/lpdatepicker/DatePickerActivity$initViews$1$1", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "", "onItemSelected", "onNothingSelected", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements AdapterView.OnItemSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qa.a f21030a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f21031b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ DatePickerActivity f21032c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ na.a f21033d;

        b(qa.a aVar, List list, DatePickerActivity datePickerActivity, na.a aVar2) {
            this.f21030a = aVar;
            this.f21031b = list;
            this.f21032c = datePickerActivity;
            this.f21033d = aVar2;
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            this.f21032c.f21026i.set(2, this.f21031b.indexOf(this.f21032c.f21025h.get(i10)));
            this.f21030a.f27712d.setCurrentMonth(this.f21032c.f21026i);
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\f\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\r¸\u0006\u0000"}, d2 = {"com/liveperson/lpdatepicker/DatePickerActivity$initViews$1$2", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "", "onItemSelected", "onNothingSelected", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements AdapterView.OnItemSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qa.a f21034a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Calendar f21035b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Calendar f21036c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayAdapter f21037d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ DatePickerActivity f21038e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ na.a f21039f;

        c(qa.a aVar, Calendar calendar, Calendar calendar2, ArrayAdapter arrayAdapter, DatePickerActivity datePickerActivity, na.a aVar2) {
            this.f21034a = aVar;
            this.f21035b = calendar;
            this.f21036c = calendar2;
            this.f21037d = arrayAdapter;
            this.f21038e = datePickerActivity;
            this.f21039f = aVar2;
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            char c10;
            this.f21038e.f21026i.set(1, ((Number) this.f21038e.f21024g.get(i10)).intValue());
            if (this.f21038e.f21026i.before(this.f21035b)) {
                DatePickerActivity datePickerActivity = this.f21038e;
                Object clone = this.f21035b.clone();
                if (clone != null) {
                    datePickerActivity.f21026i = (Calendar) clone;
                    c10 = 1;
                } else {
                    throw new z("null cannot be cast to non-null type java.util.Calendar");
                }
            } else if (this.f21038e.f21026i.after(this.f21036c)) {
                DatePickerActivity datePickerActivity2 = this.f21038e;
                Object clone2 = this.f21036c.clone();
                if (clone2 != null) {
                    datePickerActivity2.f21026i = (Calendar) clone2;
                    c10 = 2;
                } else {
                    throw new z("null cannot be cast to non-null type java.util.Calendar");
                }
            } else {
                c10 = 0;
            }
            this.f21038e.f21025h.clear();
            List u10 = this.f21038e.f21025h;
            na.b bVar = na.b.f27147a;
            u10.addAll(bVar.g(this.f21035b, this.f21036c, this.f21038e.f21026i, this.f21038e));
            this.f21034a.f27712d.setCurrentMonth(this.f21038e.f21026i);
            if (c10 == 1) {
                this.f21034a.f27723o.setSelection(0);
            } else if (c10 != 2) {
                this.f21034a.f27723o.setSelection(this.f21038e.f21025h.indexOf(bVar.h(this.f21038e.f21026i, this.f21038e)));
            } else {
                this.f21034a.f27723o.setSelection(r.l(this.f21038e.f21025h));
            }
            this.f21037d.notifyDataSetChanged();
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b¸\u0006\t"}, d2 = {"com/liveperson/lpdatepicker/DatePickerActivity$initViews$1$3$1", "Lpa/j;", "Ljava/util/Calendar;", "startDate", "", "a", "endDate", "b", "datepicker_release", "com/liveperson/lpdatepicker/DatePickerActivity$$special$$inlined$apply$lambda$1"}, k = 1, mv = {1, 4, 0})
    public static final class d implements j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qa.a f21040a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Calendar f21041b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Calendar f21042c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayAdapter f21043d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ArrayAdapter f21044e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ DatePickerActivity f21045f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ na.a f21046g;

        d(qa.a aVar, Calendar calendar, Calendar calendar2, ArrayAdapter arrayAdapter, ArrayAdapter arrayAdapter2, DatePickerActivity datePickerActivity, na.a aVar2) {
            this.f21040a = aVar;
            this.f21041b = calendar;
            this.f21042c = calendar2;
            this.f21043d = arrayAdapter;
            this.f21044e = arrayAdapter2;
            this.f21045f = datePickerActivity;
            this.f21046g = aVar2;
        }

        public void a(@NotNull Calendar calendar) {
        }

        public void b(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
            this.f21040a.f27710b.setVisibility(0);
            long j10 = (long) 1000;
            this.f21045f.f21027j = Long.valueOf(calendar.getTimeInMillis() / j10);
            this.f21045f.f21028k = Long.valueOf(calendar2.getTimeInMillis() / j10);
            if (this.f21046g.e() == l.RANGE) {
                this.f21040a.f27725q.setVisibility(0);
                this.f21040a.f27726r.setVisibility(0);
                this.f21040a.f27719k.setVisibility(0);
                CustomTextView customTextView = this.f21040a.f27728t;
                na.b bVar = na.b.f27147a;
                DatePickerActivity datePickerActivity = this.f21045f;
                int i10 = na.j.lp_datepicker_date_text_format;
                customTextView.setText(bVar.b(calendar, datePickerActivity.getString(i10), this.f21045f));
                this.f21040a.f27729u.setText(bVar.c(calendar, this.f21045f));
                this.f21040a.f27725q.setText(bVar.b(calendar2, this.f21045f.getString(i10), this.f21045f));
                this.f21040a.f27726r.setText(bVar.c(calendar2, this.f21045f));
                return;
            }
            this.f21040a.f27728t.setGravity(1);
            this.f21040a.f27729u.setGravity(1);
            CustomTextView customTextView2 = this.f21040a.f27728t;
            na.b bVar2 = na.b.f27147a;
            customTextView2.setText(bVar2.b(calendar, this.f21045f.getString(na.j.lp_datepicker_date_text_format), this.f21045f));
            this.f21040a.f27729u.setText(bVar2.c(calendar, this.f21045f));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/liveperson/lpdatepicker/DatePickerActivity$initViews$1$3$2", "Lpa/k;", "Ljava/util/Calendar;", "calendar", "", "a", "datepicker_release", "com/liveperson/lpdatepicker/DatePickerActivity$$special$$inlined$apply$lambda$2"}, k = 1, mv = {1, 4, 0})
    public static final class e implements k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qa.a f21047a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Calendar f21048b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Calendar f21049c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayAdapter f21050d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ArrayAdapter f21051e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ DatePickerActivity f21052f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ na.a f21053g;

        e(qa.a aVar, Calendar calendar, Calendar calendar2, ArrayAdapter arrayAdapter, ArrayAdapter arrayAdapter2, DatePickerActivity datePickerActivity, na.a aVar2) {
            this.f21047a = aVar;
            this.f21048b = calendar;
            this.f21049c = calendar2;
            this.f21050d = arrayAdapter;
            this.f21051e = arrayAdapter2;
            this.f21052f = datePickerActivity;
            this.f21053g = aVar2;
        }

        public void a(@NotNull Calendar calendar) {
            boolean z10;
            if (calendar.get(1) != this.f21052f.f21026i.get(1)) {
                z10 = true;
            } else {
                z10 = false;
            }
            DatePickerActivity datePickerActivity = this.f21052f;
            Object clone = calendar.clone();
            if (clone != null) {
                datePickerActivity.f21026i = (Calendar) clone;
                if (z10) {
                    this.f21052f.f21025h.clear();
                    this.f21052f.f21025h.addAll(na.b.f27147a.g(this.f21048b, this.f21049c, this.f21052f.f21026i, this.f21052f));
                }
                this.f21047a.f27723o.setSelection(this.f21052f.f21025h.indexOf(na.b.f27147a.h(this.f21052f.f21026i, this.f21052f)));
                this.f21050d.notifyDataSetChanged();
                this.f21047a.f27724p.setSelection(this.f21052f.f21024g.indexOf(Integer.valueOf(this.f21052f.f21026i.get(1))));
                this.f21051e.notifyDataSetChanged();
                return;
            }
            throw new z("null cannot be cast to non-null type java.util.Calendar");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/liveperson/lpdatepicker/DatePickerActivity$initViews$1$4"}, k = 3, mv = {1, 1, 16})
    static final class f implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DatePickerActivity f21054a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ na.a f21055b;

        f(DatePickerActivity datePickerActivity, na.a aVar) {
            this.f21054a = datePickerActivity;
            this.f21055b = aVar;
        }

        public final void onClick(View view) {
            this.f21054a.B();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/liveperson/lpdatepicker/DatePickerActivity$initViews$1$5"}, k = 3, mv = {1, 1, 16})
    static final class g implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qa.a f21056a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DatePickerActivity f21057b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ na.a f21058c;

        g(qa.a aVar, DatePickerActivity datePickerActivity, na.a aVar2) {
            this.f21056a = aVar;
            this.f21057b = datePickerActivity;
            this.f21058c = aVar2;
        }

        public final void onClick(View view) {
            if (this.f21056a.f27712d.getStartDate() == null || this.f21056a.f27712d.getEndDate() == null) {
                this.f21057b.setResult(0);
            } else {
                this.f21057b.getIntent().putExtra("RESULT_START_DATE_IN_SECONDS", this.f21057b.f21027j);
                this.f21057b.getIntent().putExtra("RESULT_END_DATE_IN_SECONDS", this.f21057b.f21028k);
                DatePickerActivity datePickerActivity = this.f21057b;
                datePickerActivity.setResult(-1, datePickerActivity.getIntent());
            }
            this.f21057b.finish();
        }
    }

    /* access modifiers changed from: private */
    public final void B() {
        setResult(0);
        finish();
    }

    private final void C(na.a aVar) {
        na.a aVar2 = aVar;
        this.f21029l = aVar.a();
        qa.a aVar3 = this.f21023f;
        aVar3.f27727s.setText(aVar.d());
        na.b bVar = na.b.f27147a;
        Calendar a10 = bVar.a(aVar.c());
        Calendar a11 = bVar.a(aVar.b());
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis >= aVar.c() && timeInMillis <= aVar.b()) {
            this.f21026i = bVar.a(timeInMillis);
        } else if (timeInMillis < aVar.c()) {
            this.f21026i = bVar.a(aVar.c());
        } else if (timeInMillis > aVar.b()) {
            this.f21026i = bVar.a(aVar.b());
        }
        List<String> f10 = bVar.f(this);
        this.f21025h.addAll(bVar.g(a10, a11, this.f21026i, this));
        int i10 = i.lp_spinner_item;
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, i10, this.f21025h);
        aVar3.f27723o.setAdapter(arrayAdapter);
        aVar3.f27723o.setSelected(false);
        aVar3.f27723o.setSelection(this.f21025h.indexOf(f10.get(this.f21026i.get(2))), true);
        aVar3.f27723o.setOnItemSelectedListener(new b(aVar3, f10, this, aVar2));
        this.f21024g.addAll(bVar.i(a10, a11));
        ArrayAdapter arrayAdapter2 = new ArrayAdapter(this, i10, this.f21024g);
        aVar3.f27724p.setAdapter(arrayAdapter2);
        aVar3.f27724p.setSelected(false);
        aVar3.f27724p.setSelection(this.f21024g.indexOf(Integer.valueOf(this.f21026i.get(1))), true);
        Spinner spinner = aVar3.f27724p;
        c cVar = r0;
        c cVar2 = new c(aVar3, a10, a11, arrayAdapter, this, aVar);
        spinner.setOnItemSelectedListener(cVar);
        LPDateRangeCalendarView lPDateRangeCalendarView = aVar3.f27712d;
        lPDateRangeCalendarView.d(a10, a11);
        lPDateRangeCalendarView.c(a10, a11);
        aVar3.f27712d.setCurrentMonth(this.f21026i);
        LPDateRangeCalendarView lPDateRangeCalendarView2 = aVar3.f27712d;
        c.a aVar4 = c.a.FREE_RANGE;
        lPDateRangeCalendarView2.setSelectMode(aVar4);
        LPDateRangeCalendarView lPDateRangeCalendarView3 = aVar3.f27712d;
        if (na.c.f27148a[aVar.e().ordinal()] != 1) {
            aVar4 = c.a.SINGLE;
        }
        lPDateRangeCalendarView3.setSelectMode(aVar4);
        qa.a aVar5 = aVar3;
        Calendar calendar = a10;
        Calendar calendar2 = a11;
        ArrayAdapter arrayAdapter3 = arrayAdapter;
        ArrayAdapter arrayAdapter4 = arrayAdapter2;
        d dVar = r0;
        na.a aVar6 = aVar;
        d dVar2 = new d(aVar5, calendar, calendar2, arrayAdapter3, arrayAdapter4, this, aVar6);
        lPDateRangeCalendarView.setCalendarListener(dVar);
        lPDateRangeCalendarView.setOnPageChangeListener(new e(aVar5, calendar, calendar2, arrayAdapter3, arrayAdapter4, this, aVar6));
        aVar3.f27720l.setOnClickListener(new f(this, aVar2));
        aVar3.f27711c.setOnClickListener(new g(aVar3, this, aVar2));
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qa.a c10 = qa.a.c(getLayoutInflater());
        this.f21023f = c10;
        setContentView((View) c10.b());
        if (getIntent().hasExtra("CALENDAR_INIT_INFO")) {
            na.a aVar = (na.a) getIntent().getParcelableExtra("CALENDAR_INIT_INFO");
            if (aVar == null) {
                B();
            }
            if (aVar == null) {
                Intrinsics.j();
            }
            C(aVar);
            return;
        }
        B();
    }
}
