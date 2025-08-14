package com.plaid.internal;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import j3.a;

public final class sc implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final FrameLayout f23281a;

    public sc(@NonNull FrameLayout frameLayout) {
        this.f23281a = frameLayout;
    }

    @NonNull
    public View getRoot() {
        return this.f23281a;
    }
}
