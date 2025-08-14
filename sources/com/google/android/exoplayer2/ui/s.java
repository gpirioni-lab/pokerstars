package com.google.android.exoplayer2.ui;

import android.view.View;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;

public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlView.TrackSelectionAdapter f17010a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Player f17011b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TrackGroup f17012c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlView.TrackInformation f17013d;

    public /* synthetic */ s(StyledPlayerControlView.TrackSelectionAdapter trackSelectionAdapter, Player player, TrackGroup trackGroup, StyledPlayerControlView.TrackInformation trackInformation) {
        this.f17010a = trackSelectionAdapter;
        this.f17011b = player;
        this.f17012c = trackGroup;
        this.f17013d = trackInformation;
    }

    public final void onClick(View view) {
        this.f17010a.lambda$onBindViewHolder$0(this.f17011b, this.f17012c, this.f17013d, view);
    }
}
