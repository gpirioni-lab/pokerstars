package com.google.android.exoplayer2.ui;

import android.view.View;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlView.PlaybackSpeedAdapter f17006a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17007b;

    public /* synthetic */ o(StyledPlayerControlView.PlaybackSpeedAdapter playbackSpeedAdapter, int i10) {
        this.f17006a = playbackSpeedAdapter;
        this.f17007b = i10;
    }

    public final void onClick(View view) {
        this.f17006a.lambda$onBindViewHolder$0(this.f17007b, view);
    }
}
