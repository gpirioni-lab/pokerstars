package com.google.android.exoplayer2.video;

import android.view.Display;
import com.google.android.exoplayer2.video.VideoFrameReleaseHelper;

public final /* synthetic */ class d implements VideoFrameReleaseHelper.DisplayHelper.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoFrameReleaseHelper f17059a;

    public /* synthetic */ d(VideoFrameReleaseHelper videoFrameReleaseHelper) {
        this.f17059a = videoFrameReleaseHelper;
    }

    public final void onDefaultDisplayChanged(Display display) {
        this.f17059a.updateDefaultDisplayRefreshRateParams(display);
    }
}
