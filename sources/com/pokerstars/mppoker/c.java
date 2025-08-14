package com.pokerstars.mppoker;

import android.view.View;
import com.pokerstars.mppoker.TheHubFragment;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TheHubFragment f32098a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TheHubFragment.HubItem f32099b;

    public /* synthetic */ c(TheHubFragment theHubFragment, TheHubFragment.HubItem hubItem) {
        this.f32098a = theHubFragment;
        this.f32099b = hubItem;
    }

    public final void onClick(View view) {
        this.f32098a.lambda$initHubItemsList$0(this.f32099b, view);
    }
}
