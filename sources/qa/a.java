package qa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.liveperson.lpdatepicker.calendar.views.LPDateRangeCalendarView;
import com.liveperson.lpdatepicker.ui.CustomButton;
import com.liveperson.lpdatepicker.ui.CustomTextView;
import na.i;

public final class a implements j3.a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f27709a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f27710b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CustomButton f27711c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LPDateRangeCalendarView f27712d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f27713e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f27714f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f27715g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final View f27716h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final View f27717i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Guideline f27718j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f27719k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f27720l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f27721m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f27722n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Spinner f27723o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Spinner f27724p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final CustomTextView f27725q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final CustomTextView f27726r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final CustomTextView f27727s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final CustomTextView f27728t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final CustomTextView f27729u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final Guideline f27730v;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull CustomButton customButton, @NonNull LPDateRangeCalendarView lPDateRangeCalendarView, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull ConstraintLayout constraintLayout5, @NonNull View view, @NonNull View view2, @NonNull Guideline guideline, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull Spinner spinner, @NonNull Spinner spinner2, @NonNull CustomTextView customTextView, @NonNull CustomTextView customTextView2, @NonNull CustomTextView customTextView3, @NonNull CustomTextView customTextView4, @NonNull CustomTextView customTextView5, @NonNull Guideline guideline2) {
        this.f27709a = constraintLayout;
        this.f27710b = constraintLayout2;
        this.f27711c = customButton;
        this.f27712d = lPDateRangeCalendarView;
        this.f27713e = constraintLayout3;
        this.f27714f = constraintLayout4;
        this.f27715g = constraintLayout5;
        this.f27716h = view;
        this.f27717i = view2;
        this.f27718j = guideline;
        this.f27719k = imageView;
        this.f27720l = imageView2;
        this.f27721m = imageView3;
        this.f27722n = imageView4;
        this.f27723o = spinner;
        this.f27724p = spinner2;
        this.f27725q = customTextView;
        this.f27726r = customTextView2;
        this.f27727s = customTextView3;
        this.f27728t = customTextView4;
        this.f27729u = customTextView5;
        this.f27730v = guideline2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        r1 = na.h.f27149i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004c, code lost:
        r1 = na.h.divider2;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static qa.a a(@androidx.annotation.NonNull android.view.View r26) {
        /*
            r0 = r26
            int r1 = na.h.bottomWrapper
            android.view.View r2 = r0.findViewById(r1)
            r5 = r2
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x00f7
            int r1 = na.h.btnConfirm
            android.view.View r2 = r0.findViewById(r1)
            r6 = r2
            com.liveperson.lpdatepicker.ui.CustomButton r6 = (com.liveperson.lpdatepicker.ui.CustomButton) r6
            if (r6 == 0) goto L_0x00f7
            int r1 = na.h.calendar
            android.view.View r2 = r0.findViewById(r1)
            r7 = r2
            com.liveperson.lpdatepicker.calendar.views.LPDateRangeCalendarView r7 = (com.liveperson.lpdatepicker.calendar.views.LPDateRangeCalendarView) r7
            if (r7 == 0) goto L_0x00f7
            int r1 = na.h.clMonth
            android.view.View r2 = r0.findViewById(r1)
            r8 = r2
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x00f7
            int r1 = na.h.clYear
            android.view.View r2 = r0.findViewById(r1)
            r9 = r2
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            if (r9 == 0) goto L_0x00f7
            int r1 = na.h.datesWrapper
            android.view.View r2 = r0.findViewById(r1)
            r10 = r2
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x00f7
            int r1 = na.h.f27149i
            android.view.View r11 = r0.findViewById(r1)
            if (r11 == 0) goto L_0x00f7
            int r1 = na.h.divider2
            android.view.View r12 = r0.findViewById(r1)
            if (r12 == 0) goto L_0x00f7
            int r1 = na.h.f27150k
            android.view.View r2 = r0.findViewById(r1)
            r13 = r2
            androidx.constraintlayout.widget.Guideline r13 = (androidx.constraintlayout.widget.Guideline) r13
            if (r13 == 0) goto L_0x00f7
            int r1 = na.h.imgArrow
            android.view.View r2 = r0.findViewById(r1)
            r14 = r2
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            if (r14 == 0) goto L_0x00f7
            int r1 = na.h.imgClose
            android.view.View r2 = r0.findViewById(r1)
            r15 = r2
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            if (r15 == 0) goto L_0x00f7
            int r1 = na.h.imgMonthArrow
            android.view.View r2 = r0.findViewById(r1)
            r16 = r2
            android.widget.ImageView r16 = (android.widget.ImageView) r16
            if (r16 == 0) goto L_0x00f7
            int r1 = na.h.imgYearArrow
            android.view.View r2 = r0.findViewById(r1)
            r17 = r2
            android.widget.ImageView r17 = (android.widget.ImageView) r17
            if (r17 == 0) goto L_0x00f7
            int r1 = na.h.spMonth
            android.view.View r2 = r0.findViewById(r1)
            r18 = r2
            android.widget.Spinner r18 = (android.widget.Spinner) r18
            if (r18 == 0) goto L_0x00f7
            int r1 = na.h.spYear
            android.view.View r2 = r0.findViewById(r1)
            r19 = r2
            android.widget.Spinner r19 = (android.widget.Spinner) r19
            if (r19 == 0) goto L_0x00f7
            int r1 = na.h.tvEndDate
            android.view.View r2 = r0.findViewById(r1)
            r20 = r2
            com.liveperson.lpdatepicker.ui.CustomTextView r20 = (com.liveperson.lpdatepicker.ui.CustomTextView) r20
            if (r20 == 0) goto L_0x00f7
            int r1 = na.h.tvEndDayOfWeek
            android.view.View r2 = r0.findViewById(r1)
            r21 = r2
            com.liveperson.lpdatepicker.ui.CustomTextView r21 = (com.liveperson.lpdatepicker.ui.CustomTextView) r21
            if (r21 == 0) goto L_0x00f7
            int r1 = na.h.tvHeader
            android.view.View r2 = r0.findViewById(r1)
            r22 = r2
            com.liveperson.lpdatepicker.ui.CustomTextView r22 = (com.liveperson.lpdatepicker.ui.CustomTextView) r22
            if (r22 == 0) goto L_0x00f7
            int r1 = na.h.tvStartDate
            android.view.View r2 = r0.findViewById(r1)
            r23 = r2
            com.liveperson.lpdatepicker.ui.CustomTextView r23 = (com.liveperson.lpdatepicker.ui.CustomTextView) r23
            if (r23 == 0) goto L_0x00f7
            int r1 = na.h.tvStartDayOfWeek
            android.view.View r2 = r0.findViewById(r1)
            r24 = r2
            com.liveperson.lpdatepicker.ui.CustomTextView r24 = (com.liveperson.lpdatepicker.ui.CustomTextView) r24
            if (r24 == 0) goto L_0x00f7
            int r1 = na.h.verticalGuideline
            android.view.View r2 = r0.findViewById(r1)
            r25 = r2
            androidx.constraintlayout.widget.Guideline r25 = (androidx.constraintlayout.widget.Guideline) r25
            if (r25 == 0) goto L_0x00f7
            qa.a r1 = new qa.a
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r1
        L_0x00f7:
            android.content.res.Resources r0 = r26.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.a.a(android.view.View):qa.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(i.activity_date_picker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f27709a;
    }
}
