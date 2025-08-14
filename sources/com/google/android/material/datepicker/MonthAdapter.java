package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.d;
import java.util.Collection;

class MonthAdapter extends BaseAdapter {
    private static final int MAXIMUM_GRID_CELLS = ((UtcDates.getUtcCalendar().getMaximum(5) + UtcDates.getUtcCalendar().getMaximum(7)) - 1);
    static final int MAXIMUM_WEEKS = UtcDates.getUtcCalendar().getMaximum(4);
    private static final int NO_DAY_NUMBER = -1;
    final CalendarConstraints calendarConstraints;
    CalendarStyle calendarStyle;
    final DateSelector<?> dateSelector;
    @Nullable
    final DayViewDecorator dayViewDecorator;
    final Month month;
    private Collection<Long> previouslySelectedDates;

    MonthAdapter(Month month2, DateSelector<?> dateSelector2, CalendarConstraints calendarConstraints2, @Nullable DayViewDecorator dayViewDecorator2) {
        this.month = month2;
        this.dateSelector = dateSelector2;
        this.calendarConstraints = calendarConstraints2;
        this.dayViewDecorator = dayViewDecorator2;
        this.previouslySelectedDates = dateSelector2.getSelectedDays();
    }

    private String getDayContentDescription(Context context, long j10) {
        return DateStrings.getDayContentDescription(context, j10, isToday(j10), isStartOfRange(j10), isEndOfRange(j10));
    }

    private void initializeStyles(Context context) {
        if (this.calendarStyle == null) {
            this.calendarStyle = new CalendarStyle(context);
        }
    }

    private boolean isSelected(long j10) {
        for (Long longValue : this.dateSelector.getSelectedDays()) {
            if (UtcDates.canonicalYearMonthDay(j10) == UtcDates.canonicalYearMonthDay(longValue.longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean isToday(long j10) {
        return UtcDates.getTodayCalendar().getTimeInMillis() == j10;
    }

    private void updateSelectedState(@Nullable TextView textView, long j10, int i10) {
        boolean z10;
        CalendarItemStyle calendarItemStyle;
        CalendarItemStyle calendarItemStyle2;
        TextView textView2 = textView;
        long j11 = j10;
        if (textView2 != null) {
            Context context = textView.getContext();
            String dayContentDescription = getDayContentDescription(context, j11);
            textView2.setContentDescription(dayContentDescription);
            boolean isValid = this.calendarConstraints.getDateValidator().isValid(j11);
            if (isValid) {
                textView2.setEnabled(true);
                boolean isSelected = isSelected(j11);
                textView2.setSelected(isSelected);
                if (isSelected) {
                    calendarItemStyle2 = this.calendarStyle.selectedDay;
                } else if (isToday(j11)) {
                    calendarItemStyle2 = this.calendarStyle.todayDay;
                } else {
                    calendarItemStyle2 = this.calendarStyle.day;
                }
                calendarItemStyle = calendarItemStyle2;
                z10 = isSelected;
            } else {
                textView2.setEnabled(false);
                calendarItemStyle = this.calendarStyle.invalidDay;
                z10 = false;
            }
            DayViewDecorator dayViewDecorator2 = this.dayViewDecorator;
            if (dayViewDecorator2 == null || i10 == -1) {
                calendarItemStyle.styleItem(textView2);
                return;
            }
            Month month2 = this.month;
            int i11 = month2.year;
            int i12 = month2.month;
            Context context2 = context;
            int i13 = i11;
            int i14 = i12;
            int i15 = i10;
            boolean z11 = isValid;
            int i16 = i12;
            boolean z12 = z10;
            calendarItemStyle.styleItem(textView2, dayViewDecorator2.getBackgroundColor(context2, i13, i14, i15, z11, z12));
            int i17 = i16;
            Drawable compoundDrawableLeft = this.dayViewDecorator.getCompoundDrawableLeft(context2, i13, i17, i15, z11, z12);
            Drawable compoundDrawableTop = this.dayViewDecorator.getCompoundDrawableTop(context2, i13, i17, i15, z11, z12);
            String str = dayContentDescription;
            Drawable compoundDrawableRight = this.dayViewDecorator.getCompoundDrawableRight(context2, i13, i17, i15, z11, z10);
            boolean z13 = z10;
            textView2.setCompoundDrawables(compoundDrawableLeft, compoundDrawableTop, compoundDrawableRight, this.dayViewDecorator.getCompoundDrawableBottom(context2, i13, i17, i15, z11, z13));
            textView2.setContentDescription(this.dayViewDecorator.getContentDescription(context2, i13, i17, i15, z11, z13, str));
        }
    }

    private void updateSelectedStateForDate(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.create(j10).equals(this.month)) {
            int dayOfMonth = this.month.getDayOfMonth(j10);
            updateSelectedState((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().dayToPosition(dayOfMonth) - materialCalendarGridView.getFirstVisiblePosition()), j10, dayOfMonth);
        }
    }

    /* access modifiers changed from: package-private */
    public int dayToPosition(int i10) {
        return firstPositionInMonth() + (i10 - 1);
    }

    /* access modifiers changed from: package-private */
    public int firstPositionInMonth() {
        return this.month.daysFromStartOfWeekToFirstOfMonth(this.calendarConstraints.getFirstDayOfWeek());
    }

    public int getCount() {
        return MAXIMUM_GRID_CELLS;
    }

    public long getItemId(int i10) {
        return (long) (i10 / this.month.daysInWeek);
    }

    public boolean hasStableIds() {
        return true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean isEndOfRange(long j10) {
        for (d<Long, Long> dVar : this.dateSelector.getSelectedRanges()) {
            S s10 = dVar.f4669b;
            if (s10 != null && ((Long) s10).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean isFirstInRow(int i10) {
        return i10 % this.month.daysInWeek == 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isLastInRow(int i10) {
        return (i10 + 1) % this.month.daysInWeek == 0;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean isStartOfRange(long j10) {
        for (d<Long, Long> dVar : this.dateSelector.getSelectedRanges()) {
            F f10 = dVar.f4668a;
            if (f10 != null && ((Long) f10).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int lastPositionInMonth() {
        return (firstPositionInMonth() + this.month.daysInMonth) - 1;
    }

    /* access modifiers changed from: package-private */
    public int positionToDay(int i10) {
        return (i10 - firstPositionInMonth()) + 1;
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        for (Long longValue : this.previouslySelectedDates) {
            updateSelectedStateForDate(materialCalendarGridView, longValue.longValue());
        }
        DateSelector<?> dateSelector2 = this.dateSelector;
        if (dateSelector2 != null) {
            for (Long longValue2 : dateSelector2.getSelectedDays()) {
                updateSelectedStateForDate(materialCalendarGridView, longValue2.longValue());
            }
            this.previouslySelectedDates = this.dateSelector.getSelectedDays();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean withinMonth(int i10) {
        return i10 >= firstPositionInMonth() && i10 <= lastPositionInMonth();
    }

    @Nullable
    public Long getItem(int i10) {
        if (i10 < firstPositionInMonth() || i10 > lastPositionInMonth()) {
            return null;
        }
        return Long.valueOf(this.month.getDay(positionToDay(i10)));
    }

    /* JADX WARNING: type inference failed for: r7v7, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0064 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0065  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.widget.TextView getView(int r6, @androidx.annotation.Nullable android.view.View r7, @androidx.annotation.NonNull android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.initializeStyles(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L_0x001e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = com.google.android.material.R.layout.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L_0x001e:
            int r7 = r5.firstPositionInMonth()
            int r7 = r6 - r7
            r8 = -1
            if (r7 < 0) goto L_0x0056
            com.google.android.material.datepicker.Month r2 = r5.month
            int r3 = r2.daysInMonth
            if (r7 < r3) goto L_0x002e
            goto L_0x0056
        L_0x002e:
            r8 = 1
            int r7 = r7 + r8
            r0.setTag(r2)
            android.content.res.Resources r2 = r0.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            java.util.Locale r2 = r2.locale
            java.lang.Object[] r3 = new java.lang.Object[r8]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r2 = java.lang.String.format(r2, r4, r3)
            r0.setText(r2)
            r0.setVisibility(r1)
            r0.setEnabled(r8)
            r8 = r7
            goto L_0x005e
        L_0x0056:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
        L_0x005e:
            java.lang.Long r6 = r5.getItem((int) r6)
            if (r6 != 0) goto L_0x0065
            return r0
        L_0x0065:
            long r6 = r6.longValue()
            r5.updateSelectedState(r0, r6, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.MonthAdapter.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }
}
