package com.google.android.material.datepicker;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DateFormatTextWatcher f17477a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f17478b;

    public /* synthetic */ b(DateFormatTextWatcher dateFormatTextWatcher, long j10) {
        this.f17477a = dateFormatTextWatcher;
        this.f17478b = j10;
    }

    public final void run() {
        this.f17477a.lambda$createRangeErrorCallback$1(this.f17478b);
    }
}
