package com.pokerstars.mpbba.impl.utils;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f32066a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bundle f32067b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Fragment f32068c;

    public /* synthetic */ r(ArrayList arrayList, Bundle bundle, Fragment fragment) {
        this.f32066a = arrayList;
        this.f32067b = bundle;
        this.f32068c = fragment;
    }

    public final void run() {
        Notifications.lambda$notify$1(this.f32066a, this.f32067b, this.f32068c);
    }
}
